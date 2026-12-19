package ca.mcmaster.ssm.rl4mt.examples.lake.tests

import ca.mcmaster.ssm.rl4mt.examples.lake.actions.ActionFactory
import ca.mcmaster.ssm.rl4mt.lake.lake.LakeFactory
import ca.mcmaster.ssm.rl4mt.lake.lake.Tile
import ca.mcmaster.ssm.rl4mt.rl.Action
import ca.mcmaster.ssm.rl4mt.rl.Agent
import java.io.BufferedWriter
import java.nio.file.Files
import java.nio.file.Path
import java.security.MessageDigest
import java.util.HexFormat
import java.util.List
import java.util.Map
import java.util.regex.Matcher
import java.util.regex.Pattern
import org.apache.commons.math3.distribution.EnumeratedDistribution
import org.apache.commons.math3.random.Well19937c
import org.apache.commons.math3.util.Pair
import org.junit.jupiter.api.Test

class LakePolicyEvaluationTest {

    // ===== Run settings: normally only FULL_RUN needs changing =====
    var FULL_RUN = true // false: smoke test; true: evaluate all files listed below
    val INPUT_FOLDER = Path.of("data/policyData")
    val OUTPUT_FOLDER = Path.of("data/evaluation")
    val EVALUATION_EPISODES = 100 // Full run: 100 evaluation episodes per trained policy
    val MAX_STEPS = 100          // Maximum actions per episode,
    val SAVED_POLICIES_PER_GROUP = 30 // Policies stored per input group
    val BASE_SEED = 900000L

    val FILES = #[
        "unadvisedPolicyData.csv",
        "advisedAllPolicyData.csv",
        "holesAndGoalPolicyData.csv",
        "human10PolicyData.csv",
        "human5PolicyData.csv",
        "coop5SequentialPolicyData.csv",
        "coop5ParallelPolicyData.csv",
        "coop10SequentialPolicyData.csv",
        "coop10ParallelPolicyData.csv"
    ]
    val ACTIONS = #["LEFT", "DOWN", "RIGHT", "UP"] // probability-column order in the saved CSVs

    // Regex groups 1..5: tile type, reward, terminal flag, x, y; groups 6..9: probabilities.
    val ROW = Pattern.compile(
        "^.*\\.(Start|Frozen|Hole|Goal)TileImpl@[^,]+" +
        "\\(reward:([^,]+),terminating:(true|false)" +
        "\\(x:(\\d+),y:(\\d+),([^,]+),([^,]+),([^,]+),([^,]+),$"
    )

    // Environment for sequential evaluation; recreated for each input file.
    Agent agent
    List<Action> actions
    Map<String, Tile> tiles
    Map<String, EnumeratedDistribution<Integer>> samplers
    val rng = new Well19937c(0L)

    @Test
    def void evaluate() {
        val selected = if (FULL_RUN) FILES else #[FILES.head]
        val episodes = if (FULL_RUN) EVALUATION_EPISODES else 2
        val policyLimit = if (FULL_RUN) SAVED_POLICIES_PER_GROUP else 2
        // Full results go directly under evaluation; smoke tests use a separate folder.
        // Re-running replaces the selected CSVs rather than appending to them.
        val output = if (FULL_RUN) OUTPUT_FOLDER else OUTPUT_FOLDER.resolveSibling("evaluation-smoke")
        Files.createDirectories(output)
        Files.deleteIfExists(output.resolve("COMPLETE.txt"))
        println("Output directory: " + output.toAbsolutePath)
        for (file : selected) runFile(INPUT_FOLDER.resolve(file), output, episodes, policyLimit)
        Files.writeString(output.resolve("COMPLETE.txt"), "All selected files completed.\n")
    }

    // 1. Load one file and evaluate each uncertainty group.
    def void runFile(Path input, Path output, int episodes, int policyLimit) {
        prepareEnvironment()
        val uncertainties = uncertaintiesFor(input.fileName.toString)
        val policies = loadPolicies(input)
        val configuration = input.fileName.toString.replace("PolicyData.csv", "")
        val folder = Files.createDirectories(output.resolve(configuration))
        Files.deleteIfExists(folder.resolve("COMPLETE.txt"))
        saveSettings(input, folder, episodes, policyLimit)
        for (group : 0..<uncertainties.size) {
            val offset = group * SAVED_POLICIES_PER_GROUP
            val prefix = configuration + "," + uncertainties.get(group) + ","
            val groupFolder = Files.createDirectories(folder.resolve("u-" + uncertainties.get(group)))
            runGroup(groupFolder, policies.subList(offset, offset + policyLimit), prefix, offset, episodes)
        }
        Files.writeString(folder.resolve("COMPLETE.txt"), "Evaluation of this file completed.\n")
    }

    // 2. Write two CSVs per group: episode outcomes and complete action trajectories.
    def private void runGroup(Path folder, List<Map<String, List<Double>>> policies,
        String prefix, int offset, int episodes
    ) {
        try (val episodeLog = Files.newBufferedWriter(folder.resolve("episodes.csv"));
             val trajectoryLog = Files.newBufferedWriter(folder.resolve("trajectories.csv"))) {
            episodeLog.write("configuration,uncertainty,policy_id,source_block,eval_seed,episode,success,steps\n")
            trajectoryLog.write("configuration,uncertainty,policy_id,source_block,eval_seed,episode,step,from_x,from_y,action,to_x,to_y\n")
            for (policy : 0..<policies.size) {
                val id = prefix + (policy + 1) + "," + (offset + policy + 1) + ","
                prepareSamplers(policies.get(policy))
                runPolicy(id, policy, episodes, episodeLog, trajectoryLog)
                println('''«prefix» policy «policy + 1»/«policies.size» complete''')
            }
        }
    }

    // 3. Evaluate a fixed policy repeatedly, without learning or additional shaping.
    def private void runPolicy(String prefix, int policy, int episodes, BufferedWriter episodeLog, BufferedWriter trajectoryLog) {
        for (episode : 0..<episodes) {
            // Reuse the same seed schedule across configurations; reseed for each episode.
            val seed = BASE_SEED + policy * 100000L + episode
            rng.setSeed(seed)
            val id = prefix + seed + "," + (episode + 1) + ","
            val steps = runEpisode(id, trajectoryLog)
            val end = agent.currentState as Tile
            val success = if (end.x == 11 && end.y == 11) 1 else 0
            episodeLog.write(id + success + "," + steps + "\n")
        }
    }

    // 4. Start one episode, sample actions from the policy, and log every step.
    def private int runEpisode(String id, BufferedWriter log) {
        agent.currentState = tiles.get("0:0")
        var steps = 0
        while (steps < MAX_STEPS && !agent.currentState.terminating) {
            val before = agent.currentState as Tile
            val action = samplers.get(key(before)).sample()
            actions.get(action).execute(agent)
            val after = agent.currentState as Tile
            steps++ // Boundary attempts count as actions even when the position is unchanged
            log.write(id + steps + "," + before.x + "," + before.y + "," +
                ACTIONS.get(action) + "," + after.x + "," + after.y + "\n")
        }
        return steps
    }

    
    
    
    // ===== Loading helpers =====

    def private void prepareEnvironment() {
        val lake = new MapTools().generateMap()
        tiles = lake.states.map[it as Tile].toMap[key(it)]
        agent = LakeFactory.eINSTANCE.createTruck
        lake.agent = agent
        actions = new ActionFactory().allActions(agent)
    }

    def private List<String> uncertaintiesFor(String filename) {
        switch filename {
            case "advisedAllPolicyData.csv",
            case "holesAndGoalPolicyData.csv",
            case "human10PolicyData.csv",
            case "human5PolicyData.csv": #["0.01", "0.2", "0.4", "0.6", "0.8"]
            case "unadvisedPolicyData.csv",
            case "coop5SequentialPolicyData.csv",
            case "coop5ParallelPolicyData.csv",
            case "coop10SequentialPolicyData.csv",
            case "coop10ParallelPolicyData.csv": #["NA"]
            default: throw new IllegalArgumentException("Unknown policy file: " + filename)
        }
    }

    def private List<Map<String, List<Double>>> loadPolicies(Path input) {
        // Blank lines separate policies; each block must contain 144 states.
        Files.readString(input).trim.split("\\R\\s*\\R")
            .filter[!trim.empty].map[readPolicyBlock(it)].toList
    }

    def private Map<String, List<Double>> readPolicyBlock(String block) {
        val Map<String, List<Double>> policy = newLinkedHashMap()
        for (line : block.split("\\R")) {
            val row = ROW.matcher(line.trim)
            row.matches() // Populate the capture groups before reading them.
            val coordinate = Integer.parseInt(row.group(4)) + ":" + Integer.parseInt(row.group(5))
            policy.put(coordinate, readProbabilities(row))
        }
        return policy
    }

    def private List<Double> readProbabilities(Matcher row) {
        val probabilities = (0..<4).map[Double.parseDouble(row.group(6 + it))].toList
        val sum = probabilities.fold(0.0)[total, p | total + p]
        // Normalize the saved three-decimal probabilities; do not apply softmax again.
        return probabilities.map[it / sum].toList
    }

    def private void prepareSamplers(Map<String, List<Double>> policy) {
        samplers = newLinkedHashMap()
        for (entry : policy.entrySet) {
            val weights = (0..<4).map[new Pair<Integer, Double>(it, entry.value.get(it))].toList
            samplers.put(entry.key, new EnumeratedDistribution<Integer>(rng, weights))
        }
    }

    def private void saveSettings(Path input, Path folder, int episodes, int policyLimit) {
        val hash = HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(Files.readAllBytes(input)))
        Files.writeString(folder.resolve("settings.txt"), '''
            input=«input.toAbsolutePath»
            sha256=«hash»
            episodes_per_policy=«episodes»
            evaluated_policies_per_group=«policyLimit»
            saved_policies_per_group=«SAVED_POLICIES_PER_GROUP»
            max_steps=«MAX_STEPS»
            eval_base_seed=«BASE_SEED»
            action_order=LEFT,DOWN,RIGHT,UP
            map=MapTools.generateMap()
            policy=stored rounded probabilities, normalized on load
            training_seed=not stored; policy_id is the block index within its group
        ''')
    }

    def private String key(Tile tile) { tile.x + ":" + tile.y }

}

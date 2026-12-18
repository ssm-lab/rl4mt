package ca.mcmaster.ssm.rl4mt.rl.exploration

import ca.mcmaster.ssm.rl4mt.rl.Action
import ca.mcmaster.ssm.rl4mt.rl.Agent
import java.io.FileWriter
import java.util.ArrayList
import java.util.List
import java.util.stream.Collectors
import org.apache.log4j.Logger
import org.eclipse.xtend.lib.annotations.Accessors
import org.apache.commons.math3.random.RandomGenerator
import org.apache.commons.math3.random.Well19937c

abstract class ExplorationStrategy {
	extension Logger logger = Logger.getLogger(RandomExploration)

	var REWARD_FILE_PATH = "data//rewardData.csv"

	@Accessors val int MAX_EPISODES
	@Accessors val int MAX_STEPS
	@Accessors var int currentEpisodeNumber = 1
	@Accessors val List<Double> episodeRewards = new ArrayList
	
	protected val RandomGenerator actionRng = new Well19937c(0L)

	def void setRandomSeed(long seed) {
    	actionRng.setSeed(seed)
	}

	new(int maxEpisodes, int maxSteps) {
		this.MAX_EPISODES = maxEpisodes
		this.MAX_STEPS = maxSteps
	}

	def abstract Action chooseAction(Agent agent)

	def void prepareNextEpisode(Agent agent) {
		currentEpisodeNumber = currentEpisodeNumber + 1
	}

	def abstract void saveStateTrajectoryData(Agent agent)

	def void resetExplorationStrategyData() {
		this.episodeRewards.clear()
		this.currentEpisodeNumber = 1

	}

	def void serializeRewardData() {
		info('''Serializing reward data''')

		val writer = new FileWriter(REWARD_FILE_PATH, true)
		val collect = this.episodeRewards.stream().map[it.toString].collect(Collectors.joining(","))

		writer.write(collect + "\n")

		writer.close()

		debug('''Reward data serialized''')
		resetExplorationStrategyData()
	}
	
	def abstract void serializePolicyData(Agent agent)

}

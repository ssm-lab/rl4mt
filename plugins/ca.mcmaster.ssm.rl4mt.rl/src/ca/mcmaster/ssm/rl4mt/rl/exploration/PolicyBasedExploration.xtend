package ca.mcmaster.ssm.rl4mt.rl.exploration

import ca.mcmaster.ssm.rl4mt.rl.Action
import ca.mcmaster.ssm.rl4mt.rl.Agent
import ca.mcmaster.ssm.rl4mt.rl.Policy
import ca.mcmaster.ssm.rl4mt.rl.PolicyEntry
import ca.mcmaster.ssm.rl4mt.rl.State
import ca.mcmaster.ssm.rl4mt.rl.rlFactory
import java.util.List
import java.util.Map
import java.util.Random
import org.apache.log4j.Logger
import java.io.File
import java.io.FileWriter
import java.util.stream.Collectors

class PolicyBasedExploration extends ExplorationStrategy {
	val ALPHA = 0.01
	val GAMMA = 0.9
	val DEFAULT_THETA = 0.0
	val REWARD_FILE_PATH = "data\\policyExplorationReward.csv"

	extension Logger logger = Logger.getLogger(PolicyBasedExploration)

	new(int maxEpisodes) {
		super(maxEpisodes)
	}

	def void initializePolicy(Policy policy, List<Action> actions, List<State> states) {
		states.forEach [ state |
			actions.forEach [ action |
				val PolicyEntry policyEntry = rlFactory.eINSTANCE.createPolicyEntry
				policyEntry.state = state
				policyEntry.action = action
				policyEntry.theta = DEFAULT_THETA
				policy.entries.add(policyEntry)
			]
		]

		debug('''actions.length=«actions.length»''')
		debug('''states.length=«states.length»''')
		debug('''this.policy.entries.size=«policy.entries.size»''')

		if (policy.entries.size != actions.length * states.length) {
			throw new IllegalStateException("Incorrect policy dimensions")
		}
	}

	override Action chooseAction(Agent agent) {
		debug('''Choosing action from the policy''')
		val policyEntries = agent.policy.entries.filter[it.state == agent.currentState].toList
		val probabilities = computeProbability3(policyEntries)

		val policyEntry = getPolicyEntry(probabilities)
		val action = policyEntry.action

		return action
	}

	def PolicyEntry getPolicyEntry(Map<PolicyEntry, Double> probabilities) {
		val random = new Random().nextDouble()

		var cumulativeProbability = 0.0
		var i = 0
		val iterator = probabilities.entrySet.iterator
		while (iterator.hasNext && random >= cumulativeProbability) {
			cumulativeProbability += iterator.next.value
			i++
		}

		val finalIndex = i - 1 // Choosing the index at which the cumulative probability crosses the random threshold
		return probabilities.keySet.get(finalIndex)
	}

	def List<Double> computeProbability2(List<PolicyEntry> policyEntries) {
		val logits = policyEntries.map[it.theta]
		val maxLogit = logits.max

		val probabilities = logits.map[Math.exp(it - maxLogit)]
		val sumExp = probabilities.fold(0.0)[sum, logit|sum + logit]

		val normalizedProbabilities = probabilities.map[it / sumExp]

		return normalizedProbabilities
	}

	def Map<PolicyEntry, Double> computeProbability3(List<PolicyEntry> policyEntries) {
		val logits = policyEntries.map[it.theta]
		val maxLogit = logits.max

		val probabilities = newImmutableMap(policyEntries.map[it -> Math.exp(it.theta - maxLogit)])
		val sumExp = probabilities.values.fold(0.0)[sum, logit|sum + logit]

		val normalizedProbabilities = newImmutableMap(probabilities.entrySet.map[it.key -> it.value / sumExp])

		return normalizedProbabilities
	}

	def List<Double> computeProbability(Iterable<PolicyEntry> policyEntries) {

		val List<Double> logits = newArrayList()
		for (entry : policyEntries) {
			logits.add(entry.theta)
		}

		val double maxLogit = logits.max

		val int numActions = logits.size
		val probs = newArrayOfSize(numActions)

		var double sumExp = 0.0
		for (var i = 0; i < numActions; i++) {
			probs.set(i, Math.exp(logits.get(i) - maxLogit))
			sumExp += probs.get(i)
		}

		for (var i = 0; i < numActions; i++) {
			probs.set(i, probs.get(i) / sumExp)
		}

		return probs
	}

	def void updatePolicy(Agent agent) {
		val stepsTaken = agent.currentStateTrajectory.stepsTakenInEpisode
		debug('''Updating Policy...''')

		// calculate return
		val returns = newArrayList()

		var double G = 0.0

		for (var i = stepsTaken.size - 1; i >= 0; i--) {
			val step = stepsTaken.get(i)
			G = step.reward + (GAMMA * G)
			returns.add(0, G)
		}

		debug('''Updating Policy -- get actionProbs...''')
		// get actionProbs 
		// TODO this is very computation-heavy and will need to be cleaned up
		val actionProbs = newArrayList()
		for (var i = 0; i < stepsTaken.size; i++) {
			val step = stepsTaken.get(i)
			val state = step.state
			val policyEntries = agent.policy.entries.filter[it.state == state]
			val probabilities = computeProbability(policyEntries)

			val actionProbPairs = newArrayList()
			for (var j = 0; j < policyEntries.size; j++) {
				actionProbPairs.add(new Pair(policyEntries.get(j).action, probabilities.get(j)))
			}
			actionProbs.add(actionProbPairs)
		}

		debug('''Updating Policy -- update policy...''')
		// update policy
		for (var i = 0; i < stepsTaken.size; i++) {
			val step = stepsTaken.get(i)
			val state = step.state
			val action = step.action

			val actionReturn = returns.get(i)

			val policyEntries = agent.policy.entries.filter[it.state == state]

			val actionProbPairs = actionProbs.get(i)

			for (entry : policyEntries) {
				val phi = if(entry.action === action) 1.0 else 0.0
				val actionProb = actionProbPairs.findFirst[it.key == entry.action]?.value ?: 0.0
				entry.setTheta(entry.getTheta() + ALPHA * actionReturn * (phi - actionProb))
			}
		}
	}

	override void saveStateTrajectoryData(Agent agent) {
		debug('''Saving state trajectory data in episode «currentEpisodeNumber»''')
		updatePolicy(agent)
		val episodeReward = agent.currentStateTrajectory.stepsTakenInEpisode.fold(0.0) [ reward, step |
			reward + step.reward
		]
		info('''Episode reward: «episodeReward»''')

		this.episodeRewards.add(episodeReward)

		debug('''Clearing old state trajectory data''')
		agent.currentStateTrajectory.stepsTakenInEpisode.clear()
	}
	
	override serializeRewardData(Agent agent) {
		val FileWriter writer = new FileWriter(REWARD_FILE_PATH)
		val collect = this.episodeRewards.stream().map[it.toString].collect(Collectors.joining(","))
		writer.write(collect)
		writer.close()
	}
	
}

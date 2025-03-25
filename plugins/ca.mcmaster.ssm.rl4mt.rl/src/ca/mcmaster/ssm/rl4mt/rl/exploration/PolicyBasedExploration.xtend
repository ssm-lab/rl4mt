package ca.mcmaster.ssm.rl4mt.rl.exploration

import ca.mcmaster.ssm.rl4mt.rl.Action
import ca.mcmaster.ssm.rl4mt.rl.Agent
import ca.mcmaster.ssm.rl4mt.rl.Environment
import ca.mcmaster.ssm.rl4mt.rl.Policy
import ca.mcmaster.ssm.rl4mt.rl.PolicyEntry
import ca.mcmaster.ssm.rl4mt.rl.State
import ca.mcmaster.ssm.rl4mt.rl.policy.PolicyTools
import ca.mcmaster.ssm.rl4mt.rl.rlFactory
import java.util.List
import java.util.Map
import java.util.Random
import org.apache.commons.math3.distribution.EnumeratedDistribution
import org.apache.commons.math3.util.Pair
import org.apache.log4j.Logger
import org.eclipse.emf.ecore.util.EcoreUtil

class PolicyBasedExploration extends ExplorationStrategy {
	val ALPHA = 0.01
	val GAMMA = 0.9
	val DEFAULT_THETA = 0.0

	extension Logger logger = Logger.getLogger(PolicyBasedExploration)
	extension PolicyTools policyTools = new PolicyTools()

	new(int maxEpisodes, int maxSteps) {
		super(maxEpisodes, maxSteps)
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

	def void printPolicyProbabilities(Environment environment) {
		policyTools.printPolicyProbabilities(environment.agent)
	}

	override Action chooseAction(Agent agent) {
		debug('''Choosing action from the policy''')
		val policyEntries = agent.policy.entries.filter[it.state == agent.currentState].toList
		val probabilities = computeProbability(policyEntries)

		val policyEntry = getPolicyEntry2(probabilities)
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

	def PolicyEntry getPolicyEntry2(Map<PolicyEntry, Double> probabilities) {
		if (probabilities.size != 4) {
			throw new IllegalArgumentException
		}

		val policyEntriesWithWeights = probabilities.entrySet.map [ e |
			new Pair(e.key, e.value)
		].toList

		// val int[] numsToGenerate = #[0, 1, 2, 3]
		// val double[] discreteProbabilities = probabilities.values
		// val x = new EnumeratedIntegerDistribution(numsToGenerate, discreteProbabilities)
		val enumeratedDistribution = new EnumeratedDistribution(policyEntriesWithWeights);
		val policyEntry = enumeratedDistribution.sample(1).head as PolicyEntry

		return policyEntry
	}

	def List<Double> computeProbability2(List<PolicyEntry> policyEntries) {
		val logits = policyEntries.map[it.theta]

		val probabilities = logits.map[Math.exp(it)]
		val sumExp = probabilities.fold(0.0)[sum, logit|sum + logit]

		val normalizedProbabilities = probabilities.map[it / sumExp]

		return normalizedProbabilities
	}

	def void updatePolicy(Agent agent) {
		val stepsTaken = agent.currentStateTrajectory.stepsTakenInEpisode
		debug('''Updating Policy...''')

		val policySnapshot = EcoreUtil.copy(agent.policy)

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
			val probabilities = computeProbability2(policyEntries.toList)

			val actionProbPairs = newArrayList()
			for (var j = 0; j < policyEntries.size; j++) {
				actionProbPairs.add(
					new org.eclipse.xtext.xbase.lib.Pair(policyEntries.get(j).action, probabilities.get(j)))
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
		debug('''Episode reward: «episodeReward»''')

		this.episodeRewards.add(episodeReward)

		debug('''Clearing old state trajectory data''')
		agent.currentStateTrajectory.stepsTakenInEpisode.clear()
	}
}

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
import org.apache.commons.math3.distribution.EnumeratedDistribution
import org.apache.commons.math3.util.Pair
import org.apache.log4j.Logger

class PolicyBasedExploration extends ExplorationStrategy {
	val ALPHA = 0.9
	val GAMMA = 1.0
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

		val policyEntry = getPolicyEntryForNextStep(probabilities)
		val action = policyEntry.action

		return action
	}

	def PolicyEntry getPolicyEntryForNextStep(Map<PolicyEntry, Double> probabilities) {
		if (probabilities.size != 4) {
			throw new IllegalArgumentException
		}

		val policyEntriesWithWeights = probabilities.entrySet.map [ e |
			new Pair(e.key, e.value)
		].toList

		val enumeratedDistribution = new EnumeratedDistribution(policyEntriesWithWeights);
		val policyEntry = enumeratedDistribution.sample(1).head as PolicyEntry

		return policyEntry
	}

	def void updatePolicy(Agent agent) {
		val stepsTaken = agent.currentStateTrajectory.stepsTakenInEpisode

		val rewards = stepsTaken.map[step|step.reward]

//		val returns = rewards.map [ reward |
//			val index = rewards.indexOf(reward)
//			rewards.take(rewards.size - index).fold(0.0)[sum, item|GAMMA * (sum + item )]
//		]

		var List<Double> returns = newArrayList()

		for (var i = 0; i < rewards.size; i++) {
			val rewardSlice = rewards.drop(i) // rewards sliced from [i : end]
			returns.add(rewardSlice.fold(0.0)[sum, item|sum + item])

		// temp.add(rewards.take(rewards.size - i).fold(0.0)[sum, item|item + sum]) 
		}

		// debug stuff remove later
//		val rewardsSum = rewards.fold(0.0)[Double a, Double b|a + b]
//		if (rewardsSum > 0) {
//			println("")
//		}

		debug('''Updating Policy -- update policy...''')
		for (var i = 0; i < stepsTaken.size; i++) {
			val currentStep = stepsTaken.get(i)
			val stateInStep = currentStep.state
			val actionInStep = currentStep.action

			val actionReturn = returns.get(i)

			val policyEntries = agent.policy.entries.filter[it.state == stateInStep].toList
			val policyEntriesWithProbabilities = policyEntries.computeProbability

			for (policyEntryWithProbability : policyEntriesWithProbabilities.entrySet) {
				val policyEntry = policyEntryWithProbability.key
				val probability = policyEntryWithProbability.value
				val phi = if(policyEntry.action === actionInStep) 1.0 else 0.0
				val currentTheta = policyEntry.getTheta
				policyEntry.theta = currentTheta + (ALPHA * actionReturn * (phi - probability))

//				if (rewardsSum > 0) {
//					println('''State: «stateInStep» Action: «policyEntry.action» Theta: «currentTheta» += Alpha: «ALPHA» * Return: «actionReturn» * (phi: «phi» - probability: «probability»)''')
//				}

			}
//			println("")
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

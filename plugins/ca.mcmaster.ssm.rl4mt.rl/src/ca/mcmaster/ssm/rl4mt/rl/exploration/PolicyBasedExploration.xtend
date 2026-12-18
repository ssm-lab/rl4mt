package ca.mcmaster.ssm.rl4mt.rl.exploration

import ca.mcmaster.ssm.rl4mt.rl.Action
import ca.mcmaster.ssm.rl4mt.rl.Agent
import ca.mcmaster.ssm.rl4mt.rl.Environment
import ca.mcmaster.ssm.rl4mt.rl.Policy
import ca.mcmaster.ssm.rl4mt.rl.PolicyEntry
import ca.mcmaster.ssm.rl4mt.rl.State
import ca.mcmaster.ssm.rl4mt.rl.policy.PolicyTools
import ca.mcmaster.ssm.rl4mt.rl.rlFactory
import java.io.BufferedWriter
import java.io.File
import java.io.FileWriter
import java.util.List
import java.util.Map
import org.apache.commons.math3.distribution.EnumeratedDistribution
import org.apache.commons.math3.util.Pair
import org.apache.log4j.Logger

class PolicyBasedExploration extends ExplorationStrategy {
	val ALPHA = 0.9
	val GAMMA = 1.0
	val DEFAULT_THETA = 0.0
	var POLICY_FILE_PATH = "data//policyData.csv"

	extension Logger logger = Logger.getLogger(PolicyBasedExploration)
	extension PolicyTools policyTools = new PolicyTools()

	new(int maxEpisodes, int maxSteps) {
		super(maxEpisodes, maxSteps)
	}

	def void initializePolicy(Agent agent, List<State> states) {
		initializePolicy(agent.policy, agent.actions, states)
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

		val enumeratedDistribution = new EnumeratedDistribution<PolicyEntry>(actionRng, policyEntriesWithWeights)
		val policyEntry = enumeratedDistribution.sample(1).head as PolicyEntry

		return policyEntry
	}

	def void updatePolicy(Agent agent) {
		val stepsTaken = agent.currentStateTrajectory.stepsTakenInEpisode

		val rewards = stepsTaken.map[step | step.reward].toList

		var List<Double> returns = newArrayList()

		// Allocate one slot per step.
		for (var i = 0; i < rewards.size; i++) {
		    returns.add(0.0)
		}
		
		// Calculate discounted returns backwards.
		var double discountedReturn = 0.0
		
		for (var i = rewards.size - 1; i >= 0; i--) {
		    discountedReturn = rewards.get(i) + GAMMA * discountedReturn
		
		    returns.set(i, discountedReturn)
		}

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

	override void serializePolicyData(Agent agent) {
		info('''SERIALIZING POLICY DATA...''')

		val file = new File(this.POLICY_FILE_PATH)
		val writer = new BufferedWriter(new FileWriter(file, true))

		val policyEntries = agent.policy.entries
		val allActions = policyEntries.map[it.action].toSet
		val entriesByState = policyEntries.groupBy[it.state]

		entriesByState.keySet.sortBy[it.toString].forEach [ state |
			val entries = entriesByState.get(state)
			val probs = computeProbability(entries)

			val stateString = state.toString.replace("Tile (", "").replace(")", "").replace(" ", "")

			writer.append(stateString + ",")
			allActions.forEach [ action |
				val prob = probs.entrySet.findFirst [
					key.state == state && key.action == action
				].value
				writer.append(String.format("%.3f,", prob))
			]
			writer.append("\n")
		]
		writer.append("\n")
		writer.close()
	}

}

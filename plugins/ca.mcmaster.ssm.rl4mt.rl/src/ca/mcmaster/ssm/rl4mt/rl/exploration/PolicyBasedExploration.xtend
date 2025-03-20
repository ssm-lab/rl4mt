package ca.mcmaster.ssm.rl4mt.rl.exploration

import ca.mcmaster.ssm.rl4mt.rl.Action
import ca.mcmaster.ssm.rl4mt.rl.Agent
import ca.mcmaster.ssm.rl4mt.rl.PolicyEntry
import java.util.List
import java.util.Random
import org.apache.log4j.Logger

class PolicyBasedExploration extends ExplorationStrategy {
	extension Logger logger = Logger.getLogger(PolicyBasedExploration)

	new(int maxEpisodes) {
		super(maxEpisodes)
	}

	override Action chooseAction(Agent agent) {
		debug('''Acting according to policy''')
		val policyEntries = agent.policy.entries.filter[it.state == agent.currentState]
		val probabilities = computeProbability(policyEntries)
		val randomNum = new Random().nextDouble()
		var cumulative = 0.0
		var i = 0

		while (i < probabilities.size && randomNum >= cumulative) {
			cumulative += probabilities.get(i)
			i++
		}

		val chosenIndex = i - 1
		val action = policyEntries.get(chosenIndex).action

		return action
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
		val ALPHA = 0.01

		// calculate return
		val GAMMA = 0.9
		val returns = newArrayList()

		var double G = 0.0

		for (var i = stepsTaken.size - 1; i >= 0; i--) {
			val step = stepsTaken.get(i)
			G = step.reward + (GAMMA * G)
			returns.add(0, G)
		}

		// get actionProbs 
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

	override void executeConcreteTermination(Agent agent) {
		debug('''Saving state transition data''')
		updatePolicy(agent)
		val episodeReward = agent.currentStateTrajectory.stepsTakenInEpisode.fold(0.0) [ reward, step |
			reward + step.reward
		]
		info('''Episode Reward  «episodeReward»''')
		debug('''TODO: Re-initializing agent and environment''')
		agent.currentStateTrajectory.stepsTakenInEpisode.clear()
	}
}

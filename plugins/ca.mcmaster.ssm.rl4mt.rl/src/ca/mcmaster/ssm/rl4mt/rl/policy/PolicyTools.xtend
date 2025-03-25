package ca.mcmaster.ssm.rl4mt.rl.policy

import ca.mcmaster.ssm.rl4mt.rl.Agent
import ca.mcmaster.ssm.rl4mt.rl.PolicyEntry
import java.util.List
import java.util.Map

class PolicyTools {

	def Map<PolicyEntry, Double> computeProbability(List<PolicyEntry> policyEntries) {
		// Step 1: Create mutable map with unnormalized exponentials
		val probabilities = <PolicyEntry, Double>newHashMap
		policyEntries.forEach[it|probabilities.put(it, Math.exp(it.theta))]

		// Step 2: Sum of exponentials
		val sumExp = probabilities.values.fold(0.0)[sum, logit|sum + logit]

		// Step 3: Normalize into a new mutable map
		val normalizedProbabilities = <PolicyEntry, Double>newHashMap
		probabilities.entrySet.forEach [
			normalizedProbabilities.put(key, value / sumExp)
		]

		return normalizedProbabilities
	}

	def Map<PolicyEntry, Double> computeProbability2(List<PolicyEntry> policyEntries) {
		val probabilities = newImmutableMap(policyEntries.map[it -> Math.exp(it.theta)])
		val sumExp = probabilities.values.fold(0.0)[sum, logit|sum + logit]

		val normalizedProbabilities = newImmutableMap(probabilities.entrySet.map[it.key -> it.value / sumExp])

		return normalizedProbabilities
	}

	def void printPolicyProbabilities(Agent agent) {
		val policyEntries = agent.policy.entries
		val allActions = policyEntries.map[it.action].toSet.sortBy[it.toString]
		val entriesByState = policyEntries.groupBy[it.state]

		print("State\t\t")
		allActions.forEach[action|print(action + "\t")]
		println()

		entriesByState.keySet.sortBy[it.toString].forEach [ state |
			val entries = entriesByState.get(state)
			val probs = computeProbability(entries)

			print(state + "\t")
			allActions.forEach [ action |
				val prob = probs.entrySet.findFirst [
					key.state == state && key.action == action
				]?.value ?: 0.0
				print(String.format("%.3f\t", prob))
			]
			println()
		]
	}

	def void normalizeAndUpdateTheta(Map<PolicyEntry, Double> probabilities) {
		val total = probabilities.values.fold(0.0)[sum, value|sum + value]

		if (total == 0.0) {
			throw new IllegalStateException("Sum of probabilities is zero, cannot normalize.")
		}

		val normalizedProbs = <PolicyEntry, Double>newHashMap
		probabilities.entrySet.forEach [
			normalizedProbs.put(key, value / total)
		]

		val numActions = normalizedProbs.size
		val logSum = normalizedProbs.values.fold(0.0)[sum, p|sum + Math.log(p)]
		val c = (-1.0 / numActions) * logSum

		normalizedProbs.entrySet.forEach [
			val policyEntry = key
			val mu = value
			policyEntry.theta = Math.log(mu) + c
		]
	}
}

package ca.mcmaster.ssm.rl4mt.rl.advice

import ca.mcmaster.ssm.rl4mt.rl.Action
import ca.mcmaster.ssm.rl4mt.rl.Environment
import ca.mcmaster.ssm.rl4mt.rl.PolicyEntry
import ca.mcmaster.ssm.rl4mt.rl.State
import ca.mcmaster.ssm.rl4mt.rl.policy.PolicyTools
import java.util.List
import java.util.Map

class OpinionTools {

	extension PolicyTools policyTools = new PolicyTools()

	def List<Opinion> compileAdviceToOpinion(Advice advice, double uncertainty, Environment environment) {
		val double belief = normalizeForBeliefUncertainty(advice.value, uncertainty)
		val double disbelief = 1.0 - (belief + uncertainty)

		val adviceState = advice.state

		val policyEntries = getNeighboringStates(environment, adviceState)

		policyEntries.map [ entry |
			val state = entry.state
			val action = entry.action

			val filteredEntries = environment.agent.policy.entries.filter[it.state == state].toList
			val probabilities = policyTools.computeProbability(filteredEntries)
			val probabilityEntry = probabilities.entrySet.findFirst [
				key.state == state && key.action == action
			]

			if (probabilityEntry === null) {
				throw new IllegalStateException('No probability found for state: ' + state + ', action: ' + action)
			}

			val priorProbability = probabilityEntry.value
			val quantifier = new OpinionQuantifier(belief, disbelief, uncertainty, priorProbability)
			new Opinion(state, action, quantifier)
		].toList
	}

	def List<Opinion> compileAllAdviceToOpinions(List<Advice> adviceList, double uncertainty, Environment environment) {
		adviceList.map [
			compileAdviceToOpinion(it, uncertainty, environment)
		].flatten.toList
	}

	def List<Opinion> compileAllAdviceToOpinions(Map<Advice, Double> adviceWithUncertaintyList,
		Environment environment) {
		adviceWithUncertaintyList.entrySet.map [
			val advice = it.key
			val uncertainty = it.value
			compileAdviceToOpinion(advice, uncertainty, environment)
		].flatten.toList
	}

	def double normalizeForBeliefUncertainty(int value, double uncertainty) {
		val double belief = (value + 2.0) * ((1.0 - uncertainty) / (4.0))
		return belief
	}

	def List<PolicyEntry> getNeighboringStates(Environment environment, State state) {
		return environment.getNeighboringStatesPolicyEntries(state)
	}

	def Opinion opinionFusion(Opinion opinion1, Opinion opinion2) {
		val State state = opinion1.state
		val Action action = opinion2.action

		val double belief1 = opinion1.opinionQuantifier.belief
		val double disbelief1 = opinion1.opinionQuantifier.disbelief
		val double uncertainty1 = opinion1.opinionQuantifier.uncertainty
		val double priorProbability1 = opinion1.opinionQuantifier.priorProbability

		val double belief2 = opinion2.opinionQuantifier.belief
		val double disbelief2 = opinion2.opinionQuantifier.disbelief
		val double uncertainty2 = opinion2.opinionQuantifier.uncertainty
		val double priorProbability2 = opinion2.opinionQuantifier.priorProbability

		val double harmony = (belief1 * belief2) + (belief1 * uncertainty2) + (belief2 * uncertainty1)
		val double conflict = (belief1 * disbelief2) + (belief2 * disbelief1)
		val double fusedBelief = harmony / (1 - conflict)
		val double fusedUncertainty = (uncertainty1 * uncertainty2) / (1 - conflict)
		val double fusedDisbelief = 1 - (fusedBelief + fusedUncertainty)
		val double fusedPriorProbability = (priorProbability1 * (1 - uncertainty1) +
			priorProbability2 * (1 - uncertainty2)) / (2 - uncertainty1 - uncertainty2)

		val fusedOpinion = new Opinion(state, action,
			new OpinionQuantifier(fusedBelief, fusedDisbelief, fusedUncertainty, fusedPriorProbability))

		return fusedOpinion

	}

	def OpinionQuantifier probabilityToOpinionQuantifier(double probability) {
		val double belief = probability
		val double disbelief = 1.0 - probability
		val double uncertainty = 0.0
		val double priorProbability = probability

		val opinionQuantifier = new OpinionQuantifier(belief, disbelief, uncertainty, priorProbability)

		return opinionQuantifier

	}

	def double opinionQuantifierToProbability(OpinionQuantifier opinionQuantifier) {
		val double probability = opinionQuantifier.belief +
			opinionQuantifier.priorProbability * opinionQuantifier.uncertainty
		return probability

	}

	def void shapePolicy(Environment environment, List<Opinion> opinionList) {
		// TODO cleanup
		for (opinion : opinionList) {
			val state = opinion.state
			val action = opinion.action

			val filteredEntries = environment.agent.policy.entries.filter[it.state == state].toList
			val probabilities = policyTools.computeProbability(filteredEntries)
			val probabilityEntry = probabilities.entrySet.findFirst [
				key.state == state && key.action == action
			]

			if (probabilityEntry === null) {
				throw new IllegalStateException('No probability found for state: ' + state + ', action: ' + action)
			}

			val priorProbability = probabilityEntry.value
			val quantifier = probabilityToOpinionQuantifier(priorProbability)
			val policyEntryAsOpinion = new Opinion(state, action, quantifier)

			val fusedOpinion = opinionFusion(opinion, policyEntryAsOpinion)
			val newProbability = opinionQuantifierToProbability(fusedOpinion.opinionQuantifier)
			probabilityEntry.value = newProbability

			policyTools.normalizeAndUpdateTheta(probabilities)

		}

	}
}

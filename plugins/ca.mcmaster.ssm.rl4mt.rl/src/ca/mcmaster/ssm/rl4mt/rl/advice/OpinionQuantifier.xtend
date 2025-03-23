package ca.mcmaster.ssm.rl4mt.rl.advice

import org.eclipse.xtend.lib.annotations.Accessors

class OpinionQuantifier {
	@Accessors val double belief
	@Accessors val double disbelief
	@Accessors val double uncertainty
	@Accessors val double priorProbability

	new(double belief, double disbelief, double uncertainty, double priorProbability) {
		val sum = belief + disbelief + uncertainty
		if (Math.abs(sum) <= 0.001) {
			throw new IllegalArgumentException('''Illegal parameters. Parameters add up to «sum» instead of 1.0''')
		}

		this.belief = belief
		this.disbelief = disbelief
		this.uncertainty = uncertainty
		this.priorProbability = priorProbability
	}

	override toString() {
		'''OpinionQuantifier with Belief: «belief», Disbelief: «disbelief», Uncertainty: «uncertainty», Prior Probability: «priorProbability»'''
	}

}

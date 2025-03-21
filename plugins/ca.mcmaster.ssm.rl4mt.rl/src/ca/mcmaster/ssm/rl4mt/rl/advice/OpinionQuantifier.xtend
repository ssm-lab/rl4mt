package ca.mcmaster.ssm.rl4mt.rl.advice

import org.eclipse.xtend.lib.annotations.Accessors

class OpinionQuantifier {
	@Accessors val double belief
	@Accessors val double disbelief
	@Accessors val double uncertainty
	@Accessors val double priorProbability
	
	new(double belief, double disbelief, double uncertainty, double priorProbability) {
		this.belief = belief
		this.disbelief = disbelief
		this.uncertainty = uncertainty
		this.priorProbability = priorProbability
	}
	
}
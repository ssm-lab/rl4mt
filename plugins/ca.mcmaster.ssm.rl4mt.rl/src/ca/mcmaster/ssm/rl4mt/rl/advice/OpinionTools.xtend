package ca.mcmaster.ssm.rl4mt.rl.advice

import ca.mcmaster.ssm.rl4mt.rl.Environment
import ca.mcmaster.ssm.rl4mt.rl.Policy
import ca.mcmaster.ssm.rl4mt.rl.State
import java.util.List
import ca.mcmaster.ssm.rl4mt.rl.PolicyEntry
import ca.mcmaster.ssm.rl4mt.rl.Agent
import ca.mcmaster.ssm.rl4mt.rl.Action

class OpinionTools {

	def List<Opinion> compileAdviceToOpinion(Advice advice, double uncertainty, Environment environment) {
		//TODO kyanna
		// set b,d,u,a
		val double belief = normalizeForBeliefUncertainty(advice.value, uncertainty)
		val double disbelief = 1.0 - (belief + uncertainty)

		// get appropriate policy entries
		val policyEntries = getNeighboringStates(environment)
		
		// get prior probability from policy entry probabilities at state + actions
		
		// create opinions
		return null
	}

	def double normalizeForBeliefUncertainty(int value, double uncertainty) {
		val double belief = (value + 2.0) * ((1.0 - uncertainty) / (4.0))
		return belief
	}

	def List<PolicyEntry> getNeighboringStates(Environment environment) {
		return environment.getNeighboringStates()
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
		val double fusedPriorProbability = (priorProbability1 * (1 - uncertainty1) + priorProbability2 * (1 - uncertainty2)) / (2 - uncertainty1 - uncertainty2)
		
		val fusedOpinion = new Opinion(state, action, new OpinionQuantifier(fusedBelief, fusedDisbelief, fusedUncertainty, fusedPriorProbability))
		
		return fusedOpinion
		
	}
	
	def OpinionQuantifier probabilityToOpinionQuantifier(double probability){
		val double belief = probability
		val double disbelief = 1.0 - probability
		val double uncertainty = 0.0
		val double priorProbability = probability
		
		val opinionQuantifier = new OpinionQuantifier(belief, disbelief, uncertainty, priorProbability)
		
		return opinionQuantifier
		
	}
	
	def double opinionQuantifierToProbability(OpinionQuantifier opinionQuantifier){
		val double probability = opinionQuantifier.belief + opinionQuantifier.priorProbability * opinionQuantifier.uncertainty
		return probability
		
	}

	def void shapePolicy(Policy policy, List<Opinion> opinionList) {
		//TODO kyanna
		// for each item in opinionList
			// get policy entry theta as probability
			// probabilityToOpinion
			// fuse policyOpinion with advisorOpinion
			// opinionToProbability 
	}
}

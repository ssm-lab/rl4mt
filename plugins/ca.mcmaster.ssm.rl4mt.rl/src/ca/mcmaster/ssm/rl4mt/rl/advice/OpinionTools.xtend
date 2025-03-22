package ca.mcmaster.ssm.rl4mt.rl.advice

import ca.mcmaster.ssm.rl4mt.rl.Environment
import ca.mcmaster.ssm.rl4mt.rl.Policy
import ca.mcmaster.ssm.rl4mt.rl.State
import java.util.List

class OpinionTools {

	def List<Opinion> compileAdviceToOpinion(Advice advice, double uncertainty) {
		// set b,d,u,a
		val double belief = normalizeForBeliefUncertainty(advice.value, uncertainty)
		val double disbelief = 1.0 - (belief + uncertainty)

		// get neighboring states
		// create opinions
		return null
	}

	def double normalizeForBeliefUncertainty(int value, double uncertainty) {
		val double belief = (value + 2.0) * ((1.0 - uncertainty) / (4.0))
		return belief
	}

	def List<State> getNeighboringStates(Environment environment) {
		return environment.getNeighboringStates()
	}

	def Opinion opinionFusion(Opinion opinion1, Opinion opinion2) {}

	def void shapePolicy(Policy policy, List<Opinion> opinions) {}
}

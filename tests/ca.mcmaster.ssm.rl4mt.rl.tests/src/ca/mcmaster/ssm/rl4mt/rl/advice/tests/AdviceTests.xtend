package ca.mcmaster.ssm.rl4mt.rl.advice.tests

import ca.mcmaster.ssm.rl4mt.rl.advice.Opinion
import ca.mcmaster.ssm.rl4mt.rl.advice.OpinionQuantifier
import ca.mcmaster.ssm.rl4mt.rl.advice.OpinionTools
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test

import static org.junit.Assert.assertEquals
import static org.junit.Assert.assertTrue
import static org.junit.Assert.assertThrows
import ca.mcmaster.ssm.rl4mt.rl.advice.Advice
import ca.mcmaster.ssm.rl4mt.rl.rlFactory
import ca.mcmaster.ssm.rl4mt.rl.impl.StateImpl
import ca.mcmaster.ssm.rl4mt.rl.impl.EnvironmentImpl

class AdviceTests {

	var OpinionTools opinionTools

	@BeforeEach
	def void setUp() {
		this.opinionTools = new OpinionTools
	}

	@AfterEach
	def void tearDown() {
		this.opinionTools = null
	}

	@Test
	def void testNormalizeBeliefUncertaintyWithNoUncertainty() {
		val int value = 2
		val double uncertainty = 0.0
		val double expectedBelief = 1.0
		assertEquals(expectedBelief, this.opinionTools.normalizeForBeliefUncertainty(value, uncertainty), 0.01)

	}

	@Test
	def void testNormalizeBeliefUncertaintyWithCompleteUncertainty() {
		val int value = 2
		val double uncertainty = 1.0
		val double expectedBelief = 0.0
		assertEquals(expectedBelief, this.opinionTools.normalizeForBeliefUncertainty(value, uncertainty), 0.01)

	}

	@Test
	def void testNormalizeBeliefUncertaintyWithParameters() {
		val int value = 2
		val double uncertainty = 0.5
		val double expectedBelief = 0.5
		assertEquals(expectedBelief, this.opinionTools.normalizeForBeliefUncertainty(value, uncertainty), 0.01)

	}

	@Test
	def void testOpinionFusion() {
		val Opinion expectedFusedOpinion = new Opinion(null, null, new OpinionQuantifier(0.81, 0.12, 0.08, 0.5))
		val Opinion opinion1 = new Opinion(null, null, new OpinionQuantifier(0.5, 0.2, 0.3, 0.5))
		val Opinion opinion2 = new Opinion(null, null, new OpinionQuantifier(0.7, 0.0, 0.3, 0.5))
		val Opinion fusedOpinion = this.opinionTools.opinionFusion(opinion1, opinion2)

		assertEquals(expectedFusedOpinion.opinionQuantifier.belief, fusedOpinion.opinionQuantifier.belief, 0.1)
		assertEquals(expectedFusedOpinion.opinionQuantifier.disbelief, fusedOpinion.opinionQuantifier.disbelief, 0.1)
		assertEquals(expectedFusedOpinion.opinionQuantifier.uncertainty, fusedOpinion.opinionQuantifier.uncertainty,
			0.1)
		assertEquals(expectedFusedOpinion.opinionQuantifier.priorProbability,
			fusedOpinion.opinionQuantifier.priorProbability, 0.1)

	}

	@Test
	def void testProbabilityToOpinion() {
		val double probability = 0.25
		val opinionQuantifier = this.opinionTools.probabilityToOpinionQuantifier(probability)

		val double expectedBelief = 0.25
		val double expectedDisbelief = 0.75
		val double expectedUncertainty = 0.0
		val double expectedPriorProbability = 0.25

		assertEquals(expectedBelief, opinionQuantifier.belief, 0.01)
		assertEquals(expectedDisbelief, opinionQuantifier.disbelief, 0.01)
		assertEquals(expectedUncertainty, opinionQuantifier.uncertainty, 0.01)
		assertEquals(expectedPriorProbability, opinionQuantifier.priorProbability, 0.01)
	}

	@Test
	def void testOpinionQuantifierToProbability() {
		val opinionQuantifier = new OpinionQuantifier(0.5, 0.25, 0.25, 0.5)
		val double expectedProbability = 0.625

		assertEquals(expectedProbability, this.opinionTools.opinionQuantifierToProbability(opinionQuantifier), 0.01)

	}

}

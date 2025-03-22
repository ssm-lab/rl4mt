package ca.mcmaster.ssm.rl4mt.rl.advice.tests

import ca.mcmaster.ssm.rl4mt.rl.State
import ca.mcmaster.ssm.rl4mt.rl.advice.Advice
import ca.mcmaster.ssm.rl4mt.rl.advice.OpinionTools
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import static org.junit.Assert.assertEquals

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
	def void smokeTests() {
		val State state = null

		val adviceList = #[new Advice(state, 1), new Advice(state, 1)]

		val opinions = adviceList.map[opinionTools.compileAdviceToOpinion(it, 0.5)].flatten.toList
		println(opinions)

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
}

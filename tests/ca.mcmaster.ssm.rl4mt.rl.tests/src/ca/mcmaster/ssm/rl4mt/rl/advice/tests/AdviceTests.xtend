package ca.mcmaster.ssm.rl4mt.rl.advice.tests

import ca.mcmaster.ssm.rl4mt.rl.State
import ca.mcmaster.ssm.rl4mt.rl.advice.Advice
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test

import static org.junit.Assert.assertEquals
import ca.mcmaster.ssm.rl4mt.rl.rlFactory

class AdviceTests {

	@BeforeEach
	def void setUp() {}

	@AfterEach
	def void tearDown() {
	}
	
	@Test
	def void smokeTests() {
		val State state = null
		
		val advice = new Advice(state, 1)
		assertEquals(state, advice.state)
	}
}

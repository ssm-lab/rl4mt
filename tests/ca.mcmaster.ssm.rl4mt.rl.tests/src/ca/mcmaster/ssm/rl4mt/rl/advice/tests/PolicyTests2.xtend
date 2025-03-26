package ca.mcmaster.ssm.rl4mt.rl.advice.tests

import org.junit.Test

import static org.junit.Assert.assertArrayEquals

class PolicyTests2 {

	@Test
	def void testGetReturns() {
		val rewards = #[1, 2, 0]

		val GAMMA = 1.0

		val returns = rewards.map [ reward |
			val index = rewards.indexOf(reward)
			rewards.take(rewards.size - index).fold(0.0)[sum, item|GAMMA * (sum + item )]
		]

		print(returns)

		assertArrayEquals(returns, #[3.0, 3.0, 1.0])
	}
}

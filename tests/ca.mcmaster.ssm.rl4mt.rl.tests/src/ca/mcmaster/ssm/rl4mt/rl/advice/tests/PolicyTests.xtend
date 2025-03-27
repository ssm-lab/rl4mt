package ca.mcmaster.ssm.rl4mt.rl.advice.tests

import java.util.List
import org.junit.Test
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.BeforeEach

class PolicyTests {

	@BeforeEach
	def void setUp() {
	}

	@AfterEach
	def void tearDown() {
	}

	@Test
	def void returnTest() {
		val rewards = #[1, 2, 3].toList // expected returns = [6.0, 5.0, 3.0]

//		val temp0 = rewards.take(rewards.size - 0).fold(0.0)[sum, item|item + sum]
//		val temp1 = rewards.take(rewards.size - 1).fold(0.0)[sum, item|item + sum]
//		val temp2 = rewards.take(rewards.size - 2).fold(0.0)[sum, item|item + sum]
//
//		println(temp0)
//		println(temp1)
//		println(temp2)

		var List<Double> returns = newArrayList()
		
		for (var i = 0; i < rewards.size; i++) {
			val rewardSlice = rewards.drop(i) // rewards sliced from [i : end]
			returns.add(rewardSlice.fold(0.0)[sum, item|sum + item])

		// temp.add(rewards.take(rewards.size - i).fold(0.0)[sum, item|item + sum]) 
		}

		println('''Returns : «returns»''')
	}

}

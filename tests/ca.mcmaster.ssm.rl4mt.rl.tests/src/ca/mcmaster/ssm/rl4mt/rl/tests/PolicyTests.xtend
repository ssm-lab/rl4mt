package ca.mcmaster.ssm.rl4mt.rl.tests

import org.junit.jupiter.api.Test
import ca.mcmaster.ssm.rl4mt.rl.State
import ca.mcmaster.ssm.rl4mt.rl.Action
import java.util.List
import ca.mcmaster.ssm.rl4mt.rl.PolicyTools2

class PolicyTests {
	var State state1
	var State state2
	
	var Action action1
	var Action action2
	
	val List<State> states = #[state1, state2]
	val List<Action> actions = #[action1, action2]
	
	val policy = new PolicyTools2()
	
	@Test
	def void initPolicy() {
		print("test")
		
		policy.initializePolicy(actions, states)

	
	}
}
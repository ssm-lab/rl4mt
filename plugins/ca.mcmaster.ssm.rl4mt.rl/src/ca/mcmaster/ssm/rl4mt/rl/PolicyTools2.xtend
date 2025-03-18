package ca.mcmaster.ssm.rl4mt.rl

import java.util.List

class PolicyTools2 {

	val DEFAULT_THETA = 0.0

	Policy policy

	new(Policy policy) {
		this.policy = policy
	}

	def void initializePolicy(List<Action> actions, List<State> states) {
		for (action : actions) {
			for (state : states) {
				val PolicyEntry policyEntry = rlFactory.eINSTANCE.createPolicyEntry
				policyEntry.action = action
				policyEntry.state = state
				policyEntry.theta = DEFAULT_THETA
				this.policy.entry.add(policyEntry)
			}
		}
		
		println(actions.length)
		println(states.length)
		println(this.policy.entry.size)

		if (this.policy.entry.size != actions.length * states.length)
			throw new IllegalStateException("Incorrect policy dimensions")
	}

	def Action chooseAction(State currentState) {
		//val x = this.policy.entry.filter[it.state==currentState].map[e, a | e.theta.computeProbability, e.action].max
		// TODO Work with lambdas here (I think it's fold)
		return null
	}
	
	def double computeProbability(double theta){
		// TODO Kyanna
		return 0.0
	}

	def void updatePolicy() {
	}

}

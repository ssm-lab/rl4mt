package ca.mcmaster.ssm.rl4mt.rl

import java.util.List

class PolicyTools2 {

	val DEFAULT_THETA = 0.0

	Policy policy

	new(Policy policy) {
		this.policy = policy
	}

	def void initializePolicy(List<Action> actions, List<State> states) {
		for (state : states) {
			for (action : actions) {
				val PolicyEntry policyEntry = rlFactory.eINSTANCE.createPolicyEntry
				policyEntry.action = action
				policyEntry.state = state
				policyEntry.theta = DEFAULT_THETA
				this.policy.entries.add(policyEntry)
			}
		}
		
		println(actions.length)
		println(states.length)
		println(this.policy.entries.size)

		if (this.policy.entries.size != actions.length * states.length)
			throw new IllegalStateException("Incorrect policy dimensions")
	}

	def Action chooseAction(State currentState) {
		val thetas = this.policy.entries.filter[it.state==currentState]
		val probabilities = computeProbability(thetas)
		val action = thetas.get(probabilities.indexOf(probabilities.max)).action
		//val x = this.policy.entry.filter[it.state==currentState].map[e, a | e.theta.computeProbability, e.action].max
		// TODO Work with lambdas here (I think it's fold)
		return action
	}
	
	def List<Double> computeProbability(Iterable<PolicyEntry> policyEntries){
	    // store logits
	    val List<Double> logits = newArrayList()
	    for (entry : policyEntries) {
	        logits.add(entry.theta)
	    }
	
	    val double maxLogit = logits.max
	
	    // compute softmax
	    val int numActions = logits.size
	    val probs = newArrayOfSize(numActions)
		
	    var double sumExp = 0.0
	    for (var i = 0; i < numActions; i++) {
	    	probs.set(i, Math.exp(logits.get(i) - maxLogit))
	        sumExp += probs.get(i)
	    }
	
	    // normalize
	    for (var i = 0; i < numActions; i++) {
	        probs.set(i, probs.get(i) / sumExp)
	    }
	
	    return probs 
	}

	def void updatePolicy() {
	}

}

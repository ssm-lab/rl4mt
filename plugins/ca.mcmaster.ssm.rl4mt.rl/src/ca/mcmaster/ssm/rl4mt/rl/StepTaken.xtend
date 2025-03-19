package ca.mcmaster.ssm.rl4mt.rl

class StepTaken {
	val State state
	val Action action
	val double reward

	private new(State state, Action action, Double reward) {
		this.state = state
		this.action = action
		this.reward = reward
	}

	static var StepTaken instance = null

	static def StepTaken getInstance(State state, Action action, double reward) {
		if (instance === null) {
			instance = new StepTaken(state, action, reward)
		}
		return instance
	}

	def State getState() {
		return this.state
	}

	def Action getAction() {
		return this.action
	}

	def Double getReward() {
		return this.reward
	}
}

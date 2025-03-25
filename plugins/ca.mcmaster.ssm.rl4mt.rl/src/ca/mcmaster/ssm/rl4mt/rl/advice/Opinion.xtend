package ca.mcmaster.ssm.rl4mt.rl.advice

import ca.mcmaster.ssm.rl4mt.rl.State
import ca.mcmaster.ssm.rl4mt.rl.Action
import org.eclipse.xtend.lib.annotations.Accessors

class Opinion {
	@Accessors val State state
	@Accessors val Action action
	@Accessors val OpinionQuantifier opinionQuantifier

	new(State state, Action action, OpinionQuantifier opinionQuantifier) {
		this.state = state
		this.action = action
		this.opinionQuantifier = opinionQuantifier
	}

	override toString() {
		'''Opinion on State: «state» Action: «action», OpinionQuantifier: «opinionQuantifier»'''
	}

}

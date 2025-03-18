package ca.mcmaster.ssm.rl4mt.examples.lake.actions

import ca.mcmaster.ssm.rl4mt.rl.Action
import java.util.List

class ActionFactory {
	def List<Action> allActions() {
		val moveRightAction = new MoveRightAction
		val moveLeftAction = new MoveLeftAction

		return #[moveRightAction, moveLeftAction]
	}
}

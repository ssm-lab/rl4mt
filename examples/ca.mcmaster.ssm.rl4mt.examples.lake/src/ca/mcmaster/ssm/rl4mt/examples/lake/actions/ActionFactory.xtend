package ca.mcmaster.ssm.rl4mt.examples.lake.actions

import ca.mcmaster.ssm.rl4mt.rl.Action
import ca.mcmaster.ssm.rl4mt.rl.Agent
import java.util.List

class ActionFactory {

	def List<Action> allActions(Agent agent) {
		val moveLeftAction = new MoveLeftAction
		val moveDownAction = new MoveDownAction
		val moveRightAction = new MoveRightAction
		val moveUpAction = new MoveUpAction

		val List<Action> allActions = #[moveLeftAction, moveDownAction, moveRightAction, moveUpAction]

		agent.actions.addAll(allActions)

		return allActions
	}
}

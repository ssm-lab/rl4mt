package ca.mcmaster.ssm.rl4mt.examples.lake.actions

import ca.mcmaster.ssm.rl4mt.rl.Action
import ca.mcmaster.ssm.rl4mt.rl.Agent
import java.util.List

class ActionFactory {

	def List<Action> allActions(Agent agent) {
		val moveLeftAction = new MoveLeftAction
		val moveRightAction = new MoveRightAction
		val moveUpAction = new MoveUpAction
		val moveDownAction = new MoveDownAction

		val List<Action> allActions = #[moveLeftAction, moveRightAction, moveUpAction, moveDownAction]

		agent.actions.addAll(allActions)

		return allActions
	}
}

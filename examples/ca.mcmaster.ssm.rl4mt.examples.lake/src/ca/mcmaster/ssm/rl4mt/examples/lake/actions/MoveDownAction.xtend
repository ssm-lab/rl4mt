package ca.mcmaster.ssm.rl4mt.examples.lake.actions

import ca.mcmaster.ssm.rl4mt.lake.lake.Lake
import ca.mcmaster.ssm.rl4mt.lake.lake.Tile
import ca.mcmaster.ssm.rl4mt.lake.lake.impl.MoveDownImpl
import ca.mcmaster.ssm.rl4mt.rl.Agent

class MoveDownAction extends MoveDownImpl {

	override execute(Agent agent) {
		val lake = (agent.eContainer as Lake)
		val tile = (agent.currentState as Tile)
		lake.states.findFirst[(it as Tile).x == tile.x && (it as Tile).y == tile.y + 1]

		val previousState = agent.currentState
		agent.currentState = null

		println('''Agent is moving right from tile («(previousState as Tile).x», «(previousState as Tile).y»).''')
		agent.currentState = lake.states.findFirst[(it as Tile).x == tile.x + 1 && (it as Tile).y == tile.y]
	}

}

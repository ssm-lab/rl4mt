package ca.mcmaster.ssm.rl4mt.examples.lake.actions

import ca.mcmaster.ssm.rl4mt.lake.lake.Lake
import ca.mcmaster.ssm.rl4mt.lake.lake.Tile
import ca.mcmaster.ssm.rl4mt.lake.lake.impl.MoveLeftImpl
import ca.mcmaster.ssm.rl4mt.rl.Agent

class MoveLeftAction extends MoveLeftImpl {

	override execute(Agent agent) {
		val lake = (agent.eContainer as Lake)
		val tile = (agent.currentState as Tile)

		val previousState = agent.currentState
		agent.currentState = null

		println('''Agent is moving left from tile («(previousState as Tile).x», «(previousState as Tile).y»).''')
		val newState = lake.states.findFirst[(it as Tile).x == tile.x - 1 && (it as Tile).y == tile.y]
		
		if (newState !== null) {
			agent.currentState = newState
		} else {
			agent.currentState = previousState
		}
	}

}

package ca.mcmaster.ssm.rl4mt.examples.lake.actions

import ca.mcmaster.ssm.rl4mt.lake.lake.Lake
import ca.mcmaster.ssm.rl4mt.lake.lake.Tile
import ca.mcmaster.ssm.rl4mt.lake.lake.impl.MoveDownImpl
import ca.mcmaster.ssm.rl4mt.rl.Agent
import org.apache.log4j.Logger

class MoveDownAction extends MoveDownImpl {
	extension Logger logger = Logger.getLogger(MoveDownAction)

	override execute(Agent agent) {
		val lake = (agent.eContainer as Lake)
		val tile = (agent.currentState as Tile)

		val previousState = agent.currentState

		debug('''Agent is moving down from tile («(previousState as Tile).x», «(previousState as Tile).y»).''')
		val newState = lake.states.findFirst[(it as Tile).x == tile.x && (it as Tile).y == tile.y + 1]

		if (newState !== null) {
			agent.currentState = newState
		} else {
			agent.currentState = previousState
		}
	}

}

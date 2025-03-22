package ca.mcmaster.ssm.rl4mt.examples.lake.actions

import ca.mcmaster.ssm.rl4mt.examples.lake.navigation.Direction
import ca.mcmaster.ssm.rl4mt.examples.lake.navigation.StateNavigation
import ca.mcmaster.ssm.rl4mt.lake.lake.Lake
import ca.mcmaster.ssm.rl4mt.lake.lake.Tile
import ca.mcmaster.ssm.rl4mt.lake.lake.impl.MoveLeftImpl
import ca.mcmaster.ssm.rl4mt.rl.Agent
import org.apache.log4j.Logger

class MoveLeftAction extends MoveLeftImpl {
	extension Logger logger = Logger.getLogger(MoveLeftAction)
	extension StateNavigation stateNavigation

	override execute(Agent agent) {
		val lake = (agent.eContainer as Lake)
		val tile = (agent.currentState as Tile)

		this.stateNavigation = new StateNavigation(lake)

		val previousState = agent.currentState

		debug('''Agent is moving left from tile («(previousState as Tile).x», «(previousState as Tile).y»).''')
		var newState = tile.navigate(Direction.LEFT)

		if (newState === null) {
			newState = agent.currentState
		}

		agent.currentState = newState
		return newState
	}

}

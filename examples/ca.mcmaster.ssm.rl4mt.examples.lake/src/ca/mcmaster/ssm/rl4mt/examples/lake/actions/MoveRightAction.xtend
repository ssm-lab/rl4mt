package ca.mcmaster.ssm.rl4mt.examples.lake.actions

import ca.mcmaster.ssm.rl4mt.examples.lake.navigation.StateNavigation
import ca.mcmaster.ssm.rl4mt.lake.lake.Direction
import ca.mcmaster.ssm.rl4mt.lake.lake.Lake
import ca.mcmaster.ssm.rl4mt.lake.lake.Tile
import ca.mcmaster.ssm.rl4mt.lake.lake.impl.MoveRightImpl
import ca.mcmaster.ssm.rl4mt.rl.Agent
import org.apache.log4j.Logger

class MoveRightAction extends MoveRightImpl {
	extension Logger logger = Logger.getLogger(MoveRightAction)
	extension StateNavigation stateNavigation
	
	new(){
		this.direction = Direction.RIGHT
	}

	override execute(Agent agent) {
		val lake = (agent.eContainer as Lake)
		val tile = (agent.currentState as Tile)

		this.stateNavigation = new StateNavigation(lake)

		val previousState = agent.currentState

		debug('''Agent is moving right from tile («(previousState as Tile).x», «(previousState as Tile).y»).''')
		var newState = tile.navigate(this.direction)

		if (newState === null) {
			newState = agent.currentState
		}

		agent.currentState = newState
		return newState
	}

}

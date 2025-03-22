package ca.mcmaster.ssm.rl4mt.examples.lake.navigation

import ca.mcmaster.ssm.rl4mt.lake.lake.Tile
import ca.mcmaster.ssm.rl4mt.rl.Environment

class StateNavigation {

	extension Environment environment

	new(Environment environment) {
		this.environment = environment
	}

	def navigate(Tile tile, Direction direction) {
		switch direction {
			case Direction.LEFT: return states.findFirst[(it as Tile).x == tile.x - 1 && (it as Tile).y == tile.y]
			case Direction.RIGHT: return states.findFirst[(it as Tile).x == tile.x + 1 && (it as Tile).y == tile.y]
			case Direction.UP: return states.findFirst[(it as Tile).x == tile.x && (it as Tile).y == tile.y - 1]
			case Direction.DOWN: return states.findFirst[(it as Tile).x == tile.x && (it as Tile).y == tile.y + 1]
			default: throw new IllegalArgumentException("Illegal direction")
		}
	}
}

package ca.mcmaster.ssm.rl4mt.examples.lake.navigation

import ca.mcmaster.ssm.rl4mt.lake.lake.Tile
import ca.mcmaster.ssm.rl4mt.rl.Environment

class StateNavigation {

	extension Environment environment

	new(Environment environment) {
		this.environment = environment
	}

	def navigateLeft(Tile tile) {
		return states.findFirst[(it as Tile).x == tile.x - 1 && (it as Tile).y == tile.y]
	}

	def navigateRight(Tile tile) {
		return states.findFirst[(it as Tile).x == tile.x + 1 && (it as Tile).y == tile.y]
	}

	def navigateUp(Tile tile) {
		return states.findFirst[(it as Tile).x == tile.x && (it as Tile).y == tile.y - 1]
	}

	def navigateDown(Tile tile) {
		return states.findFirst[(it as Tile).x == tile.x && (it as Tile).y == tile.y + 1]
	}

}

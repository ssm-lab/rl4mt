package ca.mcmaster.ssm.rl4mt.examples.lake.tests

import ca.mcmaster.ssm.rl4mt.lake.lake.LakeFactory
import ca.mcmaster.ssm.rl4mt.lake.lake.Tile
import java.util.List

class MapTools {
	extension LakeFactory lakeFactory = LakeFactory.eINSTANCE

	val size = 12

	val List<List<Integer>> holeCoordinates = #[
		#[0, 4],
		#[0, 5],
		#[1, 4],
		#[1, 5],
		#[1, 7],
		#[1, 8],
		#[1, 9],
		#[1, 11],
		#[2, 7],
		#[3, 0],
		#[3, 7],
		#[4, 4],
		#[4, 9],
		#[5, 5],
		#[6, 3],
		#[6, 4],
		#[6, 5],
		#[6, 7],
		#[7, 1],
		#[7, 3],
		#[8, 3],
		#[9, 1],
		#[9, 4],
		#[9, 6],
		#[10, 1],
		#[10, 4],
		#[11, 10]
	]

	def generateMap() {
		val lake = createLake

		for (var x = 0; x < size; x++) {
			for (var y = 0; y < size; y++) {
				var Tile tile
				if (x == 0 && y == 0) {
					// create start
					tile = createStartTile
					tile.terminating = false
				} else if (x == (size - 1) && y == (size - 1)) {
					// create goal
					tile = createGoalTile
					tile.terminating = true
					tile.reward = 100.0
				} else if (holeCoordinates.contains(#[x, y])) {
					// create hole
					tile = createHoleTile
					tile.terminating = true
					tile.reward = -10.0
				} else {
					// create frozen
					tile = createFrozenTile
					tile.terminating = false
					if (x > 2 || y > 2) {
						tile.reward = 5.0
					} else if (x > 4 || y > 4) {
						tile.reward = 10.0
					} else if (x > 6 || y > 6) {
						tile.reward = 15.0
					}
				}
				tile.x = x
				tile.y = y
				lake.states.add(tile)
			}
		}

		return lake
	}

}

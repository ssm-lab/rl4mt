package ca.mcmaster.ssm.rl4mt.examples.lake.tests

import ca.mcmaster.ssm.rl4mt.examples.lake.environment.LakeEnvironment
import ca.mcmaster.ssm.rl4mt.lake.lake.LakeFactory
import ca.mcmaster.ssm.rl4mt.lake.lake.Tile
import java.util.List

class MapTools {
	extension LakeFactory lakeFactory = LakeFactory.eINSTANCE

	val size = 12

	val List<List<Integer>> holeCoordinates12 = #[
		#[4, 0],
		#[5, 0],
		#[4, 1],
		#[5, 1],
		#[7, 1],
		#[8, 1],
		#[9, 1],
		#[11, 1],
		#[7, 2],
		#[0, 3],
		#[7, 3],
		#[4, 4],
		#[9, 4],
		#[5, 5],
		#[3, 6],
		#[4, 6],
		#[5, 6],
		#[7, 6],
		#[1, 7],
		#[3, 7],
		#[3, 8],
		#[1, 9],
		#[4, 9],
		#[6, 9],
		#[1, 10],
		#[4, 10],
		#[10, 11]
	]

	val holeCoordinates = holeCoordinates12

	def generateMap() {
		val lake = new LakeEnvironment()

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
					tile.reward = 1.0
				} else if (holeCoordinates.contains(#[x, y])) {
					// create hole
					tile = createHoleTile
					tile.terminating = true
					tile.reward = 0.0
				} else {
					// create frozen
					tile = createFrozenTile
					tile.terminating = false
					tile.reward = 0.0
				}
				tile.x = x
				tile.y = y
				lake.states.add(tile)
			}
		}
		lake.size = this.size
		return lake
	}

}

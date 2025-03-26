package ca.mcmaster.ssm.rl4mt.examples.lake.tests

import ca.mcmaster.ssm.rl4mt.examples.lake.environment.LakeEnvironment
import ca.mcmaster.ssm.rl4mt.lake.lake.LakeFactory
import ca.mcmaster.ssm.rl4mt.lake.lake.Tile
import java.util.List

class MapTools {
	extension LakeFactory lakeFactory = LakeFactory.eINSTANCE

	val size = 12

	val List<List<Integer>> holeCoordinates3 = #[]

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
//		#[4, 4],
		#[9, 4],
//		#[5, 5],
		#[3, 6],
		#[4, 6],
	//	#[5, 6],
		//#[7, 6],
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

	val List<List<Integer>> holeCoordinates8 = #[
		#[0, 5],
		#[0, 6],
		#[7, 5],
		#[1, 0],
		#[1, 7],
		#[2, 0],
		#[2, 7],
		#[3, 0],
		#[6, 7],
		#[4, 1],
		#[4, 3],
		#[5, 4],
		#[6, 5]
	]

	// this is from running example figure
	val List<List<Integer>> holeCoordinates4EZ = #[
		#[1, 1],
		#[3, 1],
		#[3, 2], 
		#[0, 3]
	]

	val List<List<Integer>> holeCoordinates4EXPERT = #[
		#[2, 0],
		#[2, 2],
		#[2, 3]
	]

	val holeCoordinates = holeCoordinates12

	def generateMap() {
		// val lake = createLake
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
				/* 
				 * if (x > 2 || y > 2) {
				 * 	tile.reward = 5.0
				 * } else if (x > 4 || y > 4) {
				 * 	tile.reward = 10.0
				 * } else if (x > 6 || y > 6) {
				 * 	tile.reward = 15.0
				 * }
				 * 
				 */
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

package ca.mcmaster.ssm.rl4mt.utils

import java.util.List
import ca.mcmaster.ssm.rl4mt.examples.lake.LakeFactory
import ca.mcmaster.ssm.rl4mt.examples.lake.Tile

class MapTools {
	extension LakeFactory lakeFactory = LakeFactory.eINSTANCE
	
	val size = 12

    val List<List<Integer>> holeCoordinates = #[
    	#[0,4], #[0,5], #[1,4], #[1,5], #[1,7], 
    	#[1,8], #[1,9], #[1,11], #[2,7],#[3,0], 
    	#[3,7], #[4,4], #[4,9], #[5,5], #[6,3], 
    	#[6,4], #[6,5], #[6,7], #[7,1], #[7,3], 
    	#[8,3], #[9,1], #[9,4], #[9,6], #[10,1], 
    	#[10,4], #[11,10]
    ]
    
    def generateMap(){
    	val lake = createLake
    	
    	for (var x = 0; x < size; x++) {
    		for (var y = 0; y < size; y++) {
    			var Tile tile
    			if (x == 0 && y == 0) {
    				//create start
    				tile = createStartTile
    			}
    			else if (x == (size - 1) && y == (size - 1)) {
    				// create goal
    				tile = createGoalTile
    			}
    			else if (holeCoordinates.contains(#[x,y])) {
    				// create hole
					tile = createHoleTile
    			}
    			else {
    				// create frozen
					tile = createFrozenTile
    			}
    			tile.x = x
    			tile.y = y
    			lake.tiles.add(tile)
    		} 
    	}
    	return lake
    }
   
}


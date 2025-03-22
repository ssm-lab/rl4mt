package ca.mcmaster.ssm.rl4mt.examples.lake.navigation

import ca.mcmaster.ssm.rl4mt.lake.lake.Direction
import ca.mcmaster.ssm.rl4mt.lake.lake.Move
import ca.mcmaster.ssm.rl4mt.lake.lake.Tile
import ca.mcmaster.ssm.rl4mt.rl.Environment
import ca.mcmaster.ssm.rl4mt.rl.PolicyEntry
import ca.mcmaster.ssm.rl4mt.rl.State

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

	/**
	 * @thisTile The tile whose position is being checked
	 * @referenceTile The tile to which @thisTile is being compared
	 * 
	 * Checks if @thisTile is the left tile of @referenceTile. Mind the order of parameters!
	 */
	def leftTileOf(Tile thisTile, Tile referenceTile) {
		return thisTile.x == referenceTile.x - 1 && thisTile.y == referenceTile.y
	}

	/**
	 * @thisTile The tile whose position is being checked
	 * @referenceTile The tile to which @thisTile is being compared
	 * 
	 * Checks if @thisTile is the right tile of @referenceTile. Mind the order of parameters!
	 */
	def rightTileOf(Tile thisTile, Tile referenceTile) {
		return thisTile.x == referenceTile.x + 1 && thisTile.y == referenceTile.y
	}

	/**
	 * @thisTile The tile whose position is being checked
	 * @referenceTile The tile to which @thisTile is being compared
	 * 
	 * Checks if @thisTile is the bottom tile of @referenceTile. Mind the order of parameters!
	 */
	def bottomTileOf(Tile thisTile, Tile referenceTile) {
		return thisTile.x == referenceTile.x && thisTile.y == referenceTile.y + 1
	}

	/**
	 * @thisTile The tile whose position is being checked
	 * @referenceTile The tile to which @thisTile is being compared
	 * 
	 * Checks if @thisTile is the top tile of @referenceTile. Mind the order of parameters!
	 */
	def topTileOf(Tile thisTile, Tile referenceTile) {
		return thisTile.x == referenceTile.x && thisTile.y == referenceTile.y - 1
	}

	/**
	 * @thisTile The tile whose position is being checked
	 * @referenceTile The tile to which @thisTile is being compared
	 * 
	 * Checks if @thisTile is a neighbor tile of @referenceTile. Mind the order of parameters!
	 */
	def neighborTileOf(Tile thisTile, Tile referenceTile) {
		val isLeftTileOf = thisTile.leftTileOf(referenceTile)
		val isRightTileOf = thisTile.rightTileOf(referenceTile)
		val isBottomTileOf = thisTile.bottomTileOf(referenceTile)
		val isTopTileOf = thisTile.topTileOf(referenceTile)

		return isLeftTileOf || isRightTileOf || isBottomTileOf || isTopTileOf
	}

	/**
	 * @returns the {@Direction} in which @thisTile is situated from @referenceTile 
	 * @thisTile The tile whose position is being checked
	 * @referenceTile The tile to which @thisTile is being compared
	 * 
	 * Checks if @thisTile is a neighbor tile of @referenceTile. Mind the order of parameters!
	 */
	def positionWithRespectToTile(Tile thisTile, Tile referenceTile) {
		if (thisTile.leftTileOf(referenceTile)) {
			return Direction.LEFT
		} else if (thisTile.rightTileOf(referenceTile)) {
			return Direction.RIGHT
		} else if (thisTile.bottomTileOf(referenceTile)) {
			return Direction.DOWN
		} else if (thisTile.topTileOf(referenceTile)) {
			return Direction.UP
		} else {
			throw new IllegalArgumentException("Illegal direction")
		}
	}

	/**
	 * @returns true if a {@link PolicyEntry} that has a neighboring {@link State} to @state also has an {@Action} that points to @state
	 */
	def boolean navigatesToState(PolicyEntry thisPolicyEntry, State state) {
		val tileInPolicyEntry = thisPolicyEntry.state as Tile
		val moveInPolicyEntry = thisPolicyEntry.action as Move
		val referenceTile = state as Tile

		val positionOfTileWRTTheReferenceTile = tileInPolicyEntry.positionWithRespectToTile(referenceTile)
		val directionOfActionInTheTile = moveInPolicyEntry.direction

		return positionOfTileWRTTheReferenceTile.isOppositeDirectionOf(directionOfActionInTheTile)
	}
	
	/**
	 * @returns the opposite {@link Direction} of another {@link Direction}
	 */
	def Direction oppositeDirection(Direction direction) {
		switch (direction) {
			case direction.equals(LEFT): return Direction.RIGHT
			case direction.equals(RIGHT): return Direction.LEFT
			case direction.equals(UP): return Direction.DOWN
			case direction.equals(DOWN): return Direction.UP
		}
	}

	/**
	 * @returns true if a {@link Direction} is the opposite of another {@link Direction}
	 */
	def boolean isOppositeDirectionOf(Direction direction1, Direction direction2) {
		return direction1.oppositeDirection.equals(direction2)
	}
}

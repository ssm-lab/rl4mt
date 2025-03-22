package ca.mcmaster.ssm.rl4mt.examples.lake.environment

import ca.mcmaster.ssm.rl4mt.examples.lake.navigation.StateNavigation
import ca.mcmaster.ssm.rl4mt.lake.lake.Tile
import ca.mcmaster.ssm.rl4mt.lake.lake.impl.LakeImpl
import ca.mcmaster.ssm.rl4mt.rl.State
import org.eclipse.emf.common.util.BasicEList

class LakeEnvironment extends LakeImpl {

	extension StateNavigation = new StateNavigation(this)

	override getNeighboringStates(State state) {
		val tile = state as Tile
		val neighbors = #[tile.navigateLeft, tile.navigateRight, tile.navigateUp, tile.navigateDown].filter[it | it !== null]

		val list = new BasicEList<State>()
		list.addAll(neighbors)

		return list
		
		// TODO: this should return (state, action) pairs that lead to the advised state!
	}

}

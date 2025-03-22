package ca.mcmaster.ssm.rl4mt.examples.lake.environment

import ca.mcmaster.ssm.rl4mt.examples.lake.navigation.Direction
import ca.mcmaster.ssm.rl4mt.examples.lake.navigation.StateNavigation
import ca.mcmaster.ssm.rl4mt.lake.lake.Tile
import ca.mcmaster.ssm.rl4mt.lake.lake.impl.LakeImpl
import ca.mcmaster.ssm.rl4mt.rl.PolicyEntry
import ca.mcmaster.ssm.rl4mt.rl.State
import org.eclipse.emf.common.util.BasicEList
import org.eclipse.emf.common.util.EList

class LakeEnvironment extends LakeImpl {

	extension StateNavigation = new StateNavigation(this)

	override EList<PolicyEntry> getNeighboringStatesPolicyEntries(State state) {
		val policy = this.agent.policy
		val tile = state as Tile

		val neighboringStatesPolicyEntries = #[tile.navigate(Direction.LEFT), tile.navigate(Direction.RIGHT),
			tile.navigate(Direction.UP), tile.navigate(Direction.DOWN)].filter [ it |
			it !== null
		]

		val list = new BasicEList<State>()
		list.addAll(neighboringStatesPolicyEntries)

		return null

	// TODO: this should return (state, action) pairs that lead to the advised state!
	}

}

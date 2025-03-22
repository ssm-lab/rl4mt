package ca.mcmaster.ssm.rl4mt.examples.lake.environment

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

		val neighbors = this.states.filter[(it as Tile).neighborTileOf(tile)]

		val policyEntriesOfInterest = policy.entries.filter [
			neighbors.contains(it.state)
		].filter [
			it.navigatesToState(state)
		]

		val list = new BasicEList<PolicyEntry>()
		list.addAll(policyEntriesOfInterest)

		return list
	}

}

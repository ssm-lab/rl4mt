package ca.mcmaster.ssm.rl4mt.examples.lake.environment

import ca.mcmaster.ssm.rl4mt.lake.lake.Tile
import ca.mcmaster.ssm.rl4mt.lake.lake.impl.LakeImpl
import ca.mcmaster.ssm.rl4mt.rl.State

class LakeEnvironment extends LakeImpl{
	
	override getNeighboringStates(State state) {
		return this.states // TODO istvan 
	}
	
}
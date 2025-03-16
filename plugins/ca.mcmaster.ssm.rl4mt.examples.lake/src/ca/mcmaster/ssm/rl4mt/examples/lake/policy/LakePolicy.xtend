package ca.mcmaster.ssm.rl4mt.examples.lake.policy

import ca.mcmaster.ssm.rl4mt.rl.impl.PolicyImpl
import org.eclipse.emf.common.util.EList
import ca.mcmaster.ssm.rl4mt.rl.Action
import ca.mcmaster.ssm.rl4mt.rl.State

class LakePolicy extends PolicyImpl{
	
	override initializePolicy(EList<Action> actions, EList<State> states) {
		super.initializePolicy(actions, states)
	}
	
	override chooseAction(State currentState) {
		super.chooseAction(currentState)
	}
	
	def void updatePolicy() {
		
	}
	
}
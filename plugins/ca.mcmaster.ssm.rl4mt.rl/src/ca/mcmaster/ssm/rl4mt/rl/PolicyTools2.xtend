package ca.mcmaster.ssm.rl4mt.rl

import java.util.List
import ca.mcmaster.ssm.rl4mt.rl.rlPackage.Literals

class PolicyTools2 {
	
	def void initializePolicy(List<Action> actions, List<State> states) {
		
		//for state in states
		for (var x = 0; x < states.size; x++) {
			// for action in actions
			for (var y = 0; y < actions.size; y++) {
				var PolicyEntry policyEntry 
				//create a PolicyEntry 
				policyEntry.theta = 0.0		
			}
		}
	}

	def Action chooseAction(State currentState) {
		// get all PolicyEntries associated with currentState
	}

	def void updatePolicy() {
	}

}

package ca.mcmaster.ssm.rl4mt.rl.agent

import ca.mcmaster.ssm.rl4mt.rl.StepTaken
import ca.mcmaster.ssm.rl4mt.rl.impl.AgentImpl
import java.util.List

class StateRecordingAgent extends AgentImpl {
	var List<StepTaken> stepsTakens = #[]

}

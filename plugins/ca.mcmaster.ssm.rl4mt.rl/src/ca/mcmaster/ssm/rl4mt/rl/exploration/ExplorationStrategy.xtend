package ca.mcmaster.ssm.rl4mt.rl.exploration

import ca.mcmaster.ssm.rl4mt.rl.Action
import ca.mcmaster.ssm.rl4mt.rl.Agent
import org.apache.log4j.Logger

abstract class ExplorationStrategy {
	extension Logger logger = Logger.getLogger(RandomExploration)

	def abstract Action chooseAction(Agent agent)

	def void terminateEpisode(Agent agent) {
		debug('''TODO: Saving state transition data''')
		println(agent.currentStateTrajectory.stepsTakenInEpisode.size)
		debug('''TODO: Re-initializing agent and environment''')
	}

}

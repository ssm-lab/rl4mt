package ca.mcmaster.ssm.rl4mt.rl.exploration

import ca.mcmaster.ssm.rl4mt.rl.Action
import ca.mcmaster.ssm.rl4mt.rl.Agent
import org.apache.log4j.Level
import org.apache.log4j.Logger

abstract class ExplorationStrategy {
	extension Logger logger = Logger.getLogger(RandomExploration)

	new() {
		Logger.getRootLogger().setLevel(Level.DEBUG)
	}

	def abstract Action chooseAction(Agent agent)

	def void terminateEpisode(Agent agent) {
		debug('''TODO: Saving state transition data''')
		debug('''TODO: Re-initializing agent and environment''')
	}

}

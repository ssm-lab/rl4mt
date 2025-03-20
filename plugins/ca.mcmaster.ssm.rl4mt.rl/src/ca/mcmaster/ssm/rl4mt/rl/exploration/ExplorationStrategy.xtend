package ca.mcmaster.ssm.rl4mt.rl.exploration

import ca.mcmaster.ssm.rl4mt.rl.Action
import ca.mcmaster.ssm.rl4mt.rl.Agent
import org.apache.log4j.Logger
import org.eclipse.xtend.lib.annotations.Accessors

abstract class ExplorationStrategy {
	extension Logger logger = Logger.getLogger(RandomExploration)

	@Accessors var int remainingEpisodes

	new(int maxEpisodes) {
		this.remainingEpisodes = maxEpisodes
	}

	def abstract Action chooseAction(Agent agent)

	def void terminateEpisode(Agent agent) {
		debug('''TODO: Saving state transition data''')
		println(agent.currentStateTrajectory.stepsTakenInEpisode.size)
		remainingEpisodes = remainingEpisodes - 1
		debug('''TODO: Re-initializing agent and environment''')
		executeConcreteTermination(agent)
	}

	def abstract void executeConcreteTermination(Agent agent)

}

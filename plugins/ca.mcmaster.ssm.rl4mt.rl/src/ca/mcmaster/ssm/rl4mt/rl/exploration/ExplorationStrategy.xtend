package ca.mcmaster.ssm.rl4mt.rl.exploration

import ca.mcmaster.ssm.rl4mt.rl.Action
import ca.mcmaster.ssm.rl4mt.rl.Agent
import org.apache.log4j.Logger
import org.eclipse.xtend.lib.annotations.Accessors

abstract class ExplorationStrategy {
	extension Logger logger = Logger.getLogger(RandomExploration)

	@Accessors val int MAX_EPISODES
	@Accessors var int currentEpisodeNumber = 1

	new(int maxEpisodes) {
		this.MAX_EPISODES = maxEpisodes
	}

	def abstract Action chooseAction(Agent agent)
	
	def void prepareNextEpisode(Agent agent){
		currentEpisodeNumber = currentEpisodeNumber + 1
	}

	def abstract void saveStateTrajectoryData(Agent agent)

}

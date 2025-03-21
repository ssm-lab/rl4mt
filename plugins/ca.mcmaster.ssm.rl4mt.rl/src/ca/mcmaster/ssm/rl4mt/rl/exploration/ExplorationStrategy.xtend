package ca.mcmaster.ssm.rl4mt.rl.exploration

import ca.mcmaster.ssm.rl4mt.rl.Action
import ca.mcmaster.ssm.rl4mt.rl.Agent
import java.util.List
import org.apache.log4j.Logger
import org.eclipse.xtend.lib.annotations.Accessors
import java.util.ArrayList

abstract class ExplorationStrategy {
	extension Logger logger = Logger.getLogger(RandomExploration)

	@Accessors val int MAX_EPISODES
	@Accessors var int currentEpisodeNumber = 1
	@Accessors val List<Double> episodeRewards = new ArrayList

	new(int maxEpisodes) {
		this.MAX_EPISODES = maxEpisodes
	}

	def abstract Action chooseAction(Agent agent)
	
	def void prepareNextEpisode(Agent agent){
		currentEpisodeNumber = currentEpisodeNumber + 1
	}

	def abstract void saveStateTrajectoryData(Agent agent)
	
	def abstract void serializeRewardData(Agent agent)

}

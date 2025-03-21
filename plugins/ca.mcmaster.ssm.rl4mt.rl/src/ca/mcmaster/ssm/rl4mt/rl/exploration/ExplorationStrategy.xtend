package ca.mcmaster.ssm.rl4mt.rl.exploration

import ca.mcmaster.ssm.rl4mt.rl.Action
import ca.mcmaster.ssm.rl4mt.rl.Agent
import java.io.FileWriter
import java.io.IOException
import java.io.PrintWriter
import java.util.ArrayList
import java.util.List
import java.util.stream.Collectors
import org.apache.log4j.Logger
import org.eclipse.xtend.lib.annotations.Accessors

abstract class ExplorationStrategy {
	extension Logger logger = Logger.getLogger(RandomExploration)

	val REWARD_FILE_PATH = "data//policyExplorationReward.csv"

	@Accessors val int MAX_EPISODES
	@Accessors var int currentEpisodeNumber = 1
	@Accessors val List<Double> episodeRewards = new ArrayList

	new(int maxEpisodes) {
		this.MAX_EPISODES = maxEpisodes
	}

	def abstract Action chooseAction(Agent agent)

	def void prepareNextEpisode(Agent agent) {
		currentEpisodeNumber = currentEpisodeNumber + 1
	}

	def abstract void saveStateTrajectoryData(Agent agent)

	def void serializeRewardData() {
		debug('''Serializing reward data''')
		val writer = new FileWriter(REWARD_FILE_PATH)
		val collect = this.episodeRewards.stream().map[it.toString].collect(Collectors.joining(","))
		writer.write(collect)
		writer.close()

		try (val pw = new PrintWriter(new FileWriter(REWARD_FILE_PATH))) {
			for (Double num : episodeRewards) {
				pw.println(num);
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
		debug('''Reward data serialized''')
	}

}

package ca.mcmaster.ssm.rl4mt.rl.exploration

import ca.mcmaster.ssm.rl4mt.rl.Action
import ca.mcmaster.ssm.rl4mt.rl.Agent
import java.util.Random
import org.apache.log4j.Logger

class RandomExploration extends ExplorationStrategy {
	extension Logger logger = Logger.getLogger(RandomExploration)

	new(int maxEpisodes) {
		super(maxEpisodes)
	}

	override Action chooseAction(Agent agent) {
		val random = new Random().nextInt(agent.actions.length)
		val chosenAction = agent.actions.get(random)

		debug('''Random number is «random». Will try action «chosenAction».''')

		return chosenAction
	}

	override void saveStateTrajectoryData(Agent agent) {
		debug('''Clearing old state trajectory data''')
		agent.currentStateTrajectory.stepsTakenInEpisode.clear()
	}
	
}

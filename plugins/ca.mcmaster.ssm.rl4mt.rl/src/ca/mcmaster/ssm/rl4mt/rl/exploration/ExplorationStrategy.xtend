package ca.mcmaster.ssm.rl4mt.rl.exploration

import ca.mcmaster.ssm.rl4mt.rl.Action
import ca.mcmaster.ssm.rl4mt.rl.Agent

abstract class ExplorationStrategy {
	def abstract Action chooseAction(Agent agent)
}

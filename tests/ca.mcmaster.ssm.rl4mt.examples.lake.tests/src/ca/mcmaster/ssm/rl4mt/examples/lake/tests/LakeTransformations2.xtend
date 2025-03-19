package ca.mcmaster.ssm.rl4mt.examples.lake.tests

import ca.mcmaster.ssm.rl4mt.examples.lake.actions.MoveDownAction
import ca.mcmaster.ssm.rl4mt.examples.lake.actions.MoveLeftAction
import ca.mcmaster.ssm.rl4mt.examples.lake.actions.MoveRightAction
import ca.mcmaster.ssm.rl4mt.examples.lake.actions.MoveUpAction
import ca.mcmaster.ssm.rl4mt.lake.lake.Lake
import ca.mcmaster.ssm.rl4mt.lake.lake.Tile
import ca.mcmaster.ssm.rl4mt.rl.Action
import ca.mcmaster.ssm.rl4mt.rl.Agent
import ca.mcmaster.ssm.rl4mt.rl.State
import java.util.Random
import org.apache.log4j.Level
import org.apache.log4j.Logger
import org.eclipse.emf.ecore.resource.Resource
import org.eclipse.viatra.query.runtime.api.ViatraQueryEngine
import org.eclipse.viatra.query.runtime.emf.EMFScope
import org.eclipse.viatra.transformation.runtime.emf.modelmanipulation.IModelManipulations
import org.eclipse.viatra.transformation.runtime.emf.modelmanipulation.SimpleModelManipulations
import org.eclipse.viatra.transformation.runtime.emf.rules.EventDrivenTransformationRuleGroup
import org.eclipse.viatra.transformation.runtime.emf.rules.eventdriven.EventDrivenTransformationRuleFactory
import org.eclipse.viatra.transformation.runtime.emf.transformation.eventdriven.EventDrivenTransformation
import queries.LakeQueries

class LakeTransformations2 {
	extension Logger logger = Logger.getLogger(LakeTransformations2)

	extension EventDrivenTransformationRuleFactory ruleFactory = new EventDrivenTransformationRuleFactory
	extension IModelManipulations manipulation
	extension LakeQueries lakeQueries = LakeQueries::instance

	val size = 12

	new(Resource resource) {
		Logger.getRootLogger().setLevel(Level.DEBUG);

		val scope = new EMFScope(resource)
		val engine = ViatraQueryEngine.on(scope)

		this.manipulation = new SimpleModelManipulations(engine)

		debug('''Initialize event-driven transformations''')
		EventDrivenTransformation.forEngine(engine).addRules(rules).build
		debug('''Successfully initialized event-driven transformations''')
	}

	def getRules() {
		new EventDrivenTransformationRuleGroup(
			agentIsDeadRule,
			agentFoundGoalRule,
			agentOnFrozenRule
		)
	}

	val agentIsDeadRule = createRule(agentIsDead).name("AgentIsDeadRule").action [
		println('''Agent is dead! And this is printed in a model transformation.''')
	].build

	val agentFoundGoalRule = createRule(agentFoundGoal).name("AgentFoundGoalRule").action [
		println('''Agent found goal! And this is printed in a model transformation.''')
	].build

	val agentOnFrozenRule = createRule(agentOnFrozen).name("AgentOnFrozenRule").action [
		val action = truck.chooseRandomAction(lake)
		// new StepTaken = action, 
		action.execute(truck)
	].build

	def chooseRandomAction(Agent agent, Lake lake) {
		val random = new Random()
		val randNum = random.nextInt(4)

		debug('''Random number is «randNum». Will try direction «Direction.values.get(randNum)».''')

		val action = agent.getAgentAction(Direction.values.get(randNum))
		
		return action

	/*
	 * switch (randNum) {
	 * 	case 0:
	 * 		agent.moveUp(lake)
	 * 	case 1:
	 * 		agent.moveDown(lake)
	 * 	case 2:
	 * 		agent.moveRight(lake)
	 * 	case 3:
	 * 		agent.moveLeft(lake)
	 * } 
	 */
	}

	def Action getAgentAction(Agent agent, Direction direction) {
		switch direction {
			case RIGHT: return agent.actions.findFirst[it instanceof MoveRightAction]
			case LEFT: return agent.actions.findFirst[it instanceof MoveLeftAction]
			case DOWN: return agent.actions.findFirst[it instanceof MoveDownAction]
			case UP: return agent.actions.findFirst[it instanceof MoveUpAction]
		}
	}

	enum Direction {
		UP,
		DOWN,
		RIGHT,
		LEFT
	}

	def State getNeighborTile(Tile tile, Direction direction, Lake lake) {
		switch direction {
			case RIGHT: return lake.state.findFirst[(it as Tile).x == tile.x + 1 && (it as Tile).y == tile.y]
			case LEFT: return lake.state.findFirst[(it as Tile).x == tile.x - 1 && (it as Tile).y == tile.y]
			case DOWN: return lake.state.findFirst[(it as Tile).x == tile.x && (it as Tile).y == tile.y + 1]
			case UP: return lake.state.findFirst[(it as Tile).x == tile.x && (it as Tile).y == tile.y - 1]
		}
	}

	def moveRight(Agent agent, Lake lake) {
		val previousState = agent.currentState
		agent.currentState = null

		if ((previousState as Tile).x >= size - 1) {
			debug('''Can't move right.''')
			agent.currentState = previousState
			return
		}

		debug('''Agent is moving right from tile («(previousState as Tile).x», «(previousState as Tile).y»).''')
		agent.currentState = (previousState as Tile).getNeighborTile(Direction.RIGHT, lake)
	}

	def moveLeft(Agent agent, Lake lake) {
		val previousState = agent.currentState
		agent.currentState = null

		if ((previousState as Tile).x <= 0) {
			debug('''Can't move left.''')
			agent.currentState = previousState
			return
		}

		debug('''Agent is moving left from tile («(previousState as Tile).x», «(previousState as Tile).y»).''')
		agent.currentState = (previousState as Tile).getNeighborTile(Direction.LEFT, lake)
	}

	def moveDown(Agent agent, Lake lake) {
		val previousState = agent.currentState
		agent.currentState = null

		if ((previousState as Tile).y >= size - 1) {
			debug('''Can't move down.''')
			agent.currentState = previousState
			return
		}

		debug('''Agent is moving down from tile («(previousState as Tile).x», «(previousState as Tile).y»).''')
		agent.currentState = (previousState as Tile).getNeighborTile(Direction.DOWN, lake)
	}

	def moveUp(Agent agent, Lake lake) {
		val previousState = agent.currentState
		agent.currentState = null

		if ((previousState as Tile).y <= 0) {
			debug('''Can't move up.''')
			agent.currentState = previousState
			return
		}

		debug('''Agent is moving up from tile («(previousState as Tile).x», «(previousState as Tile).y»).''')
		agent.currentState = (previousState as Tile).getNeighborTile(Direction.UP, lake)
	}
}

package ca.mcmaster.ssm.rl4mt.examples.lake.tests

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
import ca.mcmaster.ssm.rl4mt.rl.Agent
import java.util.Random
import ca.mcmaster.ssm.rl4mt.lake.lake.Tile
import ca.mcmaster.ssm.rl4mt.rl.State
import ca.mcmaster.ssm.rl4mt.lake.lake.Lake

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
		truck.chooseRandomAction(lake)
	].build
	
	def chooseRandomAction(Agent agent, Lake lake) {
		val random = new Random()
		val randNum = random.nextInt(4)
		
		debug('''Random number is ''' + randNum)
		
		switch (randNum) {
            case 0:
                agent.moveUp(lake)
            case 1:
                agent.moveDown(lake)
            case 2:
                agent.moveRight(lake)
            case 3:
                agent.moveLeft(lake)
        }
	}
	
	enum Direction {
		LEFT,
		DOWN,
		RIGHT,
		UP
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
		if ((agent.currentState as Tile).x >= size - 1) {
			debug('''Can't move right.''')
			return
		}

		debug('''Agent is moving right from tile («(agent.currentState as Tile).x», «(agent.currentState as Tile).y»).''')
		agent.currentState = (agent.currentState as Tile).getNeighborTile(Direction.RIGHT, lake)
	}

	def moveLeft(Agent agent, Lake lake) {
		if ((agent.currentState as Tile).x <= 0) {
			debug('''Can't move left.''')
			return
		}

		debug('''Agent is moving left from tile («(agent.currentState as Tile).x», «(agent.currentState as Tile).y»).''')
		agent.currentState = (agent.currentState as Tile).getNeighborTile(Direction.LEFT, lake)
	}

	def moveDown(Agent agent, Lake lake) {
		if ((agent.currentState as Tile).y >= size - 1) {
			debug('''Can't move down.''')
			return
		}

		debug('''Agent is moving down from tile («(agent.currentState as Tile).x», «(agent.currentState as Tile).y»).''')
		agent.currentState = (agent.currentState as Tile).getNeighborTile(Direction.DOWN, lake)
	}

	def moveUp(Agent agent, Lake lake) {
		if ((agent.currentState as Tile).y <= 0) {
			debug('''Can't move up.''')
			return
		}

		debug('''Agent is moving up from tile («(agent.currentState as Tile).x», «(agent.currentState as Tile).y»).''')
		agent.currentState = (agent.currentState as Tile).getNeighborTile(Direction.UP, lake)
	}
}

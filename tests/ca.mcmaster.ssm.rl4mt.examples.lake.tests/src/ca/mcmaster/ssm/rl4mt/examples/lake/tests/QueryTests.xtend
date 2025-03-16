package ca.mcmaster.ssm.rl4mt.examples.lake.tests

import ca.mcmaster.ssm.rl4mt.examples.lake.Agent
import ca.mcmaster.ssm.rl4mt.examples.lake.Lake
import ca.mcmaster.ssm.rl4mt.examples.lake.LakeFactory
import ca.mcmaster.ssm.rl4mt.examples.lake.Tile
import java.util.Collections
import org.apache.log4j.Level
import org.apache.log4j.Logger
import org.eclipse.emf.common.util.URI
import org.eclipse.emf.ecore.EObject
import org.eclipse.emf.ecore.resource.Resource
import org.eclipse.emf.ecore.resource.impl.ResourceSetImpl
import org.eclipse.emf.ecore.xmi.impl.XMIResourceFactoryImpl
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test

class QueryTests {

	extension Logger logger = Logger.getLogger(QueryTests)

	val size = 2

	@BeforeEach
	def void setUp() {
		Logger.getRootLogger().setLevel(Level.DEBUG);
	}

	def Resource createResource(EObject eObject) {
		val registry = Resource.Factory.Registry.INSTANCE;
		val extensionToFactoryMap = registry.getExtensionToFactoryMap();
		extensionToFactoryMap.put("frozenLake", new XMIResourceFactoryImpl());
		val resourceSet = new ResourceSetImpl();
		val resource = resourceSet.createResource(URI.createFileURI("lake"));
		resource.getContents().add(eObject);
		resource.save(Collections.EMPTY_MAP);

		return resource
	}

	@Test
	def void smokeTest() {
		debug("Starting smoke test")

		val lake = LakeFactory.eINSTANCE.createLake

		val startTile = LakeFactory.eINSTANCE.createStartTile
		lake.tiles.add(startTile)
		startTile.x = 0
		startTile.y = 0

		val frozenTile = LakeFactory.eINSTANCE.createFrozenTile
		lake.tiles.add(frozenTile)
		frozenTile.x = 1
		frozenTile.y = 0

		val holeTile = LakeFactory.eINSTANCE.createHoleTile
		lake.tiles.add(holeTile)
		holeTile.x = 0
		holeTile.y = 1

		val goalTile = LakeFactory.eINSTANCE.createGoalTile
		lake.tiles.add(goalTile)
		goalTile.x = 1
		goalTile.y = 1

		val agent = LakeFactory.eINSTANCE.createAgent
		lake.agent = agent

		val resource = createResource(lake)
		val transformations = new LakeTransformations2(resource)

		agent.position = startTile
		debug('''Agent starts on tile («agent.position.x», «agent.position.y»)''')

		agent.moveRight(lake)
		debug('''Agent is on tile («agent.position.x», «agent.position.y»)''')

		agent.moveRight(lake)
		debug('''Agent is on tile («agent.position.x», «agent.position.y»)''')

		agent.moveLeft(lake)
		debug('''Agent is on tile («agent.position.x», «agent.position.y»)''')

		debug('''Moving agent to a hole and expecting a MT to activate''')
		//agent.position = holeTile
		agent.moveDown(lake)
		debug('''Agent is on tile («agent.position.x», «agent.position.y»)''')
		
		debug('''Moving agent to the goal, because it somehow survived the hole''')
		agent.moveRight(lake)
		debug('''Agent is on tile («agent.position.x», «agent.position.y»)''')
	}

	enum Direction {
		LEFT,
		DOWN,
		RIGHT,
		UP
	}

	def Tile getNeighborTile(Tile tile, Lake lake, Direction direction) {
		switch direction {
			case RIGHT: return lake.tiles.findFirst[it.x == tile.x + 1 && it.y == tile.y]
			case LEFT: return lake.tiles.findFirst[it.x == tile.x - 1 && it.y == tile.y]
			case DOWN: return lake.tiles.findFirst[it.x == tile.x && it.y == tile.y + 1]
			case UP: return lake.tiles.findFirst[it.x == tile.x && it.y == tile.y - 1]
		}
	}

	def moveRight(Agent agent, Lake lake) {
		if (agent.position.x >= size - 1) {
			debug('''Can't move right.''')
			return
		}

		debug('''Agent is moving right from tile («agent.position.x», «agent.position.y»).''')
		agent.position = agent.position.getNeighborTile(lake, Direction.RIGHT)
	}

	def moveLeft(Agent agent, Lake lake) {
		if (agent.position.x <= 0) {
			debug('''Can't move left.''')
			return
		}

		debug('''Agent is moving left from tile («agent.position.x», «agent.position.y»).''')
		agent.position = agent.position.getNeighborTile(lake, Direction.LEFT)
	}

	def moveDown(Agent agent, Lake lake) {
		if (agent.position.y >= size - 1) {
			debug('''Can't move down.''')
			return
		}

		debug('''Agent is moving down from tile («agent.position.x», «agent.position.y»).''')
		agent.position = agent.position.getNeighborTile(lake, Direction.DOWN)
	}

	def moveUp(Agent agent, Lake lake) {
		if (agent.position.y <= 0) {
			debug('''Can't move up.''')
			return
		}

		debug('''Agent is moving up from tile («agent.position.x», «agent.position.y»).''')
		agent.position = agent.position.getNeighborTile(lake, Direction.UP)
	}

}

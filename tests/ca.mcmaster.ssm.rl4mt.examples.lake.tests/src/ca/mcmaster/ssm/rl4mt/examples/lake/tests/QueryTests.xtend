package ca.mcmaster.ssm.rl4mt.examples.lake.tests

import ca.mcmaster.ssm.rl4mt.utils.MapTools
import ca.mcmaster.ssm.rl4mt.lake.lake.Lake
import ca.mcmaster.ssm.rl4mt.lake.lake.LakeFactory
import ca.mcmaster.ssm.rl4mt.lake.lake.Tile
import ca.mcmaster.ssm.rl4mt.rl.Agent
import ca.mcmaster.ssm.rl4mt.rl.State
import java.util.Collections
import org.apache.log4j.Level
import org.apache.log4j.Logger
import org.eclipse.emf.common.util.URI
import org.eclipse.emf.ecore.EObject
import org.eclipse.emf.ecore.resource.Resource
import org.eclipse.emf.ecore.resource.impl.ResourceSetImpl
import org.eclipse.emf.ecore.xmi.impl.XMIResourceFactoryImpl
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test

class QueryTests {

	extension Logger logger = Logger.getLogger(QueryTests)

	Resource resource
	Lake lake

	//val size = 12
	
	
	val mapTools = new MapTools()
	val size = 12 //Math.sqrt(lake.state.size).intValue()

	@BeforeEach
	def void setUp() {
		Logger.getRootLogger().setLevel(Level.DEBUG);
		
		lake = mapTools.generateMap()
		//lake = LakeFactory.eINSTANCE.createLake
		createResource(lake)
		new LakeTransformations2(resource)
	}

	@AfterEach
	def void tearDown() {
		lake = null
		resource = null
	}

	def void createResource(EObject eObject) {
		val registry = Resource.Factory.Registry.INSTANCE;
		val extensionToFactoryMap = registry.getExtensionToFactoryMap();
		extensionToFactoryMap.put("frozenLake", new XMIResourceFactoryImpl());
		val resourceSet = new ResourceSetImpl();
		resource = resourceSet.createResource(URI.createFileURI("lake"));
		resource.getContents().add(eObject);
		resource.save(Collections.EMPTY_MAP);
	}
	
	@Test 
	def void randomActions() {
		debug("Starting random actions test")

		
		val agent = LakeFactory.eINSTANCE.createTruck
		lake.agent = agent
		
		agent.currentState = lake.state.head
		debug('''Agent starts on tile («(agent.currentState as Tile).x», «(agent.currentState as Tile).y»)''')
		
		agent.moveRight
		debug('''Agent is on tile («(agent.currentState as Tile).x», «(agent.currentState as Tile).y»)''')
		agent.moveRight
		agent.moveRight
		agent.moveRight
		debug('''Agent is on tile («(agent.currentState as Tile).x», «(agent.currentState as Tile).y»)''')
		
		
		
	}

	//@Test
	def void smokeTest() {
		debug("Starting smoke test")

		val startTile = LakeFactory.eINSTANCE.createStartTile
		lake.state.add(startTile)
		startTile.x = 0
		startTile.y = 0

		val frozenTile = LakeFactory.eINSTANCE.createFrozenTile
		lake.state.add(frozenTile)
		frozenTile.x = 1
		frozenTile.y = 0

		val holeTile = LakeFactory.eINSTANCE.createHoleTile
		lake.state.add(holeTile)
		holeTile.x = 0
		holeTile.y = 1

		val goalTile = LakeFactory.eINSTANCE.createGoalTile
		lake.state.add(goalTile)
		goalTile.x = 1
		goalTile.y = 1

		val agent = LakeFactory.eINSTANCE.createTruck
		lake.agent = agent

		agent.currentState = startTile
		debug('''Agent starts on tile («(agent.currentState as Tile).x», «(agent.currentState as Tile).y»)''')

		agent.moveRight
		debug('''Agent is on tile («(agent.currentState as Tile).x», «(agent.currentState as Tile).y»)''')

		agent.moveRight
		debug('''Agent is on tile («(agent.currentState as Tile).x», «(agent.currentState as Tile).y»)''')

		agent.moveLeft
		debug('''Agent is on tile («(agent.currentState as Tile).x», «(agent.currentState as Tile).y»)''')

		debug('''Moving agent to a hole and expecting a MT to activate''')
		agent.moveDown
		debug('''Agent is on tile («(agent.currentState as Tile).x», «(agent.currentState as Tile).y»)''')

		debug('''Moving agent to the goal, because it somehow survived the hole''')
		agent.moveRight
		debug('''Agent is on tile («(agent.currentState as Tile).x», «(agent.currentState as Tile).y»)''')
	}

	enum Direction {
		LEFT,
		DOWN,
		RIGHT,
		UP
	}

	def State getNeighborTile(Tile tile, Direction direction) {
		switch direction {
			case RIGHT: return lake.state.findFirst[(it as Tile).x == tile.x + 1 && (it as Tile).y == tile.y]
			case LEFT: return lake.state.findFirst[(it as Tile).x == tile.x - 1 && (it as Tile).y == tile.y]
			case DOWN: return lake.state.findFirst[(it as Tile).x == tile.x && (it as Tile).y == tile.y + 1]
			case UP: return lake.state.findFirst[(it as Tile).x == tile.x && (it as Tile).y == tile.y - 1]
		}
	}

	def moveRight(Agent agent) {
		if ((agent.currentState as Tile).x >= size - 1) {
			debug('''Can't move right.''')
			return
		}

		debug('''Agent is moving right from tile («(agent.currentState as Tile).x», «(agent.currentState as Tile).y»).''')
		agent.currentState = (agent.currentState as Tile).getNeighborTile(Direction.RIGHT)
	}

	def moveLeft(Agent agent) {
		if ((agent.currentState as Tile).x <= 0) {
			debug('''Can't move left.''')
			return
		}

		debug('''Agent is moving left from tile («(agent.currentState as Tile).x», «(agent.currentState as Tile).y»).''')
		agent.currentState = (agent.currentState as Tile).getNeighborTile(Direction.LEFT)
	}

	def moveDown(Agent agent) {
		if ((agent.currentState as Tile).y >= size - 1) {
			debug('''Can't move down.''')
			return
		}

		debug('''Agent is moving down from tile («(agent.currentState as Tile).x», «(agent.currentState as Tile).y»).''')
		agent.currentState = (agent.currentState as Tile).getNeighborTile(Direction.DOWN)
	}

	def moveUp(Agent agent) {
		if ((agent.currentState as Tile).y <= 0) {
			debug('''Can't move up.''')
			return
		}

		debug('''Agent is moving up from tile («(agent.currentState as Tile).x», «(agent.currentState as Tile).y»).''')
		agent.currentState = (agent.currentState as Tile).getNeighborTile(Direction.UP)
	}

}

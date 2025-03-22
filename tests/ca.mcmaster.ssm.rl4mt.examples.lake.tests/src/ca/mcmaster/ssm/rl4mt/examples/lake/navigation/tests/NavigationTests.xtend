package ca.mcmaster.ssm.rl4mt.examples.lake.navigation.tests

import ca.mcmaster.ssm.rl4mt.examples.lake.actions.ActionFactory
import ca.mcmaster.ssm.rl4mt.examples.lake.actions.MoveDownAction
import ca.mcmaster.ssm.rl4mt.examples.lake.actions.MoveRightAction
import ca.mcmaster.ssm.rl4mt.examples.lake.tests.MapTools
import ca.mcmaster.ssm.rl4mt.lake.lake.Lake
import ca.mcmaster.ssm.rl4mt.lake.lake.LakeFactory
import ca.mcmaster.ssm.rl4mt.lake.lake.Tile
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

import static org.junit.Assert.assertEquals
import static org.junit.Assert.assertTrue
import static org.junit.Assert.assertNotNull

class NavigationTests {
	extension MapTools mapTools = new MapTools()

	Resource resource
	Lake lake

	@BeforeEach
	def void setUp() {
		Logger.getRootLogger().setLevel(Level.DEBUG)

		lake = generateMap
		createResource(lake)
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
	def void navigateTest() {
		val agent = LakeFactory.eINSTANCE.createTruck
		lake.agent = agent

		new ActionFactory().allActions(agent)
		agent.currentState = lake.states.head

		val rightTile = lake.states.findFirst [
			(it as Tile).x == (agent.currentState as Tile).x + 1 && (it as Tile).y == (agent.currentState as Tile).y
		]
		agent.actions.filter[it instanceof MoveRightAction].head.execute(agent)

		assertEquals(rightTile, agent.currentState)
	}

	@Test
	def void neightborsTestInMiddleCell() {
		val agent = LakeFactory.eINSTANCE.createTruck
		lake.agent = agent

		val tile11 = lake.states.findFirst[(it as Tile).x == 1 && (it as Tile).y == 1]
		val tile11Neighbors = lake.getNeighboringStates(tile11)

		assertEquals(4, tile11Neighbors.size)
		
		assertNotNull(tile11Neighbors.findFirst[(it as Tile).x == 1 && (it as Tile).y == 0])
		assertNotNull(tile11Neighbors.findFirst[(it as Tile).x == 1 && (it as Tile).y == 2])
		assertNotNull(tile11Neighbors.findFirst[(it as Tile).x == 0 && (it as Tile).y == 1])
		assertNotNull(tile11Neighbors.findFirst[(it as Tile).x == 2 && (it as Tile).y == 1])
	}
	
	@Test
	def void neightborsTestInHorizontalEdgeCell() {
		val agent = LakeFactory.eINSTANCE.createTruck
		lake.agent = agent

		val tile11 = lake.states.findFirst[(it as Tile).x == 1 && (it as Tile).y == 0]
		val tile11Neighbors = lake.getNeighboringStates(tile11)

		assertEquals(3, tile11Neighbors.size)
		
		assertNotNull(tile11Neighbors.findFirst[(it as Tile).x == 0 && (it as Tile).y == 0])
		assertNotNull(tile11Neighbors.findFirst[(it as Tile).x == 2 && (it as Tile).y == 0])
		assertNotNull(tile11Neighbors.findFirst[(it as Tile).x == 1 && (it as Tile).y == 1])
	}
	
	@Test
	def void neightborsTestInVerticalEdgeCell() {
		val agent = LakeFactory.eINSTANCE.createTruck
		lake.agent = agent

		val tile11 = lake.states.findFirst[(it as Tile).x == 0 && (it as Tile).y == 1]
		val tile11Neighbors = lake.getNeighboringStates(tile11)

		assertEquals(3, tile11Neighbors.size)
		
		assertNotNull(tile11Neighbors.findFirst[(it as Tile).x == 0 && (it as Tile).y == 0])
		assertNotNull(tile11Neighbors.findFirst[(it as Tile).x == 0 && (it as Tile).y == 2])
		assertNotNull(tile11Neighbors.findFirst[(it as Tile).x == 1 && (it as Tile).y == 1])
	}
	
	@Test
	def void neightborsTestInCornerCell() {
		val agent = LakeFactory.eINSTANCE.createTruck
		lake.agent = agent

		val tile11 = lake.states.findFirst[(it as Tile).x == 0 && (it as Tile).y == 0]
		val tile11Neighbors = lake.getNeighboringStates(tile11)

		assertEquals(2, tile11Neighbors.size)
		
		assertNotNull(tile11Neighbors.findFirst[(it as Tile).x == 0 && (it as Tile).y == 1])
		assertNotNull(tile11Neighbors.findFirst[(it as Tile).x == 1 && (it as Tile).y == 0])
	}

	@Test
	def void moveTest() {
		val agent = LakeFactory.eINSTANCE.createTruck
		lake.agent = agent

		agent.currentState = lake.states.head

		val downTile = lake.states.findFirst [
			(it as Tile).x == (agent.currentState as Tile).x && (it as Tile).y == (agent.currentState as Tile).y + 1
		]

		val action = new MoveDownAction
		action.execute(agent)

		assertEquals(downTile, agent.currentState)
	}

}

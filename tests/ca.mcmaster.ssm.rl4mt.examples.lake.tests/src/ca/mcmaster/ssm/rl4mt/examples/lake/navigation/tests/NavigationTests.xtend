package ca.mcmaster.ssm.rl4mt.examples.lake.navigation.tests

import ca.mcmaster.ssm.rl4mt.examples.lake.actions.ActionFactory
import ca.mcmaster.ssm.rl4mt.examples.lake.actions.MoveDownAction
import ca.mcmaster.ssm.rl4mt.examples.lake.actions.MoveRightAction
import ca.mcmaster.ssm.rl4mt.examples.lake.tests.MapTools
import ca.mcmaster.ssm.rl4mt.lake.lake.Direction
import ca.mcmaster.ssm.rl4mt.lake.lake.Lake
import ca.mcmaster.ssm.rl4mt.lake.lake.LakeFactory
import ca.mcmaster.ssm.rl4mt.lake.lake.Move
import ca.mcmaster.ssm.rl4mt.lake.lake.Tile
import ca.mcmaster.ssm.rl4mt.rl.exploration.PolicyBasedExploration
import ca.mcmaster.ssm.rl4mt.rl.rlFactory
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
import static org.junit.Assert.assertNotNull

class NavigationTests {
	extension MapTools mapTools = new MapTools()

	val MAX_EPISODES = 10000
	val MAX_STEPS = 200
	val explorationStrategy = new PolicyBasedExploration(MAX_EPISODES, MAX_STEPS)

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
	def void testPolicyEntriesForMiddleCell() {
		val agent = LakeFactory.eINSTANCE.createTruck
		lake.agent = agent

		val actions = new ActionFactory().allActions(agent)

		val policy = rlFactory.eINSTANCE.createPolicy
		agent.policy = policy

		explorationStrategy.initializePolicy(policy, actions, lake.states)

		val tile11 = lake.states.findFirst[(it as Tile).x == 1 && (it as Tile).y == 1]
		val policyEntriesOfInterest = lake.getNeighboringStatesPolicyEntries(tile11)

		assertEquals(4, policyEntriesOfInterest.size)

		assertNotNull(policyEntriesOfInterest.findFirst [
			((it.state as Tile).x == 1 && (it.state as Tile).y == 0) &&
				(it.action as Move).direction.equals(Direction.DOWN)
		])
		assertNotNull(
			policyEntriesOfInterest.findFirst [
				((it.state as Tile).x == 1 && (it.state as Tile).y == 2) &&
					(it.action as Move).direction.equals(Direction.UP)
			]
		)
		assertNotNull(
			policyEntriesOfInterest.findFirst [
				((it.state as Tile).x == 0 && (it.state as Tile).y == 1) &&
					(it.action as Move).direction.equals(Direction.RIGHT)
			]
		)
		assertNotNull(
			policyEntriesOfInterest.findFirst [
				((it.state as Tile).x == 2 && (it.state as Tile).y == 1) &&
					(it.action as Move).direction.equals(Direction.LEFT)
			]
		)
	}

	@Test
	def void testPolicyEntriesForHorizontalEdgeCell() {
		val agent = LakeFactory.eINSTANCE.createTruck
		lake.agent = agent

		val actions = new ActionFactory().allActions(agent)

		val policy = rlFactory.eINSTANCE.createPolicy
		agent.policy = policy

		explorationStrategy.initializePolicy(policy, actions, lake.states)

		val tile11 = lake.states.findFirst[(it as Tile).x == 1 && (it as Tile).y == 0]
		val policyEntriesOfInterest = lake.getNeighboringStatesPolicyEntries(tile11)

		assertEquals(3, policyEntriesOfInterest.size)

		assertNotNull(
			policyEntriesOfInterest.findFirst [
				((it.state as Tile).x == 1 && (it.state as Tile).y == 1) &&
					(it.action as Move).direction.equals(Direction.UP)
			]
		)
		assertNotNull(
			policyEntriesOfInterest.findFirst [
				((it.state as Tile).x == 0 && (it.state as Tile).y == 0) &&
					(it.action as Move).direction.equals(Direction.RIGHT)
			]
		)
		assertNotNull(
			policyEntriesOfInterest.findFirst [
				((it.state as Tile).x == 2 && (it.state as Tile).y == 0) &&
					(it.action as Move).direction.equals(Direction.LEFT)
			]
		)
	}

	@Test
	def void testPolicyEntriesForVerticalEdgeCell() {
		val agent = LakeFactory.eINSTANCE.createTruck
		lake.agent = agent

		val actions = new ActionFactory().allActions(agent)

		val policy = rlFactory.eINSTANCE.createPolicy
		agent.policy = policy

		explorationStrategy.initializePolicy(policy, actions, lake.states)

		val tile11 = lake.states.findFirst[(it as Tile).x == 0 && (it as Tile).y == 1]
		val policyEntriesOfInterest = lake.getNeighboringStatesPolicyEntries(tile11)

		assertEquals(3, policyEntriesOfInterest.size)

		assertNotNull(policyEntriesOfInterest.findFirst [
			((it.state as Tile).x == 0 && (it.state as Tile).y == 0) &&
				(it.action as Move).direction.equals(Direction.DOWN)
		])
		assertNotNull(
			policyEntriesOfInterest.findFirst [
				((it.state as Tile).x == 0 && (it.state as Tile).y == 2) &&
					(it.action as Move).direction.equals(Direction.UP)
			]
		)
		assertNotNull(
			policyEntriesOfInterest.findFirst [
				((it.state as Tile).x == 1 && (it.state as Tile).y == 1) &&
					(it.action as Move).direction.equals(Direction.LEFT)
			]
		)
	}

	@Test
	def void testPolicyEntriesForCornerCell() {
		val agent = LakeFactory.eINSTANCE.createTruck
		lake.agent = agent

		val actions = new ActionFactory().allActions(agent)

		val policy = rlFactory.eINSTANCE.createPolicy
		agent.policy = policy

		explorationStrategy.initializePolicy(policy, actions, lake.states)

		val tile11 = lake.states.findFirst[(it as Tile).x == 0 && (it as Tile).y == 0]
		val policyEntriesOfInterest = lake.getNeighboringStatesPolicyEntries(tile11)

		assertEquals(2, policyEntriesOfInterest.size)

		assertNotNull(
			policyEntriesOfInterest.findFirst [
				((it.state as Tile).x == 0 && (it.state as Tile).y == 1) &&
					(it.action as Move).direction.equals(Direction.UP)
			]
		)
		assertNotNull(
			policyEntriesOfInterest.findFirst [
				((it.state as Tile).x == 1 && (it.state as Tile).y == 0) &&
					(it.action as Move).direction.equals(Direction.LEFT)
			]
		)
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

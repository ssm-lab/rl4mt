package ca.mcmaster.ssm.rl4mt.examples.lake.tests

import ca.mcmaster.ssm.rl4mt.examples.lake.actions.ActionFactory
import ca.mcmaster.ssm.rl4mt.examples.lake.agent.TruckAgent
import ca.mcmaster.ssm.rl4mt.lake.lake.Lake
import ca.mcmaster.ssm.rl4mt.lake.lake.LakeFactory
import ca.mcmaster.ssm.rl4mt.rl.PolicyTools
import ca.mcmaster.ssm.rl4mt.rl.exploration.PolicyBasedExploration
import ca.mcmaster.ssm.rl4mt.rl.rlFactory
import ca.mcmaster.ssm.rl4mt.rl.transformations.RuntimeTransformations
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

class LakeTest {

	extension Logger logger = Logger.getLogger(LakeTest)
	
	val MAX_EPISODES = 1000
	
	Resource resource
	Lake lake

	val mapTools = new MapTools()

	@BeforeEach
	def void setUp() {
		Logger.getRootLogger().setLevel(Level.DEBUG) 

		lake = mapTools.generateMap()
		createResource(lake)
		new RuntimeTransformations(resource, new PolicyBasedExploration(this.MAX_EPISODES)) 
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

	def void randomActions() {
		debug("Starting random actions test")

		val agent = LakeFactory.eINSTANCE.createTruck
		lake.agent = agent

		debug('''Agent starts on tile (0, 0).''')
		agent.currentState = lake.states.head
	}

	@Test
	def void mapToolsProducesCorrectDimensions() {
		val agent = LakeFactory.eINSTANCE.createTruck
		lake.agent = agent

		val actions = new ActionFactory().allActions(agent)

		val policy = rlFactory.eINSTANCE.createPolicy
		agent.policy = policy

		val policyTools = new PolicyTools(policy)
		policyTools.initializePolicy(actions, lake.states)
		
		val stateTrajectoryData = rlFactory.eINSTANCE.createStateTrajectoryData
		agent.currentStateTrajectory = stateTrajectoryData

		// The lake size is still hard-wired, so this is more of a sanity check than a true unit test.
		// Won't catch errors, but will detect smoke.
		assertEquals(actions.length * lake.states.size, policy.entries.size)
	}

	@Test
	def void policyBasedWalk() {
		debug("Starting policy-based walk")

		val agent = new TruckAgent
		lake.agent = agent

		val policy = rlFactory.eINSTANCE.createPolicy
		agent.policy = policy

		val actions = new ActionFactory().allActions(agent)

		val policyTools = new PolicyTools(policy)
		policyTools.initializePolicy(actions, lake.states)
		
		val stateTrajectoryData = rlFactory.eINSTANCE.createStateTrajectoryData
		agent.currentStateTrajectory = stateTrajectoryData
		
		
		debug('''Agent starts on tile (0, 0).''')
		agent.currentState = lake.states.head
	}
}

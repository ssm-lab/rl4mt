package ca.mcmaster.ssm.rl4mt.examples.lake.tests

import ca.mcmaster.ssm.rl4mt.examples.lake.actions.ActionFactory
import ca.mcmaster.ssm.rl4mt.lake.lake.Lake
import ca.mcmaster.ssm.rl4mt.lake.lake.LakeFactory
import ca.mcmaster.ssm.rl4mt.rl.State
import ca.mcmaster.ssm.rl4mt.rl.advice.Advice
import ca.mcmaster.ssm.rl4mt.rl.advice.Opinion
import ca.mcmaster.ssm.rl4mt.rl.advice.OpinionTools
import ca.mcmaster.ssm.rl4mt.rl.exploration.PolicyBasedExploration
import ca.mcmaster.ssm.rl4mt.rl.rlFactory
import ca.mcmaster.ssm.rl4mt.rl.transformations.RuntimeTransformations
import java.util.Collections
import java.util.List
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
import ca.mcmaster.ssm.rl4mt.lake.lake.Tile

class LakeTest {

	extension Logger logger = Logger.getLogger(LakeTest)
	extension MapTools mapTools = new MapTools()

	val MAX_EPISODES = 10000
	val MAX_STEPS = 800
	val explorationStrategy = new PolicyBasedExploration(MAX_EPISODES, MAX_STEPS)
	val opinionTools = new OpinionTools()

	Resource resource
	Lake lake

	@BeforeEach
	def void setUp() {
		Logger.getRootLogger().setLevel(Level.DEBUG)

		lake = generateMap
		createResource(lake)
		new RuntimeTransformations(resource, explorationStrategy)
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

	def void mapToolsProducesCorrectDimensions() {
		val agent = LakeFactory.eINSTANCE.createTruck
		lake.agent = agent

		val actions = new ActionFactory().allActions(agent)

		val policy = rlFactory.eINSTANCE.createPolicy
		agent.policy = policy

		explorationStrategy.initializePolicy(policy, actions, lake.states)

		val stateTrajectoryData = rlFactory.eINSTANCE.createStateTrajectoryData
		agent.currentStateTrajectory = stateTrajectoryData

		// The lake size is still hard-wired, so this is more of a sanity check than a true unit test.
		// Won't catch errors, but will detect smoke.
		assertEquals(actions.length * lake.states.size, policy.entries.size)
	}

	def void policyBasedWalk() {
		debug("Starting policy-based walk")

		val agent = LakeFactory.eINSTANCE.createTruck
		lake.agent = agent

		val policy = rlFactory.eINSTANCE.createPolicy
		agent.policy = policy

		val actions = new ActionFactory().allActions(agent)

		explorationStrategy.initializePolicy(policy, actions, lake.states)

		val stateTrajectoryData = rlFactory.eINSTANCE.createStateTrajectoryData
		agent.currentStateTrajectory = stateTrajectoryData

		debug('''Agent starts on tile (0, 0).''')
		agent.currentState = lake.states.head
	}

	@Test
	def void advisedPolicyBasedWalk() {
		debug("Starting advised policy-based walk")

		val agent = LakeFactory.eINSTANCE.createTruck
		lake.agent = agent

		val policy = rlFactory.eINSTANCE.createPolicy
		agent.policy = policy

		val actions = new ActionFactory().allActions(agent)

		explorationStrategy.initializePolicy(policy, actions, lake.states)

		val stateTrajectoryData = rlFactory.eINSTANCE.createStateTrajectoryData
		agent.currentStateTrajectory = stateTrajectoryData

		// OPINION STUFF
		val terminatingStates = lake.states.filter[state|state.isTerminating]

		val baseAdvice = terminatingStates.map[state|new Advice(state, -2)].toList

		val goalState = lake.states.last
		val goalAdvice = new Advice(goalState, 2)

		val adviceList = (baseAdvice + #[goalAdvice]).toList

		val double uncertainty = 0.2

		// compile adviceList into a list of opinions
		val opinionList = opinionTools.compileAllAdviceToOpinions(adviceList, uncertainty, lake)
		debug('''POLICY BEFORE SHAPING 
		 «explorationStrategy.printPolicyProbabilities(lake)»''')
		opinionTools.shapePolicy(lake, opinionList)
		debug('''POLICY AFTER SHAPING 
		  «explorationStrategy.printPolicyProbabilities(lake)»''')

		// AGENT STARTS EXPLORATION
		debug('''Agent starts on tile (0, 0).''')
		agent.currentState = lake.states.head

	}
}

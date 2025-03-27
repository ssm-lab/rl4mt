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
import ca.mcmaster.ssm.rl4mt.lake.lake.HoleTile

class LakeTest {

	extension Logger logger = Logger.getLogger(LakeTest)
	extension MapTools mapTools = new MapTools()

	val MAX_EPISODES = 5000
	val MAX_STEPS = 200
	val explorationStrategy = new PolicyBasedExploration(MAX_EPISODES, MAX_STEPS)
	extension OpinionTools opinionTools = new OpinionTools()

	Resource resource
	Lake lake

	@BeforeEach
	def void setUp() {
		Logger.getRootLogger().setLevel(Level.INFO)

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
	
	//@Test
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
	def void advisedPolicyBasedWalkHolesAndGoal() {
		info("Starting advised policy-based walk advising about holes and goal")
		val List<Double> uncertaintyList = #[0.01, 0.2, 0.4, 0.6, 0.8]

		for (uncertainty : uncertaintyList) {
			info('''========================================================''')
			info('''RUNNING EXPERIMENT AT U= «uncertainty» FOR «MAX_EPISODES» EPISODES''')
			// 1 SET UP RL AGENT
			val agent = LakeFactory.eINSTANCE.createTruck
			lake.agent = agent

			val policy = rlFactory.eINSTANCE.createPolicy
			agent.policy = policy

			val actions = new ActionFactory().allActions(agent)

			explorationStrategy.initializePolicy(policy, actions, lake.states)

			val stateTrajectoryData = rlFactory.eINSTANCE.createStateTrajectoryData
			agent.currentStateTrajectory = stateTrajectoryData

			// 2 SET UP COMPILE ADVICE 2 OPINIONS
			// create advice
			val holeStates = lake.states.filter[state|state instanceof HoleTile]
			val holeAdvice = holeStates.map[state|new Advice(state, -2)].toList

			val goalState = lake.states.last
			val goalAdvice = new Advice(goalState, 2)
			val adviceListHolesAndGoal = (holeAdvice + #[goalAdvice]).toList

			// compile advice into opinions
			val opinionListHolesAndGoal = adviceListHolesAndGoal.compileAllAdviceToOpinions(uncertainty, lake)

			// 3 SHAPE POLICY
			debug('''POLICY BEFORE SHAPING «explorationStrategy.printPolicyProbabilities(lake)»''')
			lake.shapePolicy(opinionListHolesAndGoal)

			debug('''POLICY AFTER SHAPING «explorationStrategy.printPolicyProbabilities(lake)»''')
			// 4 AGENT STARTS EXPLORATION
			//debug('''Agent starts on tile (0, 0).''')
			agent.currentState = lake.states.head
		}
		info('''DONE RUNNING EXPERIMENTS''')

	}
	
	def void advisedPolicyBasedWalkHuman5Percent() {
		info("Starting advised policy-based walk advising about 5% of tiles")
		val List<Double> uncertaintyList = #[0.01, 0.2, 0.4, 0.6, 0.8]

		for (uncertainty : uncertaintyList) {
			info('''========================================================''')
			info('''RUNNING EXPERIMENT AT U= «uncertainty» FOR «MAX_EPISODES» EPISODES''')
			// 1 SET UP RL AGENT
			val agent = LakeFactory.eINSTANCE.createTruck
			lake.agent = agent

			val policy = rlFactory.eINSTANCE.createPolicy
			agent.policy = policy

			val actions = new ActionFactory().allActions(agent)

			explorationStrategy.initializePolicy(policy, actions, lake.states)

			val stateTrajectoryData = rlFactory.eINSTANCE.createStateTrajectoryData
			agent.currentStateTrajectory = stateTrajectoryData

			// 2 SET UP COMPILE ADVICE 2 OPINIONS
			// create advice
			val advice1 = new Advice(lake.states.findFirst[state | (state as Tile).x == 4 && (state as Tile).y == 1], -2)
			val advice2 = new Advice(lake.states.findFirst[state | (state as Tile).x == 7 && (state as Tile).y == 3], -2)
			val advice3 = new Advice(lake.states.findFirst[state | (state as Tile).x == 4 && (state as Tile).y == 4], -2)
			val advice4 = new Advice(lake.states.findFirst[state | (state as Tile).x == 5 && (state as Tile).y == 5], -2)
			val advice5 = new Advice(lake.states.findFirst[state | (state as Tile).x == 7 && (state as Tile).y == 6], -2)
			val advice6 = new Advice(lake.states.findFirst[state | (state as Tile).x == 11 && (state as Tile).y == 10], -2)
			val advice7 = new Advice(lake.states.findFirst[state | (state as Tile).x == 11 && (state as Tile).y == 11], 2)
			
			val adviceListHuman5 = (#[advice1] + #[advice2] + #[advice3] + #[advice4] + #[advice5] + #[advice6] + #[advice7]).toList
			
			// compile advice into opinions
			val opinionListHuman5 = adviceListHuman5.compileAllAdviceToOpinions(uncertainty, lake)

			// 3 SHAPE POLICY
			// debug('''POLICY BEFORE SHAPING «explorationStrategy.printPolicyProbabilities(lake)»''')
			lake.shapePolicy(opinionListHuman5)

			debug('''POLICY AFTER SHAPING «explorationStrategy.printPolicyProbabilities(lake)»''')
			// 4 AGENT STARTS EXPLORATION
			debug('''Agent starts on tile (0, 0).''')
			agent.currentState = lake.states.head
		}
		info('''DONE RUNNING EXPERIMENTS''')

	}
}

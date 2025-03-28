package ca.mcmaster.ssm.rl4mt.examples.lake.tests

import ca.mcmaster.ssm.rl4mt.examples.lake.actions.ActionFactory
import ca.mcmaster.ssm.rl4mt.lake.lake.HoleTile
import ca.mcmaster.ssm.rl4mt.lake.lake.Lake
import ca.mcmaster.ssm.rl4mt.lake.lake.LakeFactory
import ca.mcmaster.ssm.rl4mt.lake.lake.Tile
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
import ca.mcmaster.ssm.rl4mt.examples.lake.navigation.StateNavigation
import ca.mcmaster.ssm.rl4mt.lake.lake.FrozenTile
import ca.mcmaster.ssm.rl4mt.rl.exploration.RandomExploration

class LakeTest {

	extension Logger logger = Logger.getLogger(LakeTest)
	extension MapTools mapTools = new MapTools()

	val NUMBER_OF_EXPERIMENTS = 30
	val MAX_EPISODES = 10000
	val MAX_STEPS = 100
	val explorationStrategy = new PolicyBasedExploration(MAX_EPISODES, MAX_STEPS)
	val randomExplorationStrategy = new RandomExploration(MAX_EPISODES, MAX_STEPS)
	extension OpinionTools opinionTools = new OpinionTools()

	Resource resource
	Lake lake
	extension StateNavigation stateNavigation = new StateNavigation(lake)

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

	// RANDOM AGENT//TODO Istvan: get agent performance, or set as PolicyExploration that doesn't update policy (that's what we did in tech report)
	def void runRandomAgent() {
		info("Starting random agent...")

		val agent = LakeFactory.eINSTANCE.createTruck
		lake.agent = agent
		
		val policy = rlFactory.eINSTANCE.createPolicy
		agent.policy = policy
		
		val actions = new ActionFactory().allActions(agent)
		
		explorationStrategy.initializePolicy(policy, actions, lake.states)
		
		randomExplorationStrategy.chooseAction(agent)
		
		val stateTrajectoryData = rlFactory.eINSTANCE.createStateTrajectoryData
		agent.currentStateTrajectory = stateTrajectoryData

		debug('''Agent starts on tile (0, 0).''')
		agent.currentState = lake.states.head
		
		
	}

	// UNADVISED AGENT
	def void runUnadvisedAgent() {
		info("Starting unadvised agent...")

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

	// SINGLE ADVISOR
	def List<Opinion> getAllOpinions(Double uncertainty) { 
		info("Compiling oracle advice about all tiles...")
		// create advice
		val holesAndGoalOpinions = getHolesAndGoalsOpinions(uncertainty)

		val frozenStates = lake.states.filter[state|state instanceof FrozenTile]
		val frozenAdviceList = frozenStates.map [ state |
			val neighbors = lake.states.filter[(it as Tile).neighborTileOf(state as Tile)]
			val holeNeighbors = neighbors.filter[it instanceof HoleTile].size
			val adviceValue = switch holeNeighbors {
				case 0: 1
				case 1: 0
				default: -1
			}
			new Advice(state, adviceValue)
		].toList

		val frozenOpinions = frozenAdviceList.compileAllAdviceToOpinions(uncertainty, lake)

		// compile advice into opinions
		return (frozenOpinions + holesAndGoalOpinions).toList

	}

	def List<Opinion> getHolesAndGoalsOpinions(Double uncertainty) {
		info("Compiling oracle advice about holes & goal...")
		// create advice
		val holeStates = lake.states.filter[state|state instanceof HoleTile]
		val holeAdvice = holeStates.map[state|new Advice(state, -2)].toList

		val goalState = lake.states.last
		val goalAdvice = new Advice(goalState, 2)
		val adviceListHolesAndGoal = (holeAdvice + #[goalAdvice]).toList

		// compile advice into opinions
		val opinionListHolesAndGoal = adviceListHolesAndGoal.compileAllAdviceToOpinions(uncertainty, lake)

		return opinionListHolesAndGoal

	}

	def List<Opinion> getHuman10Opinions(Double uncertainty) {
		info("Compiling human 10 advice...")
		// create advice
		val advice1 = new Advice(lake.states.findFirst[state|(state as Tile).x == 1 && (state as Tile).y == 1], 1)
		val advice2 = new Advice(lake.states.findFirst[state|(state as Tile).x == 4 && (state as Tile).y == 1], -2)
		val advice3 = new Advice(lake.states.findFirst[state|(state as Tile).x == 2 && (state as Tile).y == 2], 1)
		val advice4 = new Advice(lake.states.findFirst[state|(state as Tile).x == 4 && (state as Tile).y == 3], 1)
		val advice5 = new Advice(lake.states.findFirst[state|(state as Tile).x == 5 && (state as Tile).y == 3], 2)
		val advice6 = new Advice(lake.states.findFirst[state|(state as Tile).x == 7 && (state as Tile).y == 3], -2)
		val advice7 = new Advice(lake.states.findFirst[state|(state as Tile).x == 4 && (state as Tile).y == 4], -2)
		val advice8 = new Advice(lake.states.findFirst[state|(state as Tile).x == 6 && (state as Tile).y == 2], 2)
		val advice9 = new Advice(lake.states.findFirst[state|(state as Tile).x == 9 && (state as Tile).y == 4], -2)
		val advice10 = new Advice(lake.states.findFirst[state|(state as Tile).x == 5 && (state as Tile).y == 5], -2)
		val advice11 = new Advice(lake.states.findFirst[state|(state as Tile).x == 7 && (state as Tile).y == 5], 2)
		val advice12 = new Advice(lake.states.findFirst[state|(state as Tile).x == 7 && (state as Tile).y == 6], -2)
		val advice13 = new Advice(lake.states.findFirst[state|(state as Tile).x == 10 && (state as Tile).y == 11], -2)
		val advice14 = new Advice(lake.states.findFirst[state|(state as Tile).x == 11 && (state as Tile).y == 11], 2)

		val adviceListHuman5 = (#[advice1] + #[advice2] + #[advice3] + #[advice4] + #[advice5] + #[advice6] +
			#[advice7] + #[advice8] + #[advice9] + #[advice10] + #[advice11] + #[advice12] + #[advice13] + #[advice14]).
			toList

		// compile advice into opinions
		val opinionList = adviceListHuman5.compileAllAdviceToOpinions(uncertainty, lake)

		return opinionList

	}

	def List<Opinion> getHuman5Opinions(Double uncertainty) {
		info("Compiling human 5 advice...")
		// create advice
		val advice1 = new Advice(lake.states.findFirst[state|(state as Tile).x == 4 && (state as Tile).y == 1], -2)
		val advice2 = new Advice(lake.states.findFirst[state|(state as Tile).x == 7 && (state as Tile).y == 3], -2)
		val advice3 = new Advice(lake.states.findFirst[state|(state as Tile).x == 4 && (state as Tile).y == 4], -2)
		val advice4 = new Advice(lake.states.findFirst[state|(state as Tile).x == 5 && (state as Tile).y == 5], -2)
		val advice5 = new Advice(lake.states.findFirst[state|(state as Tile).x == 7 && (state as Tile).y == 6], -2)
		val advice6 = new Advice(lake.states.findFirst[state|(state as Tile).x == 10 && (state as Tile).y == 11], -2)
		val advice7 = new Advice(lake.states.findFirst[state|(state as Tile).x == 11 && (state as Tile).y == 11], 2)

		val adviceListHuman5 = (#[advice1] + #[advice2] + #[advice3] + #[advice4] + #[advice5] + #[advice6] +
			#[advice7]).toList

		// compile advice into opinions
		val opinionList = adviceListHuman5.compileAllAdviceToOpinions(uncertainty, lake)

		return opinionList

	}

	// Run one experiment with single advisor (human or oracle) with modulated uncertainty
	def void runAdvisedAgentSingleAdvisor(String experimentMode) {
		info('''Starting advised agent («experimentMode»)''')
		val List<Double> uncertaintyList = #[0.01, 0.2, 0.4, 0.6, 0.8]

		for (uncertainty : uncertaintyList) {
			info('''============ u = «uncertainty» ============''')
			// 1 SET UP RL AGENT
			val agent = LakeFactory.eINSTANCE.createTruck
			lake.agent = agent

			val policy = rlFactory.eINSTANCE.createPolicy
			agent.policy = policy

			val actions = new ActionFactory().allActions(agent)

			explorationStrategy.initializePolicy(policy, actions, lake.states)

			val stateTrajectoryData = rlFactory.eINSTANCE.createStateTrajectoryData
			agent.currentStateTrajectory = stateTrajectoryData

			// 2 GET OPINIONS
			val opinionList = switch (experimentMode) {
				case 'all':
					getAllOpinions(uncertainty)
				case 'holes':
					getHolesAndGoalsOpinions(uncertainty)
				case 'human10':
					getHuman10Opinions(uncertainty)
				case 'human5':
					getHuman5Opinions(uncertainty)
				default:
					throw new IllegalArgumentException(
						"Incorrect experiment mode (valid options = [all, holes, human10, human5])")
			}

			// 3 SHAPE POLICY
			info("Shaping policy...")
			lake.shapePolicy(opinionList)

			// 4 AGENT STARTS EXPLORATION
			info("Agent starting exploration...")
			agent.currentState = lake.states.head
		}

	}

	// COOP ADVISORS
	def List<Opinion> getCoop10Opinions() {} // TODO

	def List<Opinion> getCoop5Opinions() {} // TODO

	// 2 Run one experiment with human advisors with uncertainty as a function of distance
	def void runAdvisedAgentCoop(String experimentMode) {} // TODO

	// Experiment Runner
	@Test
	def void runner() {
		info("=======================================================================")
		info('''RUNNING «NUMBER_OF_EXPERIMENTS» EXPERIMENTS FOR «MAX_EPISODES» EPISODES (MAX STEPS = «MAX_STEPS») ON «lake.size»x«lake.size» LAKE''')
		for (var experimentNumber = 0; experimentNumber < NUMBER_OF_EXPERIMENTS; experimentNumber++) {
			info('''EXPERIMENT NUMBER: «experimentNumber»''')
			runRandomAgent() // Change experiment type here
			info("FINISHED EXPERIMENT\n")
		}
		info("DONE")

	}
}

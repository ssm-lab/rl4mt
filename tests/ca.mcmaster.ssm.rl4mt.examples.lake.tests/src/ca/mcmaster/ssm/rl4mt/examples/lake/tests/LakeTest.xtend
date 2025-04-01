package ca.mcmaster.ssm.rl4mt.examples.lake.tests

import ca.mcmaster.ssm.rl4mt.examples.lake.actions.ActionFactory
import ca.mcmaster.ssm.rl4mt.examples.lake.navigation.StateNavigation
import ca.mcmaster.ssm.rl4mt.lake.lake.FrozenTile
import ca.mcmaster.ssm.rl4mt.lake.lake.HoleTile
import ca.mcmaster.ssm.rl4mt.lake.lake.Lake
import ca.mcmaster.ssm.rl4mt.lake.lake.LakeFactory
import ca.mcmaster.ssm.rl4mt.lake.lake.Tile
import ca.mcmaster.ssm.rl4mt.rl.Agent
import ca.mcmaster.ssm.rl4mt.rl.advice.Advice
import ca.mcmaster.ssm.rl4mt.rl.advice.Opinion
import ca.mcmaster.ssm.rl4mt.rl.advice.OpinionTools
import ca.mcmaster.ssm.rl4mt.rl.exploration.ExplorationStrategy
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
import ca.mcmaster.ssm.rl4mt.rl.exploration.RandomExploration
import java.util.Map
import org.eclipse.xtend.lib.annotations.Accessors

class LakeTest {

	extension Logger logger = Logger.getLogger(LakeTest)
	extension MapTools mapTools = new MapTools()

	val NUMBER_OF_EXPERIMENTS = 5
	val MAX_EPISODES = 10000
	val MAX_STEPS = 100
	//var ExplorationStrategy explorationStrategy = new RandomExploration(MAX_EPISODES, MAX_STEPS)
	var ExplorationStrategy explorationStrategy = new PolicyBasedExploration(MAX_EPISODES, MAX_STEPS)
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

	def Agent prepareExperiment() {
		val agent = LakeFactory.eINSTANCE.createTruck
		lake.agent = agent

		val policy = rlFactory.eINSTANCE.createPolicy
		agent.policy = policy

		new ActionFactory().allActions(agent)

		val stateTrajectoryData = rlFactory.eINSTANCE.createStateTrajectoryData
		agent.currentStateTrajectory = stateTrajectoryData

		return agent
	}

	// RANDOM AGENT
	def void runRandomAgent() {
		for (var experimentNumber = 0; experimentNumber < NUMBER_OF_EXPERIMENTS; experimentNumber++) {
			info('''=============== EXPERIMENT NUMBER: «experimentNumber» ===============''')

			// 1 SET UP RL AGENT
			val Agent agent = prepareExperiment

			info("Starting random agent...")

			if (!(explorationStrategy instanceof RandomExploration)) {
				throw new IllegalArgumentException
			}

			// 2 AGENT STARTS EXPLORATION 
			debug('''Agent starts on tile (0, 0).''')
			agent.currentState = lake.states.head

		}
		info("=============== FINISHED EXPERIMENTS ===============")
	}

	// UNADVISED AGENT
	def void runUnadvisedAgent() {
		for (var experimentNumber = 0; experimentNumber < NUMBER_OF_EXPERIMENTS; experimentNumber++) {
			info('''=============== EXPERIMENT NUMBER: «experimentNumber» ===============''')

			// 1 SET UP RL AGENT
			val Agent agent = prepareExperiment

			info("Starting unadvised agent...")

			if (!(explorationStrategy instanceof PolicyBasedExploration)) {
				throw new IllegalArgumentException
			}

			(explorationStrategy as PolicyBasedExploration).initializePolicy(agent, lake.states)

			// 2 AGENT STARTS EXPLORATION 
			debug('''Agent starts on tile (0, 0).''')
			agent.currentState = lake.states.head

		}
		info("=============== FINISHED EXPERIMENTS ===============")
	}

	// SINGLE ADVISOR
	enum SingleExperimentMode {
		ALL,
		HOLES_AND_GOAL,
		HUMAN10,
		HUMAN5
	}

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
		val adviceListHuman = #[
			new Advice(lake.states.findFirst[state|(state as Tile).x == 1 && (state as Tile).y == 1], 1),
			new Advice(lake.states.findFirst[state|(state as Tile).x == 4 && (state as Tile).y == 1], -2),
			new Advice(lake.states.findFirst[state|(state as Tile).x == 2 && (state as Tile).y == 2], 1),
			new Advice(lake.states.findFirst[state|(state as Tile).x == 4 && (state as Tile).y == 3], 1),
			new Advice(lake.states.findFirst[state|(state as Tile).x == 5 && (state as Tile).y == 3], 2),
			new Advice(lake.states.findFirst[state|(state as Tile).x == 7 && (state as Tile).y == 3], -2),
			new Advice(lake.states.findFirst[state|(state as Tile).x == 4 && (state as Tile).y == 4], -2),
			new Advice(lake.states.findFirst[state|(state as Tile).x == 6 && (state as Tile).y == 4], 2),
			new Advice(lake.states.findFirst[state|(state as Tile).x == 9 && (state as Tile).y == 4], -2),
			new Advice(lake.states.findFirst[state|(state as Tile).x == 5 && (state as Tile).y == 5], -2),
			new Advice(lake.states.findFirst[state|(state as Tile).x == 7 && (state as Tile).y == 5], 2),
			new Advice(lake.states.findFirst[state|(state as Tile).x == 7 && (state as Tile).y == 6], -2),
			new Advice(lake.states.findFirst[state|(state as Tile).x == 10 && (state as Tile).y == 11], -2),
			new Advice(lake.states.findFirst[state|(state as Tile).x == 11 && (state as Tile).y == 11], 2)].toList

		// compile advice into opinions
		val opinionList = adviceListHuman.compileAllAdviceToOpinions(uncertainty, lake)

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

	// Run experiments with single advisor (human or oracle) with modulated uncertainty
	def void runAdvisedAgentSingleAdvisor(SingleExperimentMode experimentMode) {
		info('''STARTING ADVISED AGENT («experimentMode»)''')
		val List<Double> uncertaintyList = #[0.01, 0.2, 0.4, 0.6, 0.8]
		for (uncertainty : uncertaintyList) {
			info('''RUNNING «NUMBER_OF_EXPERIMENTS» EXPERIMENTS FOR «MAX_EPISODES» EPISODES (MAX STEPS = «MAX_STEPS») ON «lake.size»x«lake.size» LAKE''')
			info('''===================== u = «uncertainty» =====================''')

			for (var experimentNumber = 0; experimentNumber < NUMBER_OF_EXPERIMENTS; experimentNumber++) {
				info('''=============== EXPERIMENT NUMBER: «experimentNumber» ===============''')

				// 1 SET UP RL AGENT
				val Agent agent = prepareExperiment()

				if (!(explorationStrategy instanceof PolicyBasedExploration)) {
					throw new IllegalArgumentException
				}

				(explorationStrategy as PolicyBasedExploration).initializePolicy(agent, lake.states)

				// 2 GET OPINIONS
				val opinionList = switch (experimentMode) {
					case ALL:
						getAllOpinions(uncertainty)
					case HOLES_AND_GOAL:
						getHolesAndGoalsOpinions(uncertainty)
					case HUMAN10:
						getHuman10Opinions(uncertainty)
					case HUMAN5:
						getHuman5Opinions(uncertainty)
					default:
						throw new IllegalArgumentException("Incorrect experiment mode")
				}

				// 3 SHAPE POLICY
				info("Shaping policy...")
				lake.shapePolicy(opinionList)

				// 4 AGENT STARTS EXPLORATION
				info("Agent starting exploration...")
				agent.currentState = lake.states.head
			}
			info("=============== FINISHED EXPERIMENTS ===============\n")
		}
		info("DONE")
	}

	// COOP ADVISORS
	enum CoopExperimentMode {
		SEQUENTIAL_10,
		SEQUENTIAL_5,
		PARALLEL_10,
		PARALLEL_5
	}

	def Map<Advice, Double> assignUncertainty(List<Advice> adviceList, Position advisorPosition) {
		val adviceListWithUncertainty = <Advice, Double>newHashMap
		adviceList.forEach [ it |
			val statePosition = new Position((state as Tile).x, (state as Tile).y)
			adviceListWithUncertainty.put(it, getUncertainty(advisorPosition, statePosition))
		]
		adviceListWithUncertainty
	}

	def double getUncertainty(Position advisorPosition, Position statePosition) {
		val distance = Math.abs(advisorPosition.x - statePosition.x) + Math.abs(advisorPosition.y - statePosition.y)
		val maxDistance = 11 + 11

		val double uncertainty = (distance * 1.0) / (maxDistance * 1.0)
		return uncertainty
	}

	static class Position {
		@Accessors int x
		@Accessors int y

		new(int x, int y) {
			this.x = x
			this.y = y
		}
	}

	def List<Opinion> getCoop10SequentialOpinions() {
		info("Compiling coop 10 sequential advice...")

		// create advice from 0, 0
		val adviceListFrom0_0 = #[
			new Advice(lake.states.findFirst[state|(state as Tile).x == 4 && (state as Tile).y == 0], -2),
			new Advice(lake.states.findFirst[state|(state as Tile).x == 5 && (state as Tile).y == 0], -2),
			new Advice(lake.states.findFirst[state|(state as Tile).x == 4 && (state as Tile).y == 1], -2),
			new Advice(lake.states.findFirst[state|(state as Tile).x == 5 && (state as Tile).y == 1], -2),
			new Advice(lake.states.findFirst[state|(state as Tile).x == 6 && (state as Tile).y == 1], -1),
			new Advice(lake.states.findFirst[state|(state as Tile).x == 4 && (state as Tile).y == 2], 1),
			new Advice(lake.states.findFirst[state|(state as Tile).x == 7 && (state as Tile).y == 2], -2),
			new Advice(lake.states.findFirst[state|(state as Tile).x == 0 && (state as Tile).y == 3], -2),
			new Advice(lake.states.findFirst[state|(state as Tile).x == 4 && (state as Tile).y == 3], 1),
			new Advice(lake.states.findFirst[state|(state as Tile).x == 5 && (state as Tile).y == 3], 1),
			new Advice(lake.states.findFirst[state|(state as Tile).x == 7 && (state as Tile).y == 3], -2),
			new Advice(lake.states.findFirst[state|(state as Tile).x == 4 && (state as Tile).y == 4], -2),
			new Advice(lake.states.findFirst[state|(state as Tile).x == 6 && (state as Tile).y == 4], 1),
			new Advice(lake.states.findFirst[state|(state as Tile).x == 5 && (state as Tile).y == 5], -2)
		].toList

		val adviceListUncertainty0_0 = adviceListFrom0_0.assignUncertainty(new Position(0, 0))
		val opinionList0_0 = adviceListUncertainty0_0.compileAllAdviceToOpinions(lake)

		// create advice from 11, 11
		val adviceListFrom11_11 = #[
			new Advice(lake.states.findFirst[state|(state as Tile).x == 10 && (state as Tile).y == 1], -1),
			new Advice(lake.states.findFirst[state|(state as Tile).x == 11 && (state as Tile).y == 1], -2),
			new Advice(lake.states.findFirst[state|(state as Tile).x == 9 && (state as Tile).y == 4], -2),
			new Advice(lake.states.findFirst[state|(state as Tile).x == 7 && (state as Tile).y == 5], 1),
			new Advice(lake.states.findFirst[state|(state as Tile).x == 8 && (state as Tile).y == 5], 1),
			new Advice(lake.states.findFirst[state|(state as Tile).x == 9 && (state as Tile).y == 5], 1),
			new Advice(lake.states.findFirst[state|(state as Tile).x == 5 && (state as Tile).y == 6], -2),
			new Advice(lake.states.findFirst[state|(state as Tile).x == 6 && (state as Tile).y == 6], -1),
			new Advice(lake.states.findFirst[state|(state as Tile).x == 7 && (state as Tile).y == 6], -2),
			new Advice(lake.states.findFirst[state|(state as Tile).x == 4 && (state as Tile).y == 9], -2),
			new Advice(lake.states.findFirst[state|(state as Tile).x == 6 && (state as Tile).y == 9], -2),
			new Advice(lake.states.findFirst[state|(state as Tile).x == 4 && (state as Tile).y == 10], -2),
			new Advice(lake.states.findFirst[state|(state as Tile).x == 10 && (state as Tile).y == 11], -2),
			new Advice(lake.states.findFirst[state|(state as Tile).x == 11 && (state as Tile).y == 11], 2)
		].toList

		val adviceListUncertainty11_11 = adviceListFrom11_11.assignUncertainty(new Position(11, 11))
		val opinionList11_11 = adviceListUncertainty11_11.compileAllAdviceToOpinions(lake)

		return (opinionList0_0 + opinionList11_11).toList
	}

	def List<Opinion> getCoop5SequentialOpinions() {
		info("Compiling coop 5 sequential advice...")

		// create advice from 0, 0
		val adviceListFrom0_0 = #[
			new Advice(lake.states.findFirst[state|(state as Tile).x == 4 && (state as Tile).y == 1], -2),
			new Advice(lake.states.findFirst[state|(state as Tile).x == 5 && (state as Tile).y == 1], -2),
			new Advice(lake.states.findFirst[state|(state as Tile).x == 6 && (state as Tile).y == 1], -1),
			new Advice(lake.states.findFirst[state|(state as Tile).x == 7 && (state as Tile).y == 2], -2),
			new Advice(lake.states.findFirst[state|(state as Tile).x == 7 && (state as Tile).y == 3], -2),
			new Advice(lake.states.findFirst[state|(state as Tile).x == 4 && (state as Tile).y == 4], -2),
			new Advice(lake.states.findFirst[state|(state as Tile).x == 5 && (state as Tile).y == 5], -2)
		].toList

		val adviceListUncertainty0_0 = adviceListFrom0_0.assignUncertainty(new Position(0, 0))
		val opinionList0_0 = adviceListUncertainty0_0.compileAllAdviceToOpinions(lake)

		// create advice from 11
		val adviceListFrom11_11 = #[
			new Advice(lake.states.findFirst[state|(state as Tile).x == 9 && (state as Tile).y == 4], -2),
			new Advice(lake.states.findFirst[state|(state as Tile).x == 7 && (state as Tile).y == 5], 1),
			new Advice(lake.states.findFirst[state|(state as Tile).x == 5 && (state as Tile).y == 6], -2),
			new Advice(lake.states.findFirst[state|(state as Tile).x == 7 && (state as Tile).y == 6], -2),
			new Advice(lake.states.findFirst[state|(state as Tile).x == 4 && (state as Tile).y == 9], -2),
			new Advice(lake.states.findFirst[state|(state as Tile).x == 10 && (state as Tile).y == 11], -2),
			new Advice(lake.states.findFirst[state|(state as Tile).x == 11 && (state as Tile).y == 11], 2)
		].toList

		val adviceListUncertainty11_11 = adviceListFrom11_11.assignUncertainty(new Position(11, 11))
		val opinionList11_11 = adviceListUncertainty11_11.compileAllAdviceToOpinions(lake)

		return (opinionList0_0 + opinionList11_11).toList

	}

	def List<Opinion> getCoop10ParallelOpinions() {
		info("Compiling coop 10 parallel advice...")

		// create advice from 11, 0
		val adviceListFrom11_0 = #[
			new Advice(lake.states.findFirst[state|(state as Tile).x == 4 && (state as Tile).y == 1], -2),
			new Advice(lake.states.findFirst[state|(state as Tile).x == 5 && (state as Tile).y == 1], -2),
			new Advice(lake.states.findFirst[state|(state as Tile).x == 6 && (state as Tile).y == 1], -1),
			new Advice(lake.states.findFirst[state|(state as Tile).x == 7 && (state as Tile).y == 1], -2),
			new Advice(lake.states.findFirst[state|(state as Tile).x == 8 && (state as Tile).y == 1], -2),
			new Advice(lake.states.findFirst[state|(state as Tile).x == 9 && (state as Tile).y == 1], -2),
			new Advice(lake.states.findFirst[state|(state as Tile).x == 10 && (state as Tile).y == 1], -1),
			new Advice(lake.states.findFirst[state|(state as Tile).x == 11 && (state as Tile).y == 1], -2),
			new Advice(lake.states.findFirst[state|(state as Tile).x == 7 && (state as Tile).y == 2], -2),
			new Advice(lake.states.findFirst[state|(state as Tile).x == 7 && (state as Tile).y == 3], -2),
			new Advice(lake.states.findFirst[state|(state as Tile).x == 9 && (state as Tile).y == 4], -2),
			new Advice(lake.states.findFirst[state|(state as Tile).x == 7 && (state as Tile).y == 6], -2),
			new Advice(lake.states.findFirst[state|(state as Tile).x == 11 && (state as Tile).y == 10], 1),
			new Advice(lake.states.findFirst[state|(state as Tile).x == 11 && (state as Tile).y == 11], 2)
		].toList

		val adviceListUncertainty11_0 = adviceListFrom11_0.assignUncertainty(new Position(11, 0))
		val opinionList11_0 = adviceListUncertainty11_0.compileAllAdviceToOpinions(lake)

		// create advice from 0, 11
		val adviceListFrom0_11 = #[
			new Advice(lake.states.findFirst[state|(state as Tile).x == 4 && (state as Tile).y == 4], -2),
			new Advice(lake.states.findFirst[state|(state as Tile).x == 5 && (state as Tile).y == 5], -2),
			new Advice(lake.states.findFirst[state|(state as Tile).x == 3 && (state as Tile).y == 6], -2),
			new Advice(lake.states.findFirst[state|(state as Tile).x == 5 && (state as Tile).y == 6], -2),
			new Advice(lake.states.findFirst[state|(state as Tile).x == 1 && (state as Tile).y == 7], -2),
			new Advice(lake.states.findFirst[state|(state as Tile).x == 3 && (state as Tile).y == 7], -2),
			new Advice(lake.states.findFirst[state|(state as Tile).x == 3 && (state as Tile).y == 8], -2),
			new Advice(lake.states.findFirst[state|(state as Tile).x == 1 && (state as Tile).y == 9], -2),
			new Advice(lake.states.findFirst[state|(state as Tile).x == 4 && (state as Tile).y == 9], -2),
			new Advice(lake.states.findFirst[state|(state as Tile).x == 6 && (state as Tile).y == 9], -2),
			new Advice(lake.states.findFirst[state|(state as Tile).x == 1 && (state as Tile).y == 10], -2),
			new Advice(lake.states.findFirst[state|(state as Tile).x == 4 && (state as Tile).y == 10], -2),
			new Advice(lake.states.findFirst[state|(state as Tile).x == 10 && (state as Tile).y == 11], -2),
			new Advice(lake.states.findFirst[state|(state as Tile).x == 11 && (state as Tile).y == 11], 2)
		]

		val adviceListUncertainty0_11 = adviceListFrom0_11.assignUncertainty(new Position(0, 11))
		val opinionList0_11 = adviceListUncertainty0_11.compileAllAdviceToOpinions(lake)

		return (opinionList11_0 + opinionList0_11).toList

	}

	def List<Opinion> getCoop5ParallelOpinions() {
		info("Compiling coop 5 parallel advice...")

		// create advice from 11, 0
		val adviceListFrom11_0 = #[
			new Advice(lake.states.findFirst[state|(state as Tile).x == 4 && (state as Tile).y == 1], -2),
			new Advice(lake.states.findFirst[state|(state as Tile).x == 7 && (state as Tile).y == 2], -2),
			new Advice(lake.states.findFirst[state|(state as Tile).x == 7 && (state as Tile).y == 3], -2),
			new Advice(lake.states.findFirst[state|(state as Tile).x == 9 && (state as Tile).y == 4], -2),
			new Advice(lake.states.findFirst[state|(state as Tile).x == 7 && (state as Tile).y == 6], -2),
			new Advice(lake.states.findFirst[state|(state as Tile).x == 11 && (state as Tile).y == 10], 1),
			new Advice(lake.states.findFirst[state|(state as Tile).x == 11 && (state as Tile).y == 11], 2)
		].toList

		val adviceListUncertainty11_0 = adviceListFrom11_0.assignUncertainty(new Position(11, 0))
		val opinionList11_0 = adviceListUncertainty11_0.compileAllAdviceToOpinions(lake)

		// create advice from 0, 11
		val adviceListFrom0_11 = #[
			new Advice(lake.states.findFirst[state|(state as Tile).x == 4 && (state as Tile).y == 4], -2),
			new Advice(lake.states.findFirst[state|(state as Tile).x == 5 && (state as Tile).y == 5], -2),
			new Advice(lake.states.findFirst[state|(state as Tile).x == 3 && (state as Tile).y == 6], -2),
			new Advice(lake.states.findFirst[state|(state as Tile).x == 5 && (state as Tile).y == 6], -2),
			new Advice(lake.states.findFirst[state|(state as Tile).x == 3 && (state as Tile).y == 7], -2),
			new Advice(lake.states.findFirst[state|(state as Tile).x == 4 && (state as Tile).y == 9], -2),
			new Advice(lake.states.findFirst[state|(state as Tile).x == 10 && (state as Tile).y == 11], -2)
		].toList

		val adviceListUncertainty0_11 = adviceListFrom0_11.assignUncertainty(new Position(0, 11))
		val opinionList0_11 = adviceListUncertainty0_11.compileAllAdviceToOpinions(lake)

		return (opinionList11_0 + opinionList0_11).toList
	}

	// 2 Run experiments with human advisors with uncertainty as a function of distance
	def void runAdvisedAgentCoop(CoopExperimentMode experimentMode) {
		info('''STARTING ADVISED AGENT («experimentMode»)''')

		for (var experimentNumber = 0; experimentNumber < NUMBER_OF_EXPERIMENTS; experimentNumber++) {
			info('''=============== EXPERIMENT NUMBER: «experimentNumber» ===============''')

			// 1 SET UP RL AGENT
			val Agent agent = prepareExperiment()

			if (!(explorationStrategy instanceof PolicyBasedExploration)) {
				throw new IllegalArgumentException
			}

			(explorationStrategy as PolicyBasedExploration).initializePolicy(agent, lake.states)

			// 2 GET OPINIONS
			val opinionList = switch (experimentMode) {
				case SEQUENTIAL_10:
					getCoop10SequentialOpinions()
				case SEQUENTIAL_5:
					getCoop5SequentialOpinions()
				case PARALLEL_10:
					getCoop10ParallelOpinions()
				case PARALLEL_5:
					getCoop5ParallelOpinions()
				default:
					throw new IllegalArgumentException("Incorrect experiment mode")
			}

			// 3 SHAPE POLICY
			info("Shaping policy...")
			lake.shapePolicy(opinionList)

			// 4 AGENT STARTS EXPLORATION
			info("Agent starting exploration...")
			agent.currentState = lake.states.head

		}
		info("=============== FINISHED EXPERIMENT ===============\n")
	}

// Experiment Runner
	@Test
	def void runner() {
		runAdvisedAgentCoop(CoopExperimentMode.SEQUENTIAL_10)// Change experiment type here + change explorationStrategy up around line #40-41
	}
}

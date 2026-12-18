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

class LakeTestUnadvised {

	extension Logger logger = Logger.getLogger(LakeTestUnadvised)
	extension MapTools mapTools = new MapTools()
	
	val NUMBER_OF_EXPERIMENTS = ExperimentSettings.NUMBER_OF_EXPERIMENTS
	val MAX_EPISODES = ExperimentSettings.MAX_EPISODES
	val MAX_STEPS = ExperimentSettings.MAX_STEPS
	
	var ExplorationStrategy explorationStrategy = new PolicyBasedExploration(MAX_EPISODES, MAX_STEPS)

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

	// UNADVISED AGENT
	def void runUnadvisedAgent() {
		for (var experimentNumber = 0; experimentNumber < NUMBER_OF_EXPERIMENTS; experimentNumber++) {
			info('''=============== EXPERIMENT NUMBER: «experimentNumber» ===============''')
			
			val long experimentSeed = ExperimentSettings.BASE_SEED + experimentNumber
			explorationStrategy.setRandomSeed(experimentSeed)
			info('''Random seed: «experimentSeed»''')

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

// Experiment Runner
	@Test
	def void runner() {
		runUnadvisedAgent() 
	}
}

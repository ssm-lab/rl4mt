package ca.mcmaster.ssm.rl4mt.examples.lake.tests

import ca.mcmaster.ssm.rl4mt.lake.lake.Lake
import ca.mcmaster.ssm.rl4mt.lake.lake.LakeFactory
import ca.mcmaster.ssm.rl4mt.lake.lake.Tile
import ca.mcmaster.ssm.rl4mt.utils.MapTools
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

	val mapTools = new MapTools()

	@BeforeEach
	def void setUp() {
		Logger.getRootLogger().setLevel(Level.DEBUG);

		lake = mapTools.generateMap()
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

		agent.currentState = lake.state.findFirst [
			(it as Tile).x == (agent.currentState as Tile).x + 1 && (it as Tile).y == (agent.currentState as Tile).y
		]
		debug('''Agent is on tile («(agent.currentState as Tile).x», «(agent.currentState as Tile).y»)''')
		
		agent.currentState = lake.state.findFirst [
			(it as Tile).x == (agent.currentState as Tile).x + 1 && (it as Tile).y == (agent.currentState as Tile).y
		]
		agent.currentState = lake.state.findFirst [
			(it as Tile).x == (agent.currentState as Tile).x + 1 && (it as Tile).y == (agent.currentState as Tile).y
		]
		agent.currentState = lake.state.findFirst [
			(it as Tile).x == (agent.currentState as Tile).x + 1 && (it as Tile).y == (agent.currentState as Tile).y
		]
		agent.currentState = lake.state.findFirst [
			(it as Tile).x == (agent.currentState as Tile).x + 1 && (it as Tile).y == (agent.currentState as Tile).y
		]
		
	}
}

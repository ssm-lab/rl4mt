package ca.mcmaster.ssm.rl4mt.examples.lake.tests

import ca.mcmaster.ssm.rl4mt.examples.lake.LakeFactory
import java.util.Collections
import org.apache.log4j.Level
import org.apache.log4j.Logger
import org.eclipse.emf.common.util.URI
import org.eclipse.emf.ecore.EObject
import org.eclipse.emf.ecore.resource.Resource
import org.eclipse.emf.ecore.resource.impl.ResourceSetImpl
import org.eclipse.emf.ecore.xmi.impl.XMIResourceFactoryImpl
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test

class QueryTests {
	
	extension Logger logger = Logger.getLogger(QueryTests)
	
	@BeforeEach
	def void setUp() {
		Logger.getRootLogger().setLevel(Level.DEBUG);
	}
	
	def Resource prepareResource(){
		debug('''preparing Resource''')
		//val extensionToFactoryMap = Resource.Factory.Registry.INSTANCE.extensionToFactoryMap
		//extensionToFactoryMap.put("lake", new XMIResourceFactoryImpl())
		val resourceSet = new ResourceSetImpl()
		val resource = resourceSet.getResource(URI.createPlatformPluginURI("ca.mcmaster.ssm.rl4mt.examples.lake.metamodel/example.lake", true), true)
		
		return resource
	}
	
	def Resource createResource(EObject eObject) {
		val reg = Resource.Factory.Registry.INSTANCE;
		val m = reg.getExtensionToFactoryMap();
		m.put("key", new XMIResourceFactoryImpl());
		val resSet = new ResourceSetImpl();
		val resource = resSet.createResource(URI.createFileURI("lake"));
		resource.getContents().add(eObject);
		resource.save(Collections.EMPTY_MAP);
		
		return resource
    }
	
	
	@Test
	def void dummyTest(){
		println("apple")
		
		val lake = LakeFactory.eINSTANCE.createLake
		
		val tile1 = LakeFactory.eINSTANCE.createFrozenTile
		lake.tiles.add(tile1)
		tile1.x=1
		tile1.y=1
		
		val tile2 = LakeFactory.eINSTANCE.createFrozenTile
		lake.tiles.add(tile2)
		tile2.x=1
		tile2.y=2
		
		val tile3 = LakeFactory.eINSTANCE.createHoleTile
		lake.tiles.add(tile3)
		tile3.x=1
		tile3.y=3
		
		val agent = LakeFactory.eINSTANCE.createAgent
		lake.agent = agent
		agent.position = tile1
		
		val resource = createResource(lake)
		val transformations = new LakeTransformations(resource)
		
		println('''Agent is on tile («agent.position.x», «agent.position.y»)''')
		
		agent.position = tile2
		println('''Agent is on tile («agent.position.x», «agent.position.y»)''')
		
		agent.position = tile3
		println('''Agent is on tile («agent.position.x», «agent.position.y»)''')
	}
	
}
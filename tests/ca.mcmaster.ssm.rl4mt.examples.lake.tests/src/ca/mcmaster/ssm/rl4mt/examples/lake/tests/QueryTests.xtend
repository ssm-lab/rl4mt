package ca.mcmaster.ssm.rl4mt.examples.lake.tests

import ca.mcmaster.ssm.rl4mt.examples.lake.LakeFactory
import org.junit.jupiter.api.Test
import org.eclipse.emf.ecore.resource.Resource
import org.eclipse.emf.ecore.xmi.impl.XMIResourceFactoryImpl
import org.eclipse.emf.ecore.resource.impl.ResourceSetImpl
import org.eclipse.emf.common.util.URI
import org.apache.log4j.Logger
import org.junit.jupiter.api.BeforeEach
import org.apache.log4j.Level
import org.eclipse.emf.ecore.EPackage
import java.util.stream.Stream
import org.eclipse.emf.ecore.resource.impl.BinaryResourceImpl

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
	
	def Resource createResource(Stream<EPackage> packages) {
		// val resourceSet = new ResourceSetImpl()
    	// val resourceFactory = __ -> new BinaryResourceImpl();
    	//resourceSet.getResourceFactoryRegistry().getContentTypeToFactoryMap().put("*", resourceFactory);
    	//packages.forEach(p -> resourceSet.getPackageRegistry().put(p.getNsURI(), p));
    	//return resourceSet.createResource(null);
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
		
		val agent = LakeFactory.eINSTANCE.createAgent
		lake.agent = agent
		agent.position = tile1
		
		val resource = prepareResource
		val transformations = new LakeTransformations(resource)
		
		println(lake.tiles.head.x)
		println(lake.tiles.head.y)
		print('''Agent is on tile («agent.position.x», «agent.position.y»)''')
	}
	
}
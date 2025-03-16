package ca.mcmaster.ssm.rl4mt.utils.tests

import ca.mcmaster.ssm.rl4mt.utils.MapTools
import org.junit.jupiter.api.Test
import static org.junit.Assert.assertEquals

class ParserTests {
	
	@Test
	def void testGenerateMap(){
		val mapTools = new MapTools()
		
		val lake = mapTools.generateMap()
		
		assertEquals(144, lake.tiles.size)
	}
	
}
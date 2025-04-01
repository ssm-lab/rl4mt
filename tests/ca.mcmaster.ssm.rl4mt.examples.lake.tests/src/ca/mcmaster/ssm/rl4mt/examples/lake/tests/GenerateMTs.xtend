package ca.mcmaster.ssm.rl4mt.examples.lake.tests

import ca.mcmaster.ssm.rl4mt.lake.lake.Direction
import java.io.File
import java.io.FileNotFoundException
import java.util.Scanner
import org.junit.Test

class GenerateMTs {
	val POLICY_FILE_PATH = "data//example-policy.txt"

	@Test
	def printFileContents() {
		try {
			val myObj = new File(POLICY_FILE_PATH)
			val myReader = new Scanner(myObj)
			while (myReader.hasNextLine()) {
				val policyEntry = myReader.nextLine()
				val splits = policyEntry.split(",")
				print('''Tile(«splits.get(0)», «splits.get(1)») probabilities: LEFT: «splits.get(2)»; DOWN: «splits.get(3)»; RIGHT: «splits.get(4)»; UP: «splits.get(5)».''')
				val actionProbabilities = splits.reverse.take(4).toList.reverse
				val maxProbability = actionProbabilities.max
				val indexedProbability = actionProbabilities.indexed
				val maxProbability2 = indexedProbability.maxBy[it.value]
				println('''  MAX is: «maxProbability2.value» at index «maxProbability2.key» -> Direction will be «getDirection(maxProbability2.key)»''')
			}
			myReader.close()
		} catch (FileNotFoundException e) {
			println("An error occurred.")
			e.printStackTrace()
		}
	}

	def getDirection(int indexInActionVector) {
		switch (indexInActionVector) {
			case 0: return Direction.LEFT
			case 1: return Direction.DOWN
			case 2: return Direction.RIGHT
			case 3: return Direction.UP
		}
	}
}

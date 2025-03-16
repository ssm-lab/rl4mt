package ca.mcmaster.ssm.rl4mt.rl.tests;

import org.junit.jupiter.api.Test;

import ca.mcmaster.ssm.rl4mt.rl.Agent;
import ca.mcmaster.ssm.rl4mt.rl.Environment;

public class RLTests {
	@Test
	public void dummyTest() {
		System.out.println("orange");
		int intialStateID = 1;
        int[][] stateRewards = {{0,-10}, {1, 0}, {2, 0}, {3, 10}};
        int numStates = 4;
        int numActions = 4;
        int MAX_EPISODES = 50;
        int MAX_STEPS = 2; 

        Environment env = new Environment(numStates, numActions, stateRewards, intialStateID);
        Agent agent = new Agent(env);

        agent.trainAgent(MAX_STEPS, MAX_EPISODES);

        System.out.println("\nPolicy after training");
        agent.policy.printMatrix();        	
	}

}

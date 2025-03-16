/*******************************************************************************
 * Copyright (c) 2025 Kyanna Dagenais, Istvan David
 * 
 * All rights reserved. This program and the accompanying materials
 * are made available under the terms of the Eclipse Public License 2.0
 * which accompanies this distribution, and is available at
 * https://www.eclipse.org/legal/epl-2.0/
 * 
 * SPDX-License-Identifier: EPL-2.0
 * 
 * Contributors:
 *    Kyanna Dagenais, Istvan David - initial API and implementation
 *******************************************************************************/

package ca.mcmaster.ssm.rl4mt.rl;

import java.util.ArrayList;
import java.util.List;

public class Agent {
	private Environment environment;
	public PolicyTools policy;
	public List<Integer> epStates = new ArrayList<>();
	public List<MoveStrategy> epActions = new ArrayList<>();
	public List<Integer> epRewards = new ArrayList<>();
	public List<double[]> epProbs = new ArrayList<>();
	public List<Integer> cumulativeReward = new ArrayList<>();

	public Agent(Environment environment) {
		this.environment = environment;
		this.policy = new PolicyTools(environment);
		System.out.println("AGENT CREATED...");
	}

	public void act() {
		int currentState = environment.getCurrentStateID();
		ActionResult actionResult = policy.chooseAction(currentState);
		MoveStrategy action = actionResult.getAction();

		epActions.add(action);
		epProbs.add(actionResult.getProbVector());
		// action.move();

		int[] result = environment.step(action);

		int reward = result[0];
		epRewards.add(reward);

		int nextState = result[1];
		epStates.add(nextState);
	}

	public void trainAgent(int MAX_STEPS, int MAX_EPISODES) {
		System.out.println("TRAINING AGENT...");

		for (int i = 0; i < MAX_EPISODES; i++) {
			int currentState = environment.getCurrentStateID();
			epStates.add(currentState);
			for (int j = 0; j < MAX_STEPS; j++) {
				act();
			}
			policy.updatePolicy(epStates, epActions, epProbs, epRewards);

			addCumulativeReward(epRewards);

			int episodeReward = cumulativeReward.get(cumulativeReward.size() - 1);
			System.out.println("Episode " + (i + 1) + ": Total Reward = " + episodeReward);

			epStates.clear();
			epActions.clear();
			epRewards.clear();
			epProbs.clear();
		}
	}

	private void addCumulativeReward(List<Integer> epRewards) {
		int totalEpReward = 0;

		for (int num : epRewards) {
			totalEpReward += num;
		}

		cumulativeReward.add(totalEpReward);
	}
}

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

public class Environment {
	private List<State> states;
	private State initialState;
	private State currentState;
	private int numStates;
	private int numActions;

	public Environment(int numStates, int numActions, int[][] stateRewards, int initialStateID) {
		System.out.println("ENVIRONMENT CREATED...");
		this.numStates = numStates;
		this.numActions = numActions;
		this.states = new ArrayList<>();

		for (int[] tuple : stateRewards) {
			State newState = new State(tuple[0], tuple[1]);
			states.add(newState);
		}

		this.initialState = states.get(initialStateID);
		this.currentState = initialState;
	}

	public int getNumStates() {
		return numStates;
	}

	public int getNumActions() {
		return numActions;
	}

	public State getCurrentState() {
		return currentState;
	}

	public int getCurrentStateID() {
		return currentState.id;
	}

	public int getCurrentStateReward() {
		return currentState.getReward();
	}

	public int[] step(MoveStrategy action) {
		int newStateID = currentState.id;

		// move
		if (action instanceof MoveUp) {
			newStateID += 0;
		} else if (action instanceof MoveDown) {
			newStateID -= 0;
		} else if (action instanceof MoveLeft) {
			newStateID -= 1;
		} else if (action instanceof MoveRight) {
			newStateID += 1;
		}

		// update state
		for (State state : states) {
			if (state.id == newStateID) {
				currentState = state;
				break;
			}
		}

		return new int[] { currentState.getReward(), currentState.id };
	}

	private class State {
		private int id;
		private int reward;

		private State(int id, int reward) {
			this.id = id;
			this.reward = reward;
		}

		public int getReward() {
			return reward;
		}
	}

}

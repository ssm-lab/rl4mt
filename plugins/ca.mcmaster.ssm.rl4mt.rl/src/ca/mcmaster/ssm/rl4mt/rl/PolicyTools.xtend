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

package ca.mcmaster.ssm.rl4mt.rl

import java.util.List
import org.apache.log4j.Logger

class PolicyTools {
	extension Logger logger = Logger.getLogger(PolicyTools)

	val DEFAULT_THETA = 0.0
	val DEFAULT_GAMMA = 0.9
	val DEFAULT_ALPHA = 0.01

	Policy policy

	new(Policy policy) {
		this.policy = policy
	}

	def void initializePolicy(List<Action> actions, List<State> states) {
		for (state : states) {
			for (action : actions) {
				val PolicyEntry policyEntry = rlFactory.eINSTANCE.createPolicyEntry
				policyEntry.action = action
				policyEntry.state = state
				policyEntry.theta = DEFAULT_THETA
				this.policy.entries.add(policyEntry)
			}
		}

		debug('''actions.length=«actions.length»''')
		debug('''states.length=«states.length»''')
		debug('''this.policy.entries.size=«this.policy.entries.size»''')

		if (this.policy.entries.size != actions.length * states.length)
			throw new IllegalStateException("Incorrect policy dimensions")
	}

	def Action chooseAction(State currentState) {
		val thetas = this.policy.entries.filter[it.state == currentState] // TODO check this returns thetas in the same order of actions everytime...
		val probabilities = computeProbability(thetas)
		val action = thetas.get(probabilities.indexOf(probabilities.max)).action

		return action
	}

	def List<Double> computeProbability(Iterable<PolicyEntry> policyEntries) {
		// store logits
		val List<Double> logits = newArrayList()
		for (entry : policyEntries) {
			logits.add(entry.theta)
		}

		val double maxLogit = logits.max

		// compute softmax
		val int numActions = logits.size
		val probs = newArrayOfSize(numActions)

		var double sumExp = 0.0
		for (var i = 0; i < numActions; i++) {
			probs.set(i, Math.exp(logits.get(i) - maxLogit))
			sumExp += probs.get(i)
		}

		// normalize
		for (var i = 0; i < numActions; i++) {
			probs.set(i, probs.get(i) / sumExp)
		}

		return probs
	}

	def void updatePolicy(List<StepTaken> trajectory) {
		val returns = calculateReturn(trajectory)

		for (var i = 0; i < returns.size; i++) {
			val step = trajectory.get(i)
			val state = step.getState()
			val thetas = this.policy.entries.filter[it.state == state]
			val action = step.getAction()
			// val actionIndex = getActionIndex(action) 
			val actionProbs = computeProbability(thetas)
			val actionReturn = returns.get(i)

		// for (var j = 0; j < thetas.size ; j++){
		// val phi = if (j == actionIndex) 1.0 else 0
		// theta[state][action] = theta[state][action] + DEFAULT_ALPHA * actionReturn * (phi - actionProbs.get(j))
		}

	}

	def List<Double> calculateReturn(List<StepTaken> trajectory) {
		val List<Double> returns = newArrayList()
		var size = returns.size
		for (var i = 0; i < size; i++) {
			returns.add(0.0)
		}

		var G = 0.0

		for (var i = size; i > 0; i--) {
			G = trajectory.get(i).getReward() + DEFAULT_GAMMA * G
			returns.set(i, G)
		}

		return returns
	}

}

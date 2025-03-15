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

public class ActionResult {
    private MoveStrategy action;
    private double probability;
    private double[] probVector;

    public ActionResult(MoveStrategy action, double probability, double[] probVector) {
        this.action = action;
        this.probability = probability;
        this.probVector = probVector;
    }

    public MoveStrategy getAction(){
        return action;
    }

    public double getProbability() {
        return probability;
    }

    public double[] getProbVector() {
        return probVector;
    }
}

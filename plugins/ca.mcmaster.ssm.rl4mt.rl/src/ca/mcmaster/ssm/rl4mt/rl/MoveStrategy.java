/*******************************************************************************
 * Copyright (c) 2025 Kyanna Dagenais, Istvan David
 * All rights reserved. This program and the accompanying materials
 * are made available under the terms of the Eclipse Public License v1.0
 * which accompanies this distribution, and is available at
 * http://www.eclipse.org/legal/epl-v10.html
 * 
 * Contributors:
 *    Kyanna Dagenais, Istvan David - initial API and implementation
 *******************************************************************************/

package ca.mcmaster.ssm.rl4mt.rl;

public interface MoveStrategy {
	void move();
}

class MoveUp implements MoveStrategy {
	@Override
	public void move() {
		System.out.println("Moving up...");
	}
}

class MoveDown implements MoveStrategy {
	@Override
	public void move() {
		System.out.println("Moving down...");
	}
}

class MoveLeft implements MoveStrategy {
	@Override
	public void move() {
		System.out.println("Moving left...");
	}
}

class MoveRight implements MoveStrategy {
	@Override
	public void move() {
		System.out.println("Moving right...");
	}
}
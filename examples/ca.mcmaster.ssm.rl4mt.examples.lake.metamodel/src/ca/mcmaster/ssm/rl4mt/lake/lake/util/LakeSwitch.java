/**
 */
package ca.mcmaster.ssm.rl4mt.lake.lake.util;

import ca.mcmaster.ssm.rl4mt.lake.lake.*;

import ca.mcmaster.ssm.rl4mt.rl.Action;
import ca.mcmaster.ssm.rl4mt.rl.Agent;
import ca.mcmaster.ssm.rl4mt.rl.Environment;
import ca.mcmaster.ssm.rl4mt.rl.State;

import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EPackage;

import org.eclipse.emf.ecore.util.Switch;

/**
 * <!-- begin-user-doc -->
 * The <b>Switch</b> for the model's inheritance hierarchy.
 * It supports the call {@link #doSwitch(EObject) doSwitch(object)}
 * to invoke the <code>caseXXX</code> method for each class of the model,
 * starting with the actual class of the object
 * and proceeding up the inheritance hierarchy
 * until a non-null result is returned,
 * which is the result of the switch.
 * <!-- end-user-doc -->
 * @see ca.mcmaster.ssm.rl4mt.lake.lake.LakePackage
 * @generated
 */
public class LakeSwitch<T> extends Switch<T> {
	/**
	 * The cached model package
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected static LakePackage modelPackage;

	/**
	 * Creates an instance of the switch.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public LakeSwitch() {
		if (modelPackage == null) {
			modelPackage = LakePackage.eINSTANCE;
		}
	}

	/**
	 * Checks whether this is a switch for the given package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param ePackage the package in question.
	 * @return whether this is a switch for the given package.
	 * @generated
	 */
	@Override
	protected boolean isSwitchFor(EPackage ePackage) {
		return ePackage == modelPackage;
	}

	/**
	 * Calls <code>caseXXX</code> for each class of the model until one returns a non null result; it yields that result.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the first non-null result returned by a <code>caseXXX</code> call.
	 * @generated
	 */
	@Override
	protected T doSwitch(int classifierID, EObject theEObject) {
		switch (classifierID) {
			case LakePackage.LAKE: {
				Lake lake = (Lake)theEObject;
				T result = caseLake(lake);
				if (result == null) result = caseEnvironment(lake);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case LakePackage.TILE: {
				Tile tile = (Tile)theEObject;
				T result = caseTile(tile);
				if (result == null) result = caseState(tile);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case LakePackage.FROZEN_TILE: {
				FrozenTile frozenTile = (FrozenTile)theEObject;
				T result = caseFrozenTile(frozenTile);
				if (result == null) result = caseTile(frozenTile);
				if (result == null) result = caseState(frozenTile);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case LakePackage.GOAL_TILE: {
				GoalTile goalTile = (GoalTile)theEObject;
				T result = caseGoalTile(goalTile);
				if (result == null) result = caseFrozenTile(goalTile);
				if (result == null) result = caseTile(goalTile);
				if (result == null) result = caseState(goalTile);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case LakePackage.START_TILE: {
				StartTile startTile = (StartTile)theEObject;
				T result = caseStartTile(startTile);
				if (result == null) result = caseFrozenTile(startTile);
				if (result == null) result = caseTile(startTile);
				if (result == null) result = caseState(startTile);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case LakePackage.HOLE_TILE: {
				HoleTile holeTile = (HoleTile)theEObject;
				T result = caseHoleTile(holeTile);
				if (result == null) result = caseTile(holeTile);
				if (result == null) result = caseState(holeTile);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case LakePackage.TRUCK: {
				Truck truck = (Truck)theEObject;
				T result = caseTruck(truck);
				if (result == null) result = caseAgent(truck);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case LakePackage.MOVE: {
				Move move = (Move)theEObject;
				T result = caseMove(move);
				if (result == null) result = caseAction(move);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case LakePackage.MOVE_LEFT: {
				MoveLeft moveLeft = (MoveLeft)theEObject;
				T result = caseMoveLeft(moveLeft);
				if (result == null) result = caseMove(moveLeft);
				if (result == null) result = caseAction(moveLeft);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case LakePackage.MOVE_RIGHT: {
				MoveRight moveRight = (MoveRight)theEObject;
				T result = caseMoveRight(moveRight);
				if (result == null) result = caseMove(moveRight);
				if (result == null) result = caseAction(moveRight);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case LakePackage.MOVE_UP: {
				MoveUp moveUp = (MoveUp)theEObject;
				T result = caseMoveUp(moveUp);
				if (result == null) result = caseMove(moveUp);
				if (result == null) result = caseAction(moveUp);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case LakePackage.MOVE_DOWN: {
				MoveDown moveDown = (MoveDown)theEObject;
				T result = caseMoveDown(moveDown);
				if (result == null) result = caseMove(moveDown);
				if (result == null) result = caseAction(moveDown);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			default: return defaultCase(theEObject);
		}
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Lake</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Lake</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseLake(Lake object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Tile</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Tile</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseTile(Tile object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Frozen Tile</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Frozen Tile</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseFrozenTile(FrozenTile object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Goal Tile</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Goal Tile</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseGoalTile(GoalTile object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Start Tile</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Start Tile</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseStartTile(StartTile object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Hole Tile</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Hole Tile</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseHoleTile(HoleTile object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Truck</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Truck</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseTruck(Truck object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Move</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Move</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseMove(Move object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Move Left</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Move Left</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseMoveLeft(MoveLeft object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Move Right</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Move Right</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseMoveRight(MoveRight object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Move Up</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Move Up</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseMoveUp(MoveUp object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Move Down</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Move Down</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseMoveDown(MoveDown object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Environment</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Environment</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseEnvironment(Environment object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>State</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>State</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseState(State object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Agent</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Agent</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseAgent(Agent object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Action</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Action</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseAction(Action object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>EObject</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch, but this is the last case anyway.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>EObject</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject)
	 * @generated
	 */
	@Override
	public T defaultCase(EObject object) {
		return null;
	}

} //LakeSwitch

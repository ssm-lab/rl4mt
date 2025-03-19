/**
 */
package ca.mcmaster.ssm.rl4mt.lake.lake.util;

import ca.mcmaster.ssm.rl4mt.lake.lake.*;

import ca.mcmaster.ssm.rl4mt.rl.Action;
import ca.mcmaster.ssm.rl4mt.rl.Agent;
import ca.mcmaster.ssm.rl4mt.rl.Environment;
import ca.mcmaster.ssm.rl4mt.rl.State;

import org.eclipse.emf.common.notify.Adapter;
import org.eclipse.emf.common.notify.Notifier;

import org.eclipse.emf.common.notify.impl.AdapterFactoryImpl;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * The <b>Adapter Factory</b> for the model.
 * It provides an adapter <code>createXXX</code> method for each class of the model.
 * <!-- end-user-doc -->
 * @see ca.mcmaster.ssm.rl4mt.lake.lake.LakePackage
 * @generated
 */
public class LakeAdapterFactory extends AdapterFactoryImpl {
	/**
	 * The cached model package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected static LakePackage modelPackage;

	/**
	 * Creates an instance of the adapter factory.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public LakeAdapterFactory() {
		if (modelPackage == null) {
			modelPackage = LakePackage.eINSTANCE;
		}
	}

	/**
	 * Returns whether this factory is applicable for the type of the object.
	 * <!-- begin-user-doc -->
	 * This implementation returns <code>true</code> if the object is either the model's package or is an instance object of the model.
	 * <!-- end-user-doc -->
	 * @return whether this factory is applicable for the type of the object.
	 * @generated
	 */
	@Override
	public boolean isFactoryForType(Object object) {
		if (object == modelPackage) {
			return true;
		}
		if (object instanceof EObject) {
			return ((EObject)object).eClass().getEPackage() == modelPackage;
		}
		return false;
	}

	/**
	 * The switch that delegates to the <code>createXXX</code> methods.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected LakeSwitch<Adapter> modelSwitch =
		new LakeSwitch<Adapter>() {
			@Override
			public Adapter caseLake(Lake object) {
				return createLakeAdapter();
			}
			@Override
			public Adapter caseTile(Tile object) {
				return createTileAdapter();
			}
			@Override
			public Adapter caseFrozenTile(FrozenTile object) {
				return createFrozenTileAdapter();
			}
			@Override
			public Adapter caseGoalTile(GoalTile object) {
				return createGoalTileAdapter();
			}
			@Override
			public Adapter caseStartTile(StartTile object) {
				return createStartTileAdapter();
			}
			@Override
			public Adapter caseHoleTile(HoleTile object) {
				return createHoleTileAdapter();
			}
			@Override
			public Adapter caseTruck(Truck object) {
				return createTruckAdapter();
			}
			@Override
			public Adapter caseMove(Move object) {
				return createMoveAdapter();
			}
			@Override
			public Adapter caseMoveLeft(MoveLeft object) {
				return createMoveLeftAdapter();
			}
			@Override
			public Adapter caseMoveRight(MoveRight object) {
				return createMoveRightAdapter();
			}
			@Override
			public Adapter caseMoveUp(MoveUp object) {
				return createMoveUpAdapter();
			}
			@Override
			public Adapter caseMoveDown(MoveDown object) {
				return createMoveDownAdapter();
			}
			@Override
			public Adapter caseEnvironment(Environment object) {
				return createEnvironmentAdapter();
			}
			@Override
			public Adapter caseState(State object) {
				return createStateAdapter();
			}
			@Override
			public Adapter caseAgent(Agent object) {
				return createAgentAdapter();
			}
			@Override
			public Adapter caseAction(Action object) {
				return createActionAdapter();
			}
			@Override
			public Adapter defaultCase(EObject object) {
				return createEObjectAdapter();
			}
		};

	/**
	 * Creates an adapter for the <code>target</code>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param target the object to adapt.
	 * @return the adapter for the <code>target</code>.
	 * @generated
	 */
	@Override
	public Adapter createAdapter(Notifier target) {
		return modelSwitch.doSwitch((EObject)target);
	}


	/**
	 * Creates a new adapter for an object of class '{@link ca.mcmaster.ssm.rl4mt.lake.lake.Lake <em>Lake</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see ca.mcmaster.ssm.rl4mt.lake.lake.Lake
	 * @generated
	 */
	public Adapter createLakeAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link ca.mcmaster.ssm.rl4mt.lake.lake.Tile <em>Tile</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see ca.mcmaster.ssm.rl4mt.lake.lake.Tile
	 * @generated
	 */
	public Adapter createTileAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link ca.mcmaster.ssm.rl4mt.lake.lake.FrozenTile <em>Frozen Tile</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see ca.mcmaster.ssm.rl4mt.lake.lake.FrozenTile
	 * @generated
	 */
	public Adapter createFrozenTileAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link ca.mcmaster.ssm.rl4mt.lake.lake.GoalTile <em>Goal Tile</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see ca.mcmaster.ssm.rl4mt.lake.lake.GoalTile
	 * @generated
	 */
	public Adapter createGoalTileAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link ca.mcmaster.ssm.rl4mt.lake.lake.StartTile <em>Start Tile</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see ca.mcmaster.ssm.rl4mt.lake.lake.StartTile
	 * @generated
	 */
	public Adapter createStartTileAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link ca.mcmaster.ssm.rl4mt.lake.lake.HoleTile <em>Hole Tile</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see ca.mcmaster.ssm.rl4mt.lake.lake.HoleTile
	 * @generated
	 */
	public Adapter createHoleTileAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link ca.mcmaster.ssm.rl4mt.lake.lake.Truck <em>Truck</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see ca.mcmaster.ssm.rl4mt.lake.lake.Truck
	 * @generated
	 */
	public Adapter createTruckAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link ca.mcmaster.ssm.rl4mt.lake.lake.Move <em>Move</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see ca.mcmaster.ssm.rl4mt.lake.lake.Move
	 * @generated
	 */
	public Adapter createMoveAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link ca.mcmaster.ssm.rl4mt.lake.lake.MoveLeft <em>Move Left</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see ca.mcmaster.ssm.rl4mt.lake.lake.MoveLeft
	 * @generated
	 */
	public Adapter createMoveLeftAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link ca.mcmaster.ssm.rl4mt.lake.lake.MoveRight <em>Move Right</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see ca.mcmaster.ssm.rl4mt.lake.lake.MoveRight
	 * @generated
	 */
	public Adapter createMoveRightAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link ca.mcmaster.ssm.rl4mt.lake.lake.MoveUp <em>Move Up</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see ca.mcmaster.ssm.rl4mt.lake.lake.MoveUp
	 * @generated
	 */
	public Adapter createMoveUpAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link ca.mcmaster.ssm.rl4mt.lake.lake.MoveDown <em>Move Down</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see ca.mcmaster.ssm.rl4mt.lake.lake.MoveDown
	 * @generated
	 */
	public Adapter createMoveDownAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link ca.mcmaster.ssm.rl4mt.rl.Environment <em>Environment</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see ca.mcmaster.ssm.rl4mt.rl.Environment
	 * @generated
	 */
	public Adapter createEnvironmentAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link ca.mcmaster.ssm.rl4mt.rl.State <em>State</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see ca.mcmaster.ssm.rl4mt.rl.State
	 * @generated
	 */
	public Adapter createStateAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link ca.mcmaster.ssm.rl4mt.rl.Agent <em>Agent</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see ca.mcmaster.ssm.rl4mt.rl.Agent
	 * @generated
	 */
	public Adapter createAgentAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link ca.mcmaster.ssm.rl4mt.rl.Action <em>Action</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see ca.mcmaster.ssm.rl4mt.rl.Action
	 * @generated
	 */
	public Adapter createActionAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for the default case.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @generated
	 */
	public Adapter createEObjectAdapter() {
		return null;
	}

} //LakeAdapterFactory

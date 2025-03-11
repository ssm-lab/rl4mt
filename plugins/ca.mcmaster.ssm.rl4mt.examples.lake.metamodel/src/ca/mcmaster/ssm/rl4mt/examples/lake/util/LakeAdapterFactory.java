/**
 */
package ca.mcmaster.ssm.rl4mt.examples.lake.util;

import ca.mcmaster.ssm.rl4mt.examples.lake.*;

import org.eclipse.emf.common.notify.Adapter;
import org.eclipse.emf.common.notify.Notifier;

import org.eclipse.emf.common.notify.impl.AdapterFactoryImpl;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * The <b>Adapter Factory</b> for the model.
 * It provides an adapter <code>createXXX</code> method for each class of the model.
 * <!-- end-user-doc -->
 * @see ca.mcmaster.ssm.rl4mt.examples.lake.LakePackage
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
	 * Creates a new adapter for an object of class '{@link ca.mcmaster.ssm.rl4mt.examples.lake.Lake <em>Lake</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see ca.mcmaster.ssm.rl4mt.examples.lake.Lake
	 * @generated
	 */
	public Adapter createLakeAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link ca.mcmaster.ssm.rl4mt.examples.lake.Tile <em>Tile</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see ca.mcmaster.ssm.rl4mt.examples.lake.Tile
	 * @generated
	 */
	public Adapter createTileAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link ca.mcmaster.ssm.rl4mt.examples.lake.FrozenTile <em>Frozen Tile</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see ca.mcmaster.ssm.rl4mt.examples.lake.FrozenTile
	 * @generated
	 */
	public Adapter createFrozenTileAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link ca.mcmaster.ssm.rl4mt.examples.lake.GoalTile <em>Goal Tile</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see ca.mcmaster.ssm.rl4mt.examples.lake.GoalTile
	 * @generated
	 */
	public Adapter createGoalTileAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link ca.mcmaster.ssm.rl4mt.examples.lake.StartTile <em>Start Tile</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see ca.mcmaster.ssm.rl4mt.examples.lake.StartTile
	 * @generated
	 */
	public Adapter createStartTileAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link ca.mcmaster.ssm.rl4mt.examples.lake.HoleTile <em>Hole Tile</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see ca.mcmaster.ssm.rl4mt.examples.lake.HoleTile
	 * @generated
	 */
	public Adapter createHoleTileAdapter() {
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

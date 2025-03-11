/**
 */
package ca.mcmaster.ssm.rl4mt.examples.lake.impl;

import ca.mcmaster.ssm.rl4mt.examples.lake.*;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EPackage;

import org.eclipse.emf.ecore.impl.EFactoryImpl;

import org.eclipse.emf.ecore.plugin.EcorePlugin;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model <b>Factory</b>.
 * <!-- end-user-doc -->
 * @generated
 */
public class LakeFactoryImpl extends EFactoryImpl implements LakeFactory {
	/**
	 * Creates the default factory implementation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static LakeFactory init() {
		try {
			LakeFactory theLakeFactory = (LakeFactory)EPackage.Registry.INSTANCE.getEFactory(LakePackage.eNS_URI);
			if (theLakeFactory != null) {
				return theLakeFactory;
			}
		}
		catch (Exception exception) {
			EcorePlugin.INSTANCE.log(exception);
		}
		return new LakeFactoryImpl();
	}

	/**
	 * Creates an instance of the factory.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public LakeFactoryImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EObject create(EClass eClass) {
		switch (eClass.getClassifierID()) {
			case LakePackage.LAKE: return createLake();
			case LakePackage.TILE: return createTile();
			case LakePackage.FROZEN_TILE: return createFrozenTile();
			case LakePackage.GOAL_TILE: return createGoalTile();
			case LakePackage.START_TILE: return createStartTile();
			case LakePackage.HOLE_TILE: return createHoleTile();
			default:
				throw new IllegalArgumentException("The class '" + eClass.getName() + "' is not a valid classifier");
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Lake createLake() {
		LakeImpl lake = new LakeImpl();
		return lake;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Tile createTile() {
		TileImpl tile = new TileImpl();
		return tile;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public FrozenTile createFrozenTile() {
		FrozenTileImpl frozenTile = new FrozenTileImpl();
		return frozenTile;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public GoalTile createGoalTile() {
		GoalTileImpl goalTile = new GoalTileImpl();
		return goalTile;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public StartTile createStartTile() {
		StartTileImpl startTile = new StartTileImpl();
		return startTile;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public HoleTile createHoleTile() {
		HoleTileImpl holeTile = new HoleTileImpl();
		return holeTile;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public LakePackage getLakePackage() {
		return (LakePackage)getEPackage();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @deprecated
	 * @generated
	 */
	@Deprecated
	public static LakePackage getPackage() {
		return LakePackage.eINSTANCE;
	}

} //LakeFactoryImpl

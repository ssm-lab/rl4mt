/**
 */
package ca.mcmaster.ssm.rl4mt.lake.lake.impl;

import ca.mcmaster.ssm.rl4mt.lake.lake.FrozenTile;
import ca.mcmaster.ssm.rl4mt.lake.lake.GoalTile;
import ca.mcmaster.ssm.rl4mt.lake.lake.HoleTile;
import ca.mcmaster.ssm.rl4mt.lake.lake.Lake;
import ca.mcmaster.ssm.rl4mt.lake.lake.LakeFactory;
import ca.mcmaster.ssm.rl4mt.lake.lake.LakePackage;
import ca.mcmaster.ssm.rl4mt.lake.lake.Move;
import ca.mcmaster.ssm.rl4mt.lake.lake.MoveDown;
import ca.mcmaster.ssm.rl4mt.lake.lake.MoveLeft;
import ca.mcmaster.ssm.rl4mt.lake.lake.MoveRight;
import ca.mcmaster.ssm.rl4mt.lake.lake.MoveUp;
import ca.mcmaster.ssm.rl4mt.lake.lake.StartTile;
import ca.mcmaster.ssm.rl4mt.lake.lake.Tile;
import ca.mcmaster.ssm.rl4mt.lake.lake.Truck;

import ca.mcmaster.ssm.rl4mt.rl.rlPackage;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EPackage;

import org.eclipse.emf.ecore.impl.EPackageImpl;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model <b>Package</b>.
 * <!-- end-user-doc -->
 * @generated
 */
public class LakePackageImpl extends EPackageImpl implements LakePackage {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass lakeEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass tileEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass frozenTileEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass goalTileEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass startTileEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass holeTileEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass truckEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass moveEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass moveLeftEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass moveRightEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass moveUpEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass moveDownEClass = null;

	/**
	 * Creates an instance of the model <b>Package</b>, registered with
	 * {@link org.eclipse.emf.ecore.EPackage.Registry EPackage.Registry} by the package
	 * package URI value.
	 * <p>Note: the correct way to create the package is via the static
	 * factory method {@link #init init()}, which also performs
	 * initialization of the package, or returns the registered package,
	 * if one already exists.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.eclipse.emf.ecore.EPackage.Registry
	 * @see ca.mcmaster.ssm.rl4mt.lake.lake.LakePackage#eNS_URI
	 * @see #init()
	 * @generated
	 */
	private LakePackageImpl() {
		super(eNS_URI, LakeFactory.eINSTANCE);
	}
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private static boolean isInited = false;

	/**
	 * Creates, registers, and initializes the <b>Package</b> for this model, and for any others upon which it depends.
	 *
	 * <p>This method is used to initialize {@link LakePackage#eINSTANCE} when that field is accessed.
	 * Clients should not invoke it directly. Instead, they should simply access that field to obtain the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #eNS_URI
	 * @see #createPackageContents()
	 * @see #initializePackageContents()
	 * @generated
	 */
	public static LakePackage init() {
		if (isInited) return (LakePackage)EPackage.Registry.INSTANCE.getEPackage(LakePackage.eNS_URI);

		// Obtain or create and register package
		Object registeredLakePackage = EPackage.Registry.INSTANCE.get(eNS_URI);
		LakePackageImpl theLakePackage = registeredLakePackage instanceof LakePackageImpl ? (LakePackageImpl)registeredLakePackage : new LakePackageImpl();

		isInited = true;

		// Initialize simple dependencies
		rlPackage.eINSTANCE.eClass();

		// Create package meta-data objects
		theLakePackage.createPackageContents();

		// Initialize created meta-data
		theLakePackage.initializePackageContents();

		// Mark meta-data to indicate it can't be changed
		theLakePackage.freeze();

		// Update the registry and return the package
		EPackage.Registry.INSTANCE.put(LakePackage.eNS_URI, theLakePackage);
		return theLakePackage;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getLake() {
		return lakeEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getLake_Size() {
		return (EAttribute)lakeEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getTile() {
		return tileEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getTile_X() {
		return (EAttribute)tileEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getTile_Y() {
		return (EAttribute)tileEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getFrozenTile() {
		return frozenTileEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getGoalTile() {
		return goalTileEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getStartTile() {
		return startTileEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getHoleTile() {
		return holeTileEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getTruck() {
		return truckEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getMove() {
		return moveEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getMoveLeft() {
		return moveLeftEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getMoveRight() {
		return moveRightEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getMoveUp() {
		return moveUpEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getMoveDown() {
		return moveDownEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public LakeFactory getLakeFactory() {
		return (LakeFactory)getEFactoryInstance();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private boolean isCreated = false;

	/**
	 * Creates the meta-model objects for the package.  This method is
	 * guarded to have no affect on any invocation but its first.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void createPackageContents() {
		if (isCreated) return;
		isCreated = true;

		// Create classes and their features
		lakeEClass = createEClass(LAKE);
		createEAttribute(lakeEClass, LAKE__SIZE);

		tileEClass = createEClass(TILE);
		createEAttribute(tileEClass, TILE__X);
		createEAttribute(tileEClass, TILE__Y);

		frozenTileEClass = createEClass(FROZEN_TILE);

		goalTileEClass = createEClass(GOAL_TILE);

		startTileEClass = createEClass(START_TILE);

		holeTileEClass = createEClass(HOLE_TILE);

		truckEClass = createEClass(TRUCK);

		moveEClass = createEClass(MOVE);

		moveLeftEClass = createEClass(MOVE_LEFT);

		moveRightEClass = createEClass(MOVE_RIGHT);

		moveUpEClass = createEClass(MOVE_UP);

		moveDownEClass = createEClass(MOVE_DOWN);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private boolean isInitialized = false;

	/**
	 * Complete the initialization of the package and its meta-model.  This
	 * method is guarded to have no affect on any invocation but its first.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void initializePackageContents() {
		if (isInitialized) return;
		isInitialized = true;

		// Initialize package
		setName(eNAME);
		setNsPrefix(eNS_PREFIX);
		setNsURI(eNS_URI);

		// Obtain other dependent packages
		rlPackage therlPackage = (rlPackage)EPackage.Registry.INSTANCE.getEPackage(rlPackage.eNS_URI);

		// Create type parameters

		// Set bounds for type parameters

		// Add supertypes to classes
		lakeEClass.getESuperTypes().add(therlPackage.getEnvironment());
		tileEClass.getESuperTypes().add(therlPackage.getState());
		frozenTileEClass.getESuperTypes().add(this.getTile());
		goalTileEClass.getESuperTypes().add(this.getFrozenTile());
		startTileEClass.getESuperTypes().add(this.getFrozenTile());
		holeTileEClass.getESuperTypes().add(this.getTile());
		truckEClass.getESuperTypes().add(therlPackage.getAgent());
		moveEClass.getESuperTypes().add(therlPackage.getAction());
		moveLeftEClass.getESuperTypes().add(this.getMove());
		moveRightEClass.getESuperTypes().add(this.getMove());
		moveUpEClass.getESuperTypes().add(this.getMove());
		moveDownEClass.getESuperTypes().add(this.getMove());

		// Initialize classes, features, and operations; add parameters
		initEClass(lakeEClass, Lake.class, "Lake", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getLake_Size(), ecorePackage.getEInt(), "size", null, 0, 1, Lake.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(tileEClass, Tile.class, "Tile", IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getTile_X(), ecorePackage.getEInt(), "x", null, 0, 1, Tile.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getTile_Y(), ecorePackage.getEInt(), "y", null, 0, 1, Tile.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(frozenTileEClass, FrozenTile.class, "FrozenTile", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		initEClass(goalTileEClass, GoalTile.class, "GoalTile", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		initEClass(startTileEClass, StartTile.class, "StartTile", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		initEClass(holeTileEClass, HoleTile.class, "HoleTile", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		initEClass(truckEClass, Truck.class, "Truck", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		initEClass(moveEClass, Move.class, "Move", IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		initEClass(moveLeftEClass, MoveLeft.class, "MoveLeft", IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		initEClass(moveRightEClass, MoveRight.class, "MoveRight", IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		initEClass(moveUpEClass, MoveUp.class, "MoveUp", IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		initEClass(moveDownEClass, MoveDown.class, "MoveDown", IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);

		// Create resource
		createResource(eNS_URI);
	}

} //LakePackageImpl

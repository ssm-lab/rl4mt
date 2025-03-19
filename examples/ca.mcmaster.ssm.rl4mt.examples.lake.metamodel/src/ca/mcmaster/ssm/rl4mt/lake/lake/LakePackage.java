/**
 */
package ca.mcmaster.ssm.rl4mt.lake.lake;

import ca.mcmaster.ssm.rl4mt.rl.rlPackage;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EPackage;

/**
 * <!-- begin-user-doc -->
 * The <b>Package</b> for the model.
 * It contains accessors for the meta objects to represent
 * <ul>
 *   <li>each class,</li>
 *   <li>each feature of each class,</li>
 *   <li>each operation of each class,</li>
 *   <li>each enum,</li>
 *   <li>and each data type</li>
 * </ul>
 * <!-- end-user-doc -->
 * @see ca.mcmaster.ssm.rl4mt.lake.lake.LakeFactory
 * @model kind="package"
 * @generated
 */
public interface LakePackage extends EPackage {
	/**
	 * The package name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNAME = "lake";

	/**
	 * The package namespace URI.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_URI = "https://mcmaster.ca/rl4mt/lake/metamodel";

	/**
	 * The package namespace name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_PREFIX = "ca.mcmaster.ssm.rl4mt.examples.lake.metamodel";

	/**
	 * The singleton instance of the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	LakePackage eINSTANCE = ca.mcmaster.ssm.rl4mt.lake.lake.impl.LakePackageImpl.init();

	/**
	 * The meta object id for the '{@link ca.mcmaster.ssm.rl4mt.lake.lake.impl.LakeImpl <em>Lake</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see ca.mcmaster.ssm.rl4mt.lake.lake.impl.LakeImpl
	 * @see ca.mcmaster.ssm.rl4mt.lake.lake.impl.LakePackageImpl#getLake()
	 * @generated
	 */
	int LAKE = 0;

	/**
	 * The feature id for the '<em><b>Agent</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LAKE__AGENT = rlPackage.ENVIRONMENT__AGENT;

	/**
	 * The feature id for the '<em><b>States</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LAKE__STATES = rlPackage.ENVIRONMENT__STATES;

	/**
	 * The feature id for the '<em><b>Size</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LAKE__SIZE = rlPackage.ENVIRONMENT_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Lake</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LAKE_FEATURE_COUNT = rlPackage.ENVIRONMENT_FEATURE_COUNT + 1;

	/**
	 * The operation id for the '<em>Step</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LAKE___STEP__ACTION_STATE = rlPackage.ENVIRONMENT___STEP__ACTION_STATE;

	/**
	 * The number of operations of the '<em>Lake</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LAKE_OPERATION_COUNT = rlPackage.ENVIRONMENT_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link ca.mcmaster.ssm.rl4mt.lake.lake.impl.TileImpl <em>Tile</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see ca.mcmaster.ssm.rl4mt.lake.lake.impl.TileImpl
	 * @see ca.mcmaster.ssm.rl4mt.lake.lake.impl.LakePackageImpl#getTile()
	 * @generated
	 */
	int TILE = 1;

	/**
	 * The feature id for the '<em><b>Reward</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TILE__REWARD = rlPackage.STATE__REWARD;

	/**
	 * The feature id for the '<em><b>Terminating</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TILE__TERMINATING = rlPackage.STATE__TERMINATING;

	/**
	 * The feature id for the '<em><b>X</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TILE__X = rlPackage.STATE_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Y</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TILE__Y = rlPackage.STATE_FEATURE_COUNT + 1;

	/**
	 * The number of structural features of the '<em>Tile</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TILE_FEATURE_COUNT = rlPackage.STATE_FEATURE_COUNT + 2;

	/**
	 * The number of operations of the '<em>Tile</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TILE_OPERATION_COUNT = rlPackage.STATE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link ca.mcmaster.ssm.rl4mt.lake.lake.impl.FrozenTileImpl <em>Frozen Tile</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see ca.mcmaster.ssm.rl4mt.lake.lake.impl.FrozenTileImpl
	 * @see ca.mcmaster.ssm.rl4mt.lake.lake.impl.LakePackageImpl#getFrozenTile()
	 * @generated
	 */
	int FROZEN_TILE = 2;

	/**
	 * The feature id for the '<em><b>Reward</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FROZEN_TILE__REWARD = TILE__REWARD;

	/**
	 * The feature id for the '<em><b>Terminating</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FROZEN_TILE__TERMINATING = TILE__TERMINATING;

	/**
	 * The feature id for the '<em><b>X</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FROZEN_TILE__X = TILE__X;

	/**
	 * The feature id for the '<em><b>Y</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FROZEN_TILE__Y = TILE__Y;

	/**
	 * The number of structural features of the '<em>Frozen Tile</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FROZEN_TILE_FEATURE_COUNT = TILE_FEATURE_COUNT + 0;

	/**
	 * The number of operations of the '<em>Frozen Tile</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FROZEN_TILE_OPERATION_COUNT = TILE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link ca.mcmaster.ssm.rl4mt.lake.lake.impl.GoalTileImpl <em>Goal Tile</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see ca.mcmaster.ssm.rl4mt.lake.lake.impl.GoalTileImpl
	 * @see ca.mcmaster.ssm.rl4mt.lake.lake.impl.LakePackageImpl#getGoalTile()
	 * @generated
	 */
	int GOAL_TILE = 3;

	/**
	 * The feature id for the '<em><b>Reward</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GOAL_TILE__REWARD = FROZEN_TILE__REWARD;

	/**
	 * The feature id for the '<em><b>Terminating</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GOAL_TILE__TERMINATING = FROZEN_TILE__TERMINATING;

	/**
	 * The feature id for the '<em><b>X</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GOAL_TILE__X = FROZEN_TILE__X;

	/**
	 * The feature id for the '<em><b>Y</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GOAL_TILE__Y = FROZEN_TILE__Y;

	/**
	 * The number of structural features of the '<em>Goal Tile</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GOAL_TILE_FEATURE_COUNT = FROZEN_TILE_FEATURE_COUNT + 0;

	/**
	 * The number of operations of the '<em>Goal Tile</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GOAL_TILE_OPERATION_COUNT = FROZEN_TILE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link ca.mcmaster.ssm.rl4mt.lake.lake.impl.StartTileImpl <em>Start Tile</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see ca.mcmaster.ssm.rl4mt.lake.lake.impl.StartTileImpl
	 * @see ca.mcmaster.ssm.rl4mt.lake.lake.impl.LakePackageImpl#getStartTile()
	 * @generated
	 */
	int START_TILE = 4;

	/**
	 * The feature id for the '<em><b>Reward</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int START_TILE__REWARD = FROZEN_TILE__REWARD;

	/**
	 * The feature id for the '<em><b>Terminating</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int START_TILE__TERMINATING = FROZEN_TILE__TERMINATING;

	/**
	 * The feature id for the '<em><b>X</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int START_TILE__X = FROZEN_TILE__X;

	/**
	 * The feature id for the '<em><b>Y</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int START_TILE__Y = FROZEN_TILE__Y;

	/**
	 * The number of structural features of the '<em>Start Tile</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int START_TILE_FEATURE_COUNT = FROZEN_TILE_FEATURE_COUNT + 0;

	/**
	 * The number of operations of the '<em>Start Tile</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int START_TILE_OPERATION_COUNT = FROZEN_TILE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link ca.mcmaster.ssm.rl4mt.lake.lake.impl.HoleTileImpl <em>Hole Tile</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see ca.mcmaster.ssm.rl4mt.lake.lake.impl.HoleTileImpl
	 * @see ca.mcmaster.ssm.rl4mt.lake.lake.impl.LakePackageImpl#getHoleTile()
	 * @generated
	 */
	int HOLE_TILE = 5;

	/**
	 * The feature id for the '<em><b>Reward</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HOLE_TILE__REWARD = TILE__REWARD;

	/**
	 * The feature id for the '<em><b>Terminating</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HOLE_TILE__TERMINATING = TILE__TERMINATING;

	/**
	 * The feature id for the '<em><b>X</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HOLE_TILE__X = TILE__X;

	/**
	 * The feature id for the '<em><b>Y</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HOLE_TILE__Y = TILE__Y;

	/**
	 * The number of structural features of the '<em>Hole Tile</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HOLE_TILE_FEATURE_COUNT = TILE_FEATURE_COUNT + 0;

	/**
	 * The number of operations of the '<em>Hole Tile</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HOLE_TILE_OPERATION_COUNT = TILE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link ca.mcmaster.ssm.rl4mt.lake.lake.impl.TruckImpl <em>Truck</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see ca.mcmaster.ssm.rl4mt.lake.lake.impl.TruckImpl
	 * @see ca.mcmaster.ssm.rl4mt.lake.lake.impl.LakePackageImpl#getTruck()
	 * @generated
	 */
	int TRUCK = 6;

	/**
	 * The feature id for the '<em><b>Policy</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRUCK__POLICY = rlPackage.AGENT__POLICY;

	/**
	 * The feature id for the '<em><b>Current State</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRUCK__CURRENT_STATE = rlPackage.AGENT__CURRENT_STATE;

	/**
	 * The feature id for the '<em><b>Actions</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRUCK__ACTIONS = rlPackage.AGENT__ACTIONS;

	/**
	 * The number of structural features of the '<em>Truck</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRUCK_FEATURE_COUNT = rlPackage.AGENT_FEATURE_COUNT + 0;

	/**
	 * The number of operations of the '<em>Truck</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRUCK_OPERATION_COUNT = rlPackage.AGENT_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link ca.mcmaster.ssm.rl4mt.lake.lake.impl.MoveImpl <em>Move</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see ca.mcmaster.ssm.rl4mt.lake.lake.impl.MoveImpl
	 * @see ca.mcmaster.ssm.rl4mt.lake.lake.impl.LakePackageImpl#getMove()
	 * @generated
	 */
	int MOVE = 7;

	/**
	 * The number of structural features of the '<em>Move</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MOVE_FEATURE_COUNT = rlPackage.ACTION_FEATURE_COUNT + 0;

	/**
	 * The operation id for the '<em>Execute</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MOVE___EXECUTE__AGENT = rlPackage.ACTION___EXECUTE__AGENT;

	/**
	 * The operation id for the '<em>Enabled</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MOVE___ENABLED = rlPackage.ACTION___ENABLED;

	/**
	 * The number of operations of the '<em>Move</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MOVE_OPERATION_COUNT = rlPackage.ACTION_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link ca.mcmaster.ssm.rl4mt.lake.lake.impl.MoveLeftImpl <em>Move Left</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see ca.mcmaster.ssm.rl4mt.lake.lake.impl.MoveLeftImpl
	 * @see ca.mcmaster.ssm.rl4mt.lake.lake.impl.LakePackageImpl#getMoveLeft()
	 * @generated
	 */
	int MOVE_LEFT = 8;

	/**
	 * The number of structural features of the '<em>Move Left</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MOVE_LEFT_FEATURE_COUNT = MOVE_FEATURE_COUNT + 0;

	/**
	 * The operation id for the '<em>Execute</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MOVE_LEFT___EXECUTE__AGENT = MOVE___EXECUTE__AGENT;

	/**
	 * The operation id for the '<em>Enabled</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MOVE_LEFT___ENABLED = MOVE___ENABLED;

	/**
	 * The number of operations of the '<em>Move Left</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MOVE_LEFT_OPERATION_COUNT = MOVE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link ca.mcmaster.ssm.rl4mt.lake.lake.impl.MoveRightImpl <em>Move Right</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see ca.mcmaster.ssm.rl4mt.lake.lake.impl.MoveRightImpl
	 * @see ca.mcmaster.ssm.rl4mt.lake.lake.impl.LakePackageImpl#getMoveRight()
	 * @generated
	 */
	int MOVE_RIGHT = 9;

	/**
	 * The number of structural features of the '<em>Move Right</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MOVE_RIGHT_FEATURE_COUNT = MOVE_FEATURE_COUNT + 0;

	/**
	 * The operation id for the '<em>Execute</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MOVE_RIGHT___EXECUTE__AGENT = MOVE___EXECUTE__AGENT;

	/**
	 * The operation id for the '<em>Enabled</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MOVE_RIGHT___ENABLED = MOVE___ENABLED;

	/**
	 * The number of operations of the '<em>Move Right</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MOVE_RIGHT_OPERATION_COUNT = MOVE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link ca.mcmaster.ssm.rl4mt.lake.lake.impl.MoveUpImpl <em>Move Up</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see ca.mcmaster.ssm.rl4mt.lake.lake.impl.MoveUpImpl
	 * @see ca.mcmaster.ssm.rl4mt.lake.lake.impl.LakePackageImpl#getMoveUp()
	 * @generated
	 */
	int MOVE_UP = 10;

	/**
	 * The number of structural features of the '<em>Move Up</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MOVE_UP_FEATURE_COUNT = MOVE_FEATURE_COUNT + 0;

	/**
	 * The operation id for the '<em>Execute</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MOVE_UP___EXECUTE__AGENT = MOVE___EXECUTE__AGENT;

	/**
	 * The operation id for the '<em>Enabled</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MOVE_UP___ENABLED = MOVE___ENABLED;

	/**
	 * The number of operations of the '<em>Move Up</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MOVE_UP_OPERATION_COUNT = MOVE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link ca.mcmaster.ssm.rl4mt.lake.lake.impl.MoveDownImpl <em>Move Down</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see ca.mcmaster.ssm.rl4mt.lake.lake.impl.MoveDownImpl
	 * @see ca.mcmaster.ssm.rl4mt.lake.lake.impl.LakePackageImpl#getMoveDown()
	 * @generated
	 */
	int MOVE_DOWN = 11;

	/**
	 * The number of structural features of the '<em>Move Down</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MOVE_DOWN_FEATURE_COUNT = MOVE_FEATURE_COUNT + 0;

	/**
	 * The operation id for the '<em>Execute</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MOVE_DOWN___EXECUTE__AGENT = MOVE___EXECUTE__AGENT;

	/**
	 * The operation id for the '<em>Enabled</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MOVE_DOWN___ENABLED = MOVE___ENABLED;

	/**
	 * The number of operations of the '<em>Move Down</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MOVE_DOWN_OPERATION_COUNT = MOVE_OPERATION_COUNT + 0;


	/**
	 * Returns the meta object for class '{@link ca.mcmaster.ssm.rl4mt.lake.lake.Lake <em>Lake</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Lake</em>'.
	 * @see ca.mcmaster.ssm.rl4mt.lake.lake.Lake
	 * @generated
	 */
	EClass getLake();

	/**
	 * Returns the meta object for the attribute '{@link ca.mcmaster.ssm.rl4mt.lake.lake.Lake#getSize <em>Size</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Size</em>'.
	 * @see ca.mcmaster.ssm.rl4mt.lake.lake.Lake#getSize()
	 * @see #getLake()
	 * @generated
	 */
	EAttribute getLake_Size();

	/**
	 * Returns the meta object for class '{@link ca.mcmaster.ssm.rl4mt.lake.lake.Tile <em>Tile</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Tile</em>'.
	 * @see ca.mcmaster.ssm.rl4mt.lake.lake.Tile
	 * @generated
	 */
	EClass getTile();

	/**
	 * Returns the meta object for the attribute '{@link ca.mcmaster.ssm.rl4mt.lake.lake.Tile#getX <em>X</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>X</em>'.
	 * @see ca.mcmaster.ssm.rl4mt.lake.lake.Tile#getX()
	 * @see #getTile()
	 * @generated
	 */
	EAttribute getTile_X();

	/**
	 * Returns the meta object for the attribute '{@link ca.mcmaster.ssm.rl4mt.lake.lake.Tile#getY <em>Y</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Y</em>'.
	 * @see ca.mcmaster.ssm.rl4mt.lake.lake.Tile#getY()
	 * @see #getTile()
	 * @generated
	 */
	EAttribute getTile_Y();

	/**
	 * Returns the meta object for class '{@link ca.mcmaster.ssm.rl4mt.lake.lake.FrozenTile <em>Frozen Tile</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Frozen Tile</em>'.
	 * @see ca.mcmaster.ssm.rl4mt.lake.lake.FrozenTile
	 * @generated
	 */
	EClass getFrozenTile();

	/**
	 * Returns the meta object for class '{@link ca.mcmaster.ssm.rl4mt.lake.lake.GoalTile <em>Goal Tile</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Goal Tile</em>'.
	 * @see ca.mcmaster.ssm.rl4mt.lake.lake.GoalTile
	 * @generated
	 */
	EClass getGoalTile();

	/**
	 * Returns the meta object for class '{@link ca.mcmaster.ssm.rl4mt.lake.lake.StartTile <em>Start Tile</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Start Tile</em>'.
	 * @see ca.mcmaster.ssm.rl4mt.lake.lake.StartTile
	 * @generated
	 */
	EClass getStartTile();

	/**
	 * Returns the meta object for class '{@link ca.mcmaster.ssm.rl4mt.lake.lake.HoleTile <em>Hole Tile</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Hole Tile</em>'.
	 * @see ca.mcmaster.ssm.rl4mt.lake.lake.HoleTile
	 * @generated
	 */
	EClass getHoleTile();

	/**
	 * Returns the meta object for class '{@link ca.mcmaster.ssm.rl4mt.lake.lake.Truck <em>Truck</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Truck</em>'.
	 * @see ca.mcmaster.ssm.rl4mt.lake.lake.Truck
	 * @generated
	 */
	EClass getTruck();

	/**
	 * Returns the meta object for class '{@link ca.mcmaster.ssm.rl4mt.lake.lake.Move <em>Move</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Move</em>'.
	 * @see ca.mcmaster.ssm.rl4mt.lake.lake.Move
	 * @generated
	 */
	EClass getMove();

	/**
	 * Returns the meta object for class '{@link ca.mcmaster.ssm.rl4mt.lake.lake.MoveLeft <em>Move Left</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Move Left</em>'.
	 * @see ca.mcmaster.ssm.rl4mt.lake.lake.MoveLeft
	 * @generated
	 */
	EClass getMoveLeft();

	/**
	 * Returns the meta object for class '{@link ca.mcmaster.ssm.rl4mt.lake.lake.MoveRight <em>Move Right</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Move Right</em>'.
	 * @see ca.mcmaster.ssm.rl4mt.lake.lake.MoveRight
	 * @generated
	 */
	EClass getMoveRight();

	/**
	 * Returns the meta object for class '{@link ca.mcmaster.ssm.rl4mt.lake.lake.MoveUp <em>Move Up</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Move Up</em>'.
	 * @see ca.mcmaster.ssm.rl4mt.lake.lake.MoveUp
	 * @generated
	 */
	EClass getMoveUp();

	/**
	 * Returns the meta object for class '{@link ca.mcmaster.ssm.rl4mt.lake.lake.MoveDown <em>Move Down</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Move Down</em>'.
	 * @see ca.mcmaster.ssm.rl4mt.lake.lake.MoveDown
	 * @generated
	 */
	EClass getMoveDown();

	/**
	 * Returns the factory that creates the instances of the model.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the factory that creates the instances of the model.
	 * @generated
	 */
	LakeFactory getLakeFactory();

	/**
	 * <!-- begin-user-doc -->
	 * Defines literals for the meta objects that represent
	 * <ul>
	 *   <li>each class,</li>
	 *   <li>each feature of each class,</li>
	 *   <li>each operation of each class,</li>
	 *   <li>each enum,</li>
	 *   <li>and each data type</li>
	 * </ul>
	 * <!-- end-user-doc -->
	 * @generated
	 */
	interface Literals {
		/**
		 * The meta object literal for the '{@link ca.mcmaster.ssm.rl4mt.lake.lake.impl.LakeImpl <em>Lake</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see ca.mcmaster.ssm.rl4mt.lake.lake.impl.LakeImpl
		 * @see ca.mcmaster.ssm.rl4mt.lake.lake.impl.LakePackageImpl#getLake()
		 * @generated
		 */
		EClass LAKE = eINSTANCE.getLake();

		/**
		 * The meta object literal for the '<em><b>Size</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute LAKE__SIZE = eINSTANCE.getLake_Size();

		/**
		 * The meta object literal for the '{@link ca.mcmaster.ssm.rl4mt.lake.lake.impl.TileImpl <em>Tile</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see ca.mcmaster.ssm.rl4mt.lake.lake.impl.TileImpl
		 * @see ca.mcmaster.ssm.rl4mt.lake.lake.impl.LakePackageImpl#getTile()
		 * @generated
		 */
		EClass TILE = eINSTANCE.getTile();

		/**
		 * The meta object literal for the '<em><b>X</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute TILE__X = eINSTANCE.getTile_X();

		/**
		 * The meta object literal for the '<em><b>Y</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute TILE__Y = eINSTANCE.getTile_Y();

		/**
		 * The meta object literal for the '{@link ca.mcmaster.ssm.rl4mt.lake.lake.impl.FrozenTileImpl <em>Frozen Tile</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see ca.mcmaster.ssm.rl4mt.lake.lake.impl.FrozenTileImpl
		 * @see ca.mcmaster.ssm.rl4mt.lake.lake.impl.LakePackageImpl#getFrozenTile()
		 * @generated
		 */
		EClass FROZEN_TILE = eINSTANCE.getFrozenTile();

		/**
		 * The meta object literal for the '{@link ca.mcmaster.ssm.rl4mt.lake.lake.impl.GoalTileImpl <em>Goal Tile</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see ca.mcmaster.ssm.rl4mt.lake.lake.impl.GoalTileImpl
		 * @see ca.mcmaster.ssm.rl4mt.lake.lake.impl.LakePackageImpl#getGoalTile()
		 * @generated
		 */
		EClass GOAL_TILE = eINSTANCE.getGoalTile();

		/**
		 * The meta object literal for the '{@link ca.mcmaster.ssm.rl4mt.lake.lake.impl.StartTileImpl <em>Start Tile</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see ca.mcmaster.ssm.rl4mt.lake.lake.impl.StartTileImpl
		 * @see ca.mcmaster.ssm.rl4mt.lake.lake.impl.LakePackageImpl#getStartTile()
		 * @generated
		 */
		EClass START_TILE = eINSTANCE.getStartTile();

		/**
		 * The meta object literal for the '{@link ca.mcmaster.ssm.rl4mt.lake.lake.impl.HoleTileImpl <em>Hole Tile</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see ca.mcmaster.ssm.rl4mt.lake.lake.impl.HoleTileImpl
		 * @see ca.mcmaster.ssm.rl4mt.lake.lake.impl.LakePackageImpl#getHoleTile()
		 * @generated
		 */
		EClass HOLE_TILE = eINSTANCE.getHoleTile();

		/**
		 * The meta object literal for the '{@link ca.mcmaster.ssm.rl4mt.lake.lake.impl.TruckImpl <em>Truck</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see ca.mcmaster.ssm.rl4mt.lake.lake.impl.TruckImpl
		 * @see ca.mcmaster.ssm.rl4mt.lake.lake.impl.LakePackageImpl#getTruck()
		 * @generated
		 */
		EClass TRUCK = eINSTANCE.getTruck();

		/**
		 * The meta object literal for the '{@link ca.mcmaster.ssm.rl4mt.lake.lake.impl.MoveImpl <em>Move</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see ca.mcmaster.ssm.rl4mt.lake.lake.impl.MoveImpl
		 * @see ca.mcmaster.ssm.rl4mt.lake.lake.impl.LakePackageImpl#getMove()
		 * @generated
		 */
		EClass MOVE = eINSTANCE.getMove();

		/**
		 * The meta object literal for the '{@link ca.mcmaster.ssm.rl4mt.lake.lake.impl.MoveLeftImpl <em>Move Left</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see ca.mcmaster.ssm.rl4mt.lake.lake.impl.MoveLeftImpl
		 * @see ca.mcmaster.ssm.rl4mt.lake.lake.impl.LakePackageImpl#getMoveLeft()
		 * @generated
		 */
		EClass MOVE_LEFT = eINSTANCE.getMoveLeft();

		/**
		 * The meta object literal for the '{@link ca.mcmaster.ssm.rl4mt.lake.lake.impl.MoveRightImpl <em>Move Right</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see ca.mcmaster.ssm.rl4mt.lake.lake.impl.MoveRightImpl
		 * @see ca.mcmaster.ssm.rl4mt.lake.lake.impl.LakePackageImpl#getMoveRight()
		 * @generated
		 */
		EClass MOVE_RIGHT = eINSTANCE.getMoveRight();

		/**
		 * The meta object literal for the '{@link ca.mcmaster.ssm.rl4mt.lake.lake.impl.MoveUpImpl <em>Move Up</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see ca.mcmaster.ssm.rl4mt.lake.lake.impl.MoveUpImpl
		 * @see ca.mcmaster.ssm.rl4mt.lake.lake.impl.LakePackageImpl#getMoveUp()
		 * @generated
		 */
		EClass MOVE_UP = eINSTANCE.getMoveUp();

		/**
		 * The meta object literal for the '{@link ca.mcmaster.ssm.rl4mt.lake.lake.impl.MoveDownImpl <em>Move Down</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see ca.mcmaster.ssm.rl4mt.lake.lake.impl.MoveDownImpl
		 * @see ca.mcmaster.ssm.rl4mt.lake.lake.impl.LakePackageImpl#getMoveDown()
		 * @generated
		 */
		EClass MOVE_DOWN = eINSTANCE.getMoveDown();

	}

} //LakePackage

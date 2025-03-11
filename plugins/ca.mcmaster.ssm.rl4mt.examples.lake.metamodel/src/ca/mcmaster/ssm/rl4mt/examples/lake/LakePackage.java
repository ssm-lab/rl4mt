/**
 */
package ca.mcmaster.ssm.rl4mt.examples.lake;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EReference;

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
 * @see ca.mcmaster.ssm.rl4mt.examples.lake.LakeFactory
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
	String eNS_URI = "https://istvandavid.com/lab/rl4mt/lake/metamodel";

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
	LakePackage eINSTANCE = ca.mcmaster.ssm.rl4mt.examples.lake.impl.LakePackageImpl.init();

	/**
	 * The meta object id for the '{@link ca.mcmaster.ssm.rl4mt.examples.lake.impl.LakeImpl <em>Lake</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see ca.mcmaster.ssm.rl4mt.examples.lake.impl.LakeImpl
	 * @see ca.mcmaster.ssm.rl4mt.examples.lake.impl.LakePackageImpl#getLake()
	 * @generated
	 */
	int LAKE = 0;

	/**
	 * The feature id for the '<em><b>Size</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LAKE__SIZE = 0;

	/**
	 * The feature id for the '<em><b>Tiles</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LAKE__TILES = 1;

	/**
	 * The number of structural features of the '<em>Lake</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LAKE_FEATURE_COUNT = 2;

	/**
	 * The number of operations of the '<em>Lake</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LAKE_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link ca.mcmaster.ssm.rl4mt.examples.lake.impl.TileImpl <em>Tile</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see ca.mcmaster.ssm.rl4mt.examples.lake.impl.TileImpl
	 * @see ca.mcmaster.ssm.rl4mt.examples.lake.impl.LakePackageImpl#getTile()
	 * @generated
	 */
	int TILE = 1;

	/**
	 * The feature id for the '<em><b>X</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TILE__X = 0;

	/**
	 * The feature id for the '<em><b>Y</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TILE__Y = 1;

	/**
	 * The feature id for the '<em><b>Reward</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TILE__REWARD = 2;

	/**
	 * The number of structural features of the '<em>Tile</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TILE_FEATURE_COUNT = 3;

	/**
	 * The number of operations of the '<em>Tile</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TILE_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link ca.mcmaster.ssm.rl4mt.examples.lake.impl.FrozenTileImpl <em>Frozen Tile</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see ca.mcmaster.ssm.rl4mt.examples.lake.impl.FrozenTileImpl
	 * @see ca.mcmaster.ssm.rl4mt.examples.lake.impl.LakePackageImpl#getFrozenTile()
	 * @generated
	 */
	int FROZEN_TILE = 2;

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
	 * The feature id for the '<em><b>Reward</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FROZEN_TILE__REWARD = TILE__REWARD;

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
	 * The meta object id for the '{@link ca.mcmaster.ssm.rl4mt.examples.lake.impl.GoalTileImpl <em>Goal Tile</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see ca.mcmaster.ssm.rl4mt.examples.lake.impl.GoalTileImpl
	 * @see ca.mcmaster.ssm.rl4mt.examples.lake.impl.LakePackageImpl#getGoalTile()
	 * @generated
	 */
	int GOAL_TILE = 3;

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
	 * The feature id for the '<em><b>Reward</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GOAL_TILE__REWARD = FROZEN_TILE__REWARD;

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
	 * The meta object id for the '{@link ca.mcmaster.ssm.rl4mt.examples.lake.impl.StartTileImpl <em>Start Tile</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see ca.mcmaster.ssm.rl4mt.examples.lake.impl.StartTileImpl
	 * @see ca.mcmaster.ssm.rl4mt.examples.lake.impl.LakePackageImpl#getStartTile()
	 * @generated
	 */
	int START_TILE = 4;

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
	 * The feature id for the '<em><b>Reward</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int START_TILE__REWARD = FROZEN_TILE__REWARD;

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
	 * The meta object id for the '{@link ca.mcmaster.ssm.rl4mt.examples.lake.impl.HoleTileImpl <em>Hole Tile</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see ca.mcmaster.ssm.rl4mt.examples.lake.impl.HoleTileImpl
	 * @see ca.mcmaster.ssm.rl4mt.examples.lake.impl.LakePackageImpl#getHoleTile()
	 * @generated
	 */
	int HOLE_TILE = 5;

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
	 * The feature id for the '<em><b>Reward</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HOLE_TILE__REWARD = TILE__REWARD;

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
	 * Returns the meta object for class '{@link ca.mcmaster.ssm.rl4mt.examples.lake.Lake <em>Lake</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Lake</em>'.
	 * @see ca.mcmaster.ssm.rl4mt.examples.lake.Lake
	 * @generated
	 */
	EClass getLake();

	/**
	 * Returns the meta object for the attribute '{@link ca.mcmaster.ssm.rl4mt.examples.lake.Lake#getSize <em>Size</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Size</em>'.
	 * @see ca.mcmaster.ssm.rl4mt.examples.lake.Lake#getSize()
	 * @see #getLake()
	 * @generated
	 */
	EAttribute getLake_Size();

	/**
	 * Returns the meta object for the containment reference list '{@link ca.mcmaster.ssm.rl4mt.examples.lake.Lake#getTiles <em>Tiles</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Tiles</em>'.
	 * @see ca.mcmaster.ssm.rl4mt.examples.lake.Lake#getTiles()
	 * @see #getLake()
	 * @generated
	 */
	EReference getLake_Tiles();

	/**
	 * Returns the meta object for class '{@link ca.mcmaster.ssm.rl4mt.examples.lake.Tile <em>Tile</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Tile</em>'.
	 * @see ca.mcmaster.ssm.rl4mt.examples.lake.Tile
	 * @generated
	 */
	EClass getTile();

	/**
	 * Returns the meta object for the attribute '{@link ca.mcmaster.ssm.rl4mt.examples.lake.Tile#getX <em>X</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>X</em>'.
	 * @see ca.mcmaster.ssm.rl4mt.examples.lake.Tile#getX()
	 * @see #getTile()
	 * @generated
	 */
	EAttribute getTile_X();

	/**
	 * Returns the meta object for the attribute '{@link ca.mcmaster.ssm.rl4mt.examples.lake.Tile#getY <em>Y</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Y</em>'.
	 * @see ca.mcmaster.ssm.rl4mt.examples.lake.Tile#getY()
	 * @see #getTile()
	 * @generated
	 */
	EAttribute getTile_Y();

	/**
	 * Returns the meta object for the attribute '{@link ca.mcmaster.ssm.rl4mt.examples.lake.Tile#getReward <em>Reward</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Reward</em>'.
	 * @see ca.mcmaster.ssm.rl4mt.examples.lake.Tile#getReward()
	 * @see #getTile()
	 * @generated
	 */
	EAttribute getTile_Reward();

	/**
	 * Returns the meta object for class '{@link ca.mcmaster.ssm.rl4mt.examples.lake.FrozenTile <em>Frozen Tile</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Frozen Tile</em>'.
	 * @see ca.mcmaster.ssm.rl4mt.examples.lake.FrozenTile
	 * @generated
	 */
	EClass getFrozenTile();

	/**
	 * Returns the meta object for class '{@link ca.mcmaster.ssm.rl4mt.examples.lake.GoalTile <em>Goal Tile</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Goal Tile</em>'.
	 * @see ca.mcmaster.ssm.rl4mt.examples.lake.GoalTile
	 * @generated
	 */
	EClass getGoalTile();

	/**
	 * Returns the meta object for class '{@link ca.mcmaster.ssm.rl4mt.examples.lake.StartTile <em>Start Tile</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Start Tile</em>'.
	 * @see ca.mcmaster.ssm.rl4mt.examples.lake.StartTile
	 * @generated
	 */
	EClass getStartTile();

	/**
	 * Returns the meta object for class '{@link ca.mcmaster.ssm.rl4mt.examples.lake.HoleTile <em>Hole Tile</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Hole Tile</em>'.
	 * @see ca.mcmaster.ssm.rl4mt.examples.lake.HoleTile
	 * @generated
	 */
	EClass getHoleTile();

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
		 * The meta object literal for the '{@link ca.mcmaster.ssm.rl4mt.examples.lake.impl.LakeImpl <em>Lake</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see ca.mcmaster.ssm.rl4mt.examples.lake.impl.LakeImpl
		 * @see ca.mcmaster.ssm.rl4mt.examples.lake.impl.LakePackageImpl#getLake()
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
		 * The meta object literal for the '<em><b>Tiles</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference LAKE__TILES = eINSTANCE.getLake_Tiles();

		/**
		 * The meta object literal for the '{@link ca.mcmaster.ssm.rl4mt.examples.lake.impl.TileImpl <em>Tile</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see ca.mcmaster.ssm.rl4mt.examples.lake.impl.TileImpl
		 * @see ca.mcmaster.ssm.rl4mt.examples.lake.impl.LakePackageImpl#getTile()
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
		 * The meta object literal for the '<em><b>Reward</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute TILE__REWARD = eINSTANCE.getTile_Reward();

		/**
		 * The meta object literal for the '{@link ca.mcmaster.ssm.rl4mt.examples.lake.impl.FrozenTileImpl <em>Frozen Tile</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see ca.mcmaster.ssm.rl4mt.examples.lake.impl.FrozenTileImpl
		 * @see ca.mcmaster.ssm.rl4mt.examples.lake.impl.LakePackageImpl#getFrozenTile()
		 * @generated
		 */
		EClass FROZEN_TILE = eINSTANCE.getFrozenTile();

		/**
		 * The meta object literal for the '{@link ca.mcmaster.ssm.rl4mt.examples.lake.impl.GoalTileImpl <em>Goal Tile</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see ca.mcmaster.ssm.rl4mt.examples.lake.impl.GoalTileImpl
		 * @see ca.mcmaster.ssm.rl4mt.examples.lake.impl.LakePackageImpl#getGoalTile()
		 * @generated
		 */
		EClass GOAL_TILE = eINSTANCE.getGoalTile();

		/**
		 * The meta object literal for the '{@link ca.mcmaster.ssm.rl4mt.examples.lake.impl.StartTileImpl <em>Start Tile</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see ca.mcmaster.ssm.rl4mt.examples.lake.impl.StartTileImpl
		 * @see ca.mcmaster.ssm.rl4mt.examples.lake.impl.LakePackageImpl#getStartTile()
		 * @generated
		 */
		EClass START_TILE = eINSTANCE.getStartTile();

		/**
		 * The meta object literal for the '{@link ca.mcmaster.ssm.rl4mt.examples.lake.impl.HoleTileImpl <em>Hole Tile</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see ca.mcmaster.ssm.rl4mt.examples.lake.impl.HoleTileImpl
		 * @see ca.mcmaster.ssm.rl4mt.examples.lake.impl.LakePackageImpl#getHoleTile()
		 * @generated
		 */
		EClass HOLE_TILE = eINSTANCE.getHoleTile();

	}

} //LakePackage

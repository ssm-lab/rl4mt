/**
 */
package ca.mcmaster.ssm.rl4mt.examples.lake;

import org.eclipse.emf.ecore.EFactory;

/**
 * <!-- begin-user-doc -->
 * The <b>Factory</b> for the model.
 * It provides a create method for each non-abstract class of the model.
 * <!-- end-user-doc -->
 * @see ca.mcmaster.ssm.rl4mt.examples.lake.LakePackage
 * @generated
 */
public interface LakeFactory extends EFactory {
	/**
	 * The singleton instance of the factory.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	LakeFactory eINSTANCE = ca.mcmaster.ssm.rl4mt.examples.lake.impl.LakeFactoryImpl.init();

	/**
	 * Returns a new object of class '<em>Lake</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Lake</em>'.
	 * @generated
	 */
	Lake createLake();

	/**
	 * Returns a new object of class '<em>Tile</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Tile</em>'.
	 * @generated
	 */
	Tile createTile();

	/**
	 * Returns a new object of class '<em>Frozen Tile</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Frozen Tile</em>'.
	 * @generated
	 */
	FrozenTile createFrozenTile();

	/**
	 * Returns a new object of class '<em>Goal Tile</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Goal Tile</em>'.
	 * @generated
	 */
	GoalTile createGoalTile();

	/**
	 * Returns a new object of class '<em>Start Tile</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Start Tile</em>'.
	 * @generated
	 */
	StartTile createStartTile();

	/**
	 * Returns a new object of class '<em>Hole Tile</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Hole Tile</em>'.
	 * @generated
	 */
	HoleTile createHoleTile();

	/**
	 * Returns the package supported by this factory.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the package supported by this factory.
	 * @generated
	 */
	LakePackage getLakePackage();

} //LakeFactory

/**
 */
package ca.mcmaster.ssm.rl4mt.examples.lake;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Tile</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link ca.mcmaster.ssm.rl4mt.examples.lake.Tile#getX <em>X</em>}</li>
 *   <li>{@link ca.mcmaster.ssm.rl4mt.examples.lake.Tile#getY <em>Y</em>}</li>
 *   <li>{@link ca.mcmaster.ssm.rl4mt.examples.lake.Tile#getReward <em>Reward</em>}</li>
 * </ul>
 *
 * @see ca.mcmaster.ssm.rl4mt.examples.lake.LakePackage#getTile()
 * @model
 * @generated
 */
public interface Tile extends EObject {
	/**
	 * Returns the value of the '<em><b>X</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>X</em>' attribute.
	 * @see #setX(int)
	 * @see ca.mcmaster.ssm.rl4mt.examples.lake.LakePackage#getTile_X()
	 * @model
	 * @generated
	 */
	int getX();

	/**
	 * Sets the value of the '{@link ca.mcmaster.ssm.rl4mt.examples.lake.Tile#getX <em>X</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>X</em>' attribute.
	 * @see #getX()
	 * @generated
	 */
	void setX(int value);

	/**
	 * Returns the value of the '<em><b>Y</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Y</em>' attribute.
	 * @see #setY(int)
	 * @see ca.mcmaster.ssm.rl4mt.examples.lake.LakePackage#getTile_Y()
	 * @model
	 * @generated
	 */
	int getY();

	/**
	 * Sets the value of the '{@link ca.mcmaster.ssm.rl4mt.examples.lake.Tile#getY <em>Y</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Y</em>' attribute.
	 * @see #getY()
	 * @generated
	 */
	void setY(int value);

	/**
	 * Returns the value of the '<em><b>Reward</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Reward</em>' attribute.
	 * @see #setReward(int)
	 * @see ca.mcmaster.ssm.rl4mt.examples.lake.LakePackage#getTile_Reward()
	 * @model required="true"
	 * @generated
	 */
	int getReward();

	/**
	 * Sets the value of the '{@link ca.mcmaster.ssm.rl4mt.examples.lake.Tile#getReward <em>Reward</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Reward</em>' attribute.
	 * @see #getReward()
	 * @generated
	 */
	void setReward(int value);

} // Tile

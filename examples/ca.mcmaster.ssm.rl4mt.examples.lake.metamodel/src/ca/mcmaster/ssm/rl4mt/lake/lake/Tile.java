/**
 */
package ca.mcmaster.ssm.rl4mt.lake.lake;

import ca.mcmaster.ssm.rl4mt.rl.State;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Tile</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link ca.mcmaster.ssm.rl4mt.lake.lake.Tile#getX <em>X</em>}</li>
 *   <li>{@link ca.mcmaster.ssm.rl4mt.lake.lake.Tile#getY <em>Y</em>}</li>
 * </ul>
 *
 * @see ca.mcmaster.ssm.rl4mt.lake.lake.LakePackage#getTile()
 * @model abstract="true"
 * @generated
 */
public interface Tile extends State {
	/**
	 * Returns the value of the '<em><b>X</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>X</em>' attribute.
	 * @see #setX(int)
	 * @see ca.mcmaster.ssm.rl4mt.lake.lake.LakePackage#getTile_X()
	 * @model
	 * @generated
	 */
	int getX();

	/**
	 * Sets the value of the '{@link ca.mcmaster.ssm.rl4mt.lake.lake.Tile#getX <em>X</em>}' attribute.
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
	 * @see ca.mcmaster.ssm.rl4mt.lake.lake.LakePackage#getTile_Y()
	 * @model
	 * @generated
	 */
	int getY();

	/**
	 * Sets the value of the '{@link ca.mcmaster.ssm.rl4mt.lake.lake.Tile#getY <em>Y</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Y</em>' attribute.
	 * @see #getY()
	 * @generated
	 */
	void setY(int value);

} // Tile

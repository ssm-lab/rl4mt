/**
 */
package ca.mcmaster.ssm.rl4mt.examples.lake;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Lake</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link ca.mcmaster.ssm.rl4mt.examples.lake.Lake#getSize <em>Size</em>}</li>
 *   <li>{@link ca.mcmaster.ssm.rl4mt.examples.lake.Lake#getTiles <em>Tiles</em>}</li>
 * </ul>
 *
 * @see ca.mcmaster.ssm.rl4mt.examples.lake.LakePackage#getLake()
 * @model
 * @generated
 */
public interface Lake extends EObject {
	/**
	 * Returns the value of the '<em><b>Size</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Size</em>' attribute.
	 * @see #setSize(int)
	 * @see ca.mcmaster.ssm.rl4mt.examples.lake.LakePackage#getLake_Size()
	 * @model
	 * @generated
	 */
	int getSize();

	/**
	 * Sets the value of the '{@link ca.mcmaster.ssm.rl4mt.examples.lake.Lake#getSize <em>Size</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Size</em>' attribute.
	 * @see #getSize()
	 * @generated
	 */
	void setSize(int value);

	/**
	 * Returns the value of the '<em><b>Tiles</b></em>' containment reference list.
	 * The list contents are of type {@link ca.mcmaster.ssm.rl4mt.examples.lake.Tile}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Tiles</em>' containment reference list.
	 * @see ca.mcmaster.ssm.rl4mt.examples.lake.LakePackage#getLake_Tiles()
	 * @model containment="true"
	 * @generated
	 */
	EList<Tile> getTiles();

} // Lake

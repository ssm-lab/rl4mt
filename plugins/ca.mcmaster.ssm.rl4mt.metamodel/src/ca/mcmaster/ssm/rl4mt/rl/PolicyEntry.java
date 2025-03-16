/**
 */
package ca.mcmaster.ssm.rl4mt.rl;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Policy Entry</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link ca.mcmaster.ssm.rl4mt.rl.PolicyEntry#getState <em>State</em>}</li>
 *   <li>{@link ca.mcmaster.ssm.rl4mt.rl.PolicyEntry#getAction <em>Action</em>}</li>
 *   <li>{@link ca.mcmaster.ssm.rl4mt.rl.PolicyEntry#getTheta <em>Theta</em>}</li>
 * </ul>
 *
 * @see ca.mcmaster.ssm.rl4mt.rl.rlPackage#getPolicyEntry()
 * @model
 * @generated
 */
public interface PolicyEntry extends EObject {
	/**
	 * Returns the value of the '<em><b>State</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>State</em>' reference.
	 * @see #setState(State)
	 * @see ca.mcmaster.ssm.rl4mt.rl.rlPackage#getPolicyEntry_State()
	 * @model required="true"
	 * @generated
	 */
	State getState();

	/**
	 * Sets the value of the '{@link ca.mcmaster.ssm.rl4mt.rl.PolicyEntry#getState <em>State</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>State</em>' reference.
	 * @see #getState()
	 * @generated
	 */
	void setState(State value);

	/**
	 * Returns the value of the '<em><b>Action</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Action</em>' reference.
	 * @see #setAction(Action)
	 * @see ca.mcmaster.ssm.rl4mt.rl.rlPackage#getPolicyEntry_Action()
	 * @model required="true"
	 * @generated
	 */
	Action getAction();

	/**
	 * Sets the value of the '{@link ca.mcmaster.ssm.rl4mt.rl.PolicyEntry#getAction <em>Action</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Action</em>' reference.
	 * @see #getAction()
	 * @generated
	 */
	void setAction(Action value);

	/**
	 * Returns the value of the '<em><b>Theta</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Theta</em>' attribute.
	 * @see #setTheta(double)
	 * @see ca.mcmaster.ssm.rl4mt.rl.rlPackage#getPolicyEntry_Theta()
	 * @model
	 * @generated
	 */
	double getTheta();

	/**
	 * Sets the value of the '{@link ca.mcmaster.ssm.rl4mt.rl.PolicyEntry#getTheta <em>Theta</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Theta</em>' attribute.
	 * @see #getTheta()
	 * @generated
	 */
	void setTheta(double value);

} // PolicyEntry

/**
 */
package ca.mcmaster.ssm.rl4mt.rl;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Agent</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link ca.mcmaster.ssm.rl4mt.rl.Agent#getPolicy <em>Policy</em>}</li>
 *   <li>{@link ca.mcmaster.ssm.rl4mt.rl.Agent#getCurrentState <em>Current State</em>}</li>
 *   <li>{@link ca.mcmaster.ssm.rl4mt.rl.Agent#getActions <em>Actions</em>}</li>
 * </ul>
 *
 * @see ca.mcmaster.ssm.rl4mt.rl.rlPackage#getAgent()
 * @model abstract="true"
 * @generated
 */
public interface Agent extends EObject {
	/**
	 * Returns the value of the '<em><b>Policy</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Policy</em>' containment reference.
	 * @see #setPolicy(Policy)
	 * @see ca.mcmaster.ssm.rl4mt.rl.rlPackage#getAgent_Policy()
	 * @model containment="true" required="true"
	 * @generated
	 */
	Policy getPolicy();

	/**
	 * Sets the value of the '{@link ca.mcmaster.ssm.rl4mt.rl.Agent#getPolicy <em>Policy</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Policy</em>' containment reference.
	 * @see #getPolicy()
	 * @generated
	 */
	void setPolicy(Policy value);

	/**
	 * Returns the value of the '<em><b>Current State</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Current State</em>' reference.
	 * @see #setCurrentState(State)
	 * @see ca.mcmaster.ssm.rl4mt.rl.rlPackage#getAgent_CurrentState()
	 * @model required="true"
	 * @generated
	 */
	State getCurrentState();

	/**
	 * Sets the value of the '{@link ca.mcmaster.ssm.rl4mt.rl.Agent#getCurrentState <em>Current State</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Current State</em>' reference.
	 * @see #getCurrentState()
	 * @generated
	 */
	void setCurrentState(State value);

	/**
	 * Returns the value of the '<em><b>Actions</b></em>' containment reference list.
	 * The list contents are of type {@link ca.mcmaster.ssm.rl4mt.rl.Action}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Actions</em>' containment reference list.
	 * @see ca.mcmaster.ssm.rl4mt.rl.rlPackage#getAgent_Actions()
	 * @model containment="true"
	 * @generated
	 */
	EList<Action> getActions();

} // Agent

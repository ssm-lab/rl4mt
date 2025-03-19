/**
 */
package ca.mcmaster.ssm.rl4mt.rl;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Environment</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link ca.mcmaster.ssm.rl4mt.rl.Environment#getAgent <em>Agent</em>}</li>
 *   <li>{@link ca.mcmaster.ssm.rl4mt.rl.Environment#getStates <em>States</em>}</li>
 * </ul>
 *
 * @see ca.mcmaster.ssm.rl4mt.rl.rlPackage#getEnvironment()
 * @model abstract="true"
 * @generated
 */
public interface Environment extends EObject {
	/**
	 * Returns the value of the '<em><b>Agent</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Agent</em>' containment reference.
	 * @see #setAgent(Agent)
	 * @see ca.mcmaster.ssm.rl4mt.rl.rlPackage#getEnvironment_Agent()
	 * @model containment="true"
	 * @generated
	 */
	Agent getAgent();

	/**
	 * Sets the value of the '{@link ca.mcmaster.ssm.rl4mt.rl.Environment#getAgent <em>Agent</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Agent</em>' containment reference.
	 * @see #getAgent()
	 * @generated
	 */
	void setAgent(Agent value);

	/**
	 * Returns the value of the '<em><b>States</b></em>' containment reference list.
	 * The list contents are of type {@link ca.mcmaster.ssm.rl4mt.rl.State}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>States</em>' containment reference list.
	 * @see ca.mcmaster.ssm.rl4mt.rl.rlPackage#getEnvironment_States()
	 * @model containment="true"
	 * @generated
	 */
	EList<State> getStates();

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model required="true" actionRequired="true" currentStateRequired="true"
	 * @generated
	 */
	State step(Action action, State currentState);

} // Environment

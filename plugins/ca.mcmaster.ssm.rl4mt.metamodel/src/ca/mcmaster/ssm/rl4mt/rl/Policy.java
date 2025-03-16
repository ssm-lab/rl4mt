/**
 */
package ca.mcmaster.ssm.rl4mt.rl;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Policy</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link ca.mcmaster.ssm.rl4mt.rl.Policy#getEntry <em>Entry</em>}</li>
 * </ul>
 *
 * @see ca.mcmaster.ssm.rl4mt.rl.rlPackage#getPolicy()
 * @model abstract="true"
 * @generated
 */
public interface Policy extends EObject {
	/**
	 * Returns the value of the '<em><b>Entry</b></em>' containment reference list.
	 * The list contents are of type {@link ca.mcmaster.ssm.rl4mt.rl.PolicyEntry}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Entry</em>' containment reference list.
	 * @see ca.mcmaster.ssm.rl4mt.rl.rlPackage#getPolicy_Entry()
	 * @model containment="true" required="true"
	 * @generated
	 */
	EList<PolicyEntry> getEntry();

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model actionsMany="true" statesMany="true"
	 * @generated
	 */
	void initializePolicy(EList<Action> actions, EList<State> states);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model required="true" currentStateRequired="true"
	 * @generated
	 */
	Action chooseAction(State currentState);

} // Policy

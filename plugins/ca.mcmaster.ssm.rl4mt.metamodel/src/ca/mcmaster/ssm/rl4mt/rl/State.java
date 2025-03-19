/**
 */
package ca.mcmaster.ssm.rl4mt.rl;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>State</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link ca.mcmaster.ssm.rl4mt.rl.State#getReward <em>Reward</em>}</li>
 *   <li>{@link ca.mcmaster.ssm.rl4mt.rl.State#isTerminating <em>Terminating</em>}</li>
 * </ul>
 *
 * @see ca.mcmaster.ssm.rl4mt.rl.rlPackage#getState()
 * @model abstract="true"
 * @generated
 */
public interface State extends EObject {
	/**
	 * Returns the value of the '<em><b>Reward</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Reward</em>' attribute.
	 * @see #setReward(double)
	 * @see ca.mcmaster.ssm.rl4mt.rl.rlPackage#getState_Reward()
	 * @model required="true"
	 * @generated
	 */
	double getReward();

	/**
	 * Sets the value of the '{@link ca.mcmaster.ssm.rl4mt.rl.State#getReward <em>Reward</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Reward</em>' attribute.
	 * @see #getReward()
	 * @generated
	 */
	void setReward(double value);

	/**
	 * Returns the value of the '<em><b>Terminating</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Terminating</em>' attribute.
	 * @see #setTerminating(boolean)
	 * @see ca.mcmaster.ssm.rl4mt.rl.rlPackage#getState_Terminating()
	 * @model required="true"
	 * @generated
	 */
	boolean isTerminating();

	/**
	 * Sets the value of the '{@link ca.mcmaster.ssm.rl4mt.rl.State#isTerminating <em>Terminating</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Terminating</em>' attribute.
	 * @see #isTerminating()
	 * @generated
	 */
	void setTerminating(boolean value);

} // State

/**
 */
package ca.mcmaster.ssm.rl4mt.rl;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EOperation;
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
 * @see ca.mcmaster.ssm.rl4mt.rl.rlFactory
 * @model kind="package"
 * @generated
 */
public interface rlPackage extends EPackage {
	/**
	 * The package name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNAME = "rl";

	/**
	 * The package namespace URI.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_URI = "https://mcmaster.ca/rl4mt/metamodel";

	/**
	 * The package namespace name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_PREFIX = "ca.mcmaster.ssm.rl4mt.metamodel";

	/**
	 * The singleton instance of the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	rlPackage eINSTANCE = ca.mcmaster.ssm.rl4mt.rl.impl.rlPackageImpl.init();

	/**
	 * The meta object id for the '{@link ca.mcmaster.ssm.rl4mt.rl.impl.EnvironmentImpl <em>Environment</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see ca.mcmaster.ssm.rl4mt.rl.impl.EnvironmentImpl
	 * @see ca.mcmaster.ssm.rl4mt.rl.impl.rlPackageImpl#getEnvironment()
	 * @generated
	 */
	int ENVIRONMENT = 0;

	/**
	 * The feature id for the '<em><b>Agent</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ENVIRONMENT__AGENT = 0;

	/**
	 * The feature id for the '<em><b>States</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ENVIRONMENT__STATES = 1;

	/**
	 * The number of structural features of the '<em>Environment</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ENVIRONMENT_FEATURE_COUNT = 2;

	/**
	 * The operation id for the '<em>Step</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ENVIRONMENT___STEP__ACTION_STATE = 0;

	/**
	 * The number of operations of the '<em>Environment</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ENVIRONMENT_OPERATION_COUNT = 1;

	/**
	 * The meta object id for the '{@link ca.mcmaster.ssm.rl4mt.rl.impl.StateImpl <em>State</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see ca.mcmaster.ssm.rl4mt.rl.impl.StateImpl
	 * @see ca.mcmaster.ssm.rl4mt.rl.impl.rlPackageImpl#getState()
	 * @generated
	 */
	int STATE = 1;

	/**
	 * The feature id for the '<em><b>Reward</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STATE__REWARD = 0;

	/**
	 * The feature id for the '<em><b>Terminating</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STATE__TERMINATING = 1;

	/**
	 * The number of structural features of the '<em>State</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STATE_FEATURE_COUNT = 2;

	/**
	 * The number of operations of the '<em>State</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STATE_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link ca.mcmaster.ssm.rl4mt.rl.impl.ActionImpl <em>Action</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see ca.mcmaster.ssm.rl4mt.rl.impl.ActionImpl
	 * @see ca.mcmaster.ssm.rl4mt.rl.impl.rlPackageImpl#getAction()
	 * @generated
	 */
	int ACTION = 2;

	/**
	 * The number of structural features of the '<em>Action</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACTION_FEATURE_COUNT = 0;

	/**
	 * The operation id for the '<em>Execute</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACTION___EXECUTE__AGENT = 0;

	/**
	 * The operation id for the '<em>Enabled</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACTION___ENABLED = 1;

	/**
	 * The number of operations of the '<em>Action</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ACTION_OPERATION_COUNT = 2;

	/**
	 * The meta object id for the '{@link ca.mcmaster.ssm.rl4mt.rl.impl.AgentImpl <em>Agent</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see ca.mcmaster.ssm.rl4mt.rl.impl.AgentImpl
	 * @see ca.mcmaster.ssm.rl4mt.rl.impl.rlPackageImpl#getAgent()
	 * @generated
	 */
	int AGENT = 3;

	/**
	 * The feature id for the '<em><b>Policy</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AGENT__POLICY = 0;

	/**
	 * The feature id for the '<em><b>Current State</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AGENT__CURRENT_STATE = 1;

	/**
	 * The feature id for the '<em><b>Actions</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AGENT__ACTIONS = 2;

	/**
	 * The number of structural features of the '<em>Agent</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AGENT_FEATURE_COUNT = 3;

	/**
	 * The number of operations of the '<em>Agent</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AGENT_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link ca.mcmaster.ssm.rl4mt.rl.impl.PolicyImpl <em>Policy</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see ca.mcmaster.ssm.rl4mt.rl.impl.PolicyImpl
	 * @see ca.mcmaster.ssm.rl4mt.rl.impl.rlPackageImpl#getPolicy()
	 * @generated
	 */
	int POLICY = 4;

	/**
	 * The feature id for the '<em><b>Entries</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int POLICY__ENTRIES = 0;

	/**
	 * The number of structural features of the '<em>Policy</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int POLICY_FEATURE_COUNT = 1;

	/**
	 * The operation id for the '<em>Initialize Policy</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int POLICY___INITIALIZE_POLICY__ELIST_ELIST = 0;

	/**
	 * The operation id for the '<em>Choose Action</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int POLICY___CHOOSE_ACTION__STATE = 1;

	/**
	 * The number of operations of the '<em>Policy</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int POLICY_OPERATION_COUNT = 2;

	/**
	 * The meta object id for the '{@link ca.mcmaster.ssm.rl4mt.rl.impl.PolicyEntryImpl <em>Policy Entry</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see ca.mcmaster.ssm.rl4mt.rl.impl.PolicyEntryImpl
	 * @see ca.mcmaster.ssm.rl4mt.rl.impl.rlPackageImpl#getPolicyEntry()
	 * @generated
	 */
	int POLICY_ENTRY = 5;

	/**
	 * The feature id for the '<em><b>State</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int POLICY_ENTRY__STATE = 0;

	/**
	 * The feature id for the '<em><b>Action</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int POLICY_ENTRY__ACTION = 1;

	/**
	 * The feature id for the '<em><b>Theta</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int POLICY_ENTRY__THETA = 2;

	/**
	 * The number of structural features of the '<em>Policy Entry</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int POLICY_ENTRY_FEATURE_COUNT = 3;

	/**
	 * The number of operations of the '<em>Policy Entry</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int POLICY_ENTRY_OPERATION_COUNT = 0;


	/**
	 * Returns the meta object for class '{@link ca.mcmaster.ssm.rl4mt.rl.Environment <em>Environment</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Environment</em>'.
	 * @see ca.mcmaster.ssm.rl4mt.rl.Environment
	 * @generated
	 */
	EClass getEnvironment();

	/**
	 * Returns the meta object for the containment reference '{@link ca.mcmaster.ssm.rl4mt.rl.Environment#getAgent <em>Agent</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Agent</em>'.
	 * @see ca.mcmaster.ssm.rl4mt.rl.Environment#getAgent()
	 * @see #getEnvironment()
	 * @generated
	 */
	EReference getEnvironment_Agent();

	/**
	 * Returns the meta object for the containment reference list '{@link ca.mcmaster.ssm.rl4mt.rl.Environment#getStates <em>States</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>States</em>'.
	 * @see ca.mcmaster.ssm.rl4mt.rl.Environment#getStates()
	 * @see #getEnvironment()
	 * @generated
	 */
	EReference getEnvironment_States();

	/**
	 * Returns the meta object for the '{@link ca.mcmaster.ssm.rl4mt.rl.Environment#step(ca.mcmaster.ssm.rl4mt.rl.Action, ca.mcmaster.ssm.rl4mt.rl.State) <em>Step</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Step</em>' operation.
	 * @see ca.mcmaster.ssm.rl4mt.rl.Environment#step(ca.mcmaster.ssm.rl4mt.rl.Action, ca.mcmaster.ssm.rl4mt.rl.State)
	 * @generated
	 */
	EOperation getEnvironment__Step__Action_State();

	/**
	 * Returns the meta object for class '{@link ca.mcmaster.ssm.rl4mt.rl.State <em>State</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>State</em>'.
	 * @see ca.mcmaster.ssm.rl4mt.rl.State
	 * @generated
	 */
	EClass getState();

	/**
	 * Returns the meta object for the attribute '{@link ca.mcmaster.ssm.rl4mt.rl.State#getReward <em>Reward</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Reward</em>'.
	 * @see ca.mcmaster.ssm.rl4mt.rl.State#getReward()
	 * @see #getState()
	 * @generated
	 */
	EAttribute getState_Reward();

	/**
	 * Returns the meta object for the attribute '{@link ca.mcmaster.ssm.rl4mt.rl.State#isTerminating <em>Terminating</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Terminating</em>'.
	 * @see ca.mcmaster.ssm.rl4mt.rl.State#isTerminating()
	 * @see #getState()
	 * @generated
	 */
	EAttribute getState_Terminating();

	/**
	 * Returns the meta object for class '{@link ca.mcmaster.ssm.rl4mt.rl.Action <em>Action</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Action</em>'.
	 * @see ca.mcmaster.ssm.rl4mt.rl.Action
	 * @generated
	 */
	EClass getAction();

	/**
	 * Returns the meta object for the '{@link ca.mcmaster.ssm.rl4mt.rl.Action#execute(ca.mcmaster.ssm.rl4mt.rl.Agent) <em>Execute</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Execute</em>' operation.
	 * @see ca.mcmaster.ssm.rl4mt.rl.Action#execute(ca.mcmaster.ssm.rl4mt.rl.Agent)
	 * @generated
	 */
	EOperation getAction__Execute__Agent();

	/**
	 * Returns the meta object for the '{@link ca.mcmaster.ssm.rl4mt.rl.Action#enabled() <em>Enabled</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Enabled</em>' operation.
	 * @see ca.mcmaster.ssm.rl4mt.rl.Action#enabled()
	 * @generated
	 */
	EOperation getAction__Enabled();

	/**
	 * Returns the meta object for class '{@link ca.mcmaster.ssm.rl4mt.rl.Agent <em>Agent</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Agent</em>'.
	 * @see ca.mcmaster.ssm.rl4mt.rl.Agent
	 * @generated
	 */
	EClass getAgent();

	/**
	 * Returns the meta object for the containment reference '{@link ca.mcmaster.ssm.rl4mt.rl.Agent#getPolicy <em>Policy</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Policy</em>'.
	 * @see ca.mcmaster.ssm.rl4mt.rl.Agent#getPolicy()
	 * @see #getAgent()
	 * @generated
	 */
	EReference getAgent_Policy();

	/**
	 * Returns the meta object for the reference '{@link ca.mcmaster.ssm.rl4mt.rl.Agent#getCurrentState <em>Current State</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Current State</em>'.
	 * @see ca.mcmaster.ssm.rl4mt.rl.Agent#getCurrentState()
	 * @see #getAgent()
	 * @generated
	 */
	EReference getAgent_CurrentState();

	/**
	 * Returns the meta object for the containment reference list '{@link ca.mcmaster.ssm.rl4mt.rl.Agent#getActions <em>Actions</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Actions</em>'.
	 * @see ca.mcmaster.ssm.rl4mt.rl.Agent#getActions()
	 * @see #getAgent()
	 * @generated
	 */
	EReference getAgent_Actions();

	/**
	 * Returns the meta object for class '{@link ca.mcmaster.ssm.rl4mt.rl.Policy <em>Policy</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Policy</em>'.
	 * @see ca.mcmaster.ssm.rl4mt.rl.Policy
	 * @generated
	 */
	EClass getPolicy();

	/**
	 * Returns the meta object for the containment reference list '{@link ca.mcmaster.ssm.rl4mt.rl.Policy#getEntries <em>Entries</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Entries</em>'.
	 * @see ca.mcmaster.ssm.rl4mt.rl.Policy#getEntries()
	 * @see #getPolicy()
	 * @generated
	 */
	EReference getPolicy_Entries();

	/**
	 * Returns the meta object for the '{@link ca.mcmaster.ssm.rl4mt.rl.Policy#initializePolicy(org.eclipse.emf.common.util.EList, org.eclipse.emf.common.util.EList) <em>Initialize Policy</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Initialize Policy</em>' operation.
	 * @see ca.mcmaster.ssm.rl4mt.rl.Policy#initializePolicy(org.eclipse.emf.common.util.EList, org.eclipse.emf.common.util.EList)
	 * @generated
	 */
	EOperation getPolicy__InitializePolicy__EList_EList();

	/**
	 * Returns the meta object for the '{@link ca.mcmaster.ssm.rl4mt.rl.Policy#chooseAction(ca.mcmaster.ssm.rl4mt.rl.State) <em>Choose Action</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Choose Action</em>' operation.
	 * @see ca.mcmaster.ssm.rl4mt.rl.Policy#chooseAction(ca.mcmaster.ssm.rl4mt.rl.State)
	 * @generated
	 */
	EOperation getPolicy__ChooseAction__State();

	/**
	 * Returns the meta object for class '{@link ca.mcmaster.ssm.rl4mt.rl.PolicyEntry <em>Policy Entry</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Policy Entry</em>'.
	 * @see ca.mcmaster.ssm.rl4mt.rl.PolicyEntry
	 * @generated
	 */
	EClass getPolicyEntry();

	/**
	 * Returns the meta object for the reference '{@link ca.mcmaster.ssm.rl4mt.rl.PolicyEntry#getState <em>State</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>State</em>'.
	 * @see ca.mcmaster.ssm.rl4mt.rl.PolicyEntry#getState()
	 * @see #getPolicyEntry()
	 * @generated
	 */
	EReference getPolicyEntry_State();

	/**
	 * Returns the meta object for the reference '{@link ca.mcmaster.ssm.rl4mt.rl.PolicyEntry#getAction <em>Action</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Action</em>'.
	 * @see ca.mcmaster.ssm.rl4mt.rl.PolicyEntry#getAction()
	 * @see #getPolicyEntry()
	 * @generated
	 */
	EReference getPolicyEntry_Action();

	/**
	 * Returns the meta object for the attribute '{@link ca.mcmaster.ssm.rl4mt.rl.PolicyEntry#getTheta <em>Theta</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Theta</em>'.
	 * @see ca.mcmaster.ssm.rl4mt.rl.PolicyEntry#getTheta()
	 * @see #getPolicyEntry()
	 * @generated
	 */
	EAttribute getPolicyEntry_Theta();

	/**
	 * Returns the factory that creates the instances of the model.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the factory that creates the instances of the model.
	 * @generated
	 */
	rlFactory getrlFactory();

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
		 * The meta object literal for the '{@link ca.mcmaster.ssm.rl4mt.rl.impl.EnvironmentImpl <em>Environment</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see ca.mcmaster.ssm.rl4mt.rl.impl.EnvironmentImpl
		 * @see ca.mcmaster.ssm.rl4mt.rl.impl.rlPackageImpl#getEnvironment()
		 * @generated
		 */
		EClass ENVIRONMENT = eINSTANCE.getEnvironment();

		/**
		 * The meta object literal for the '<em><b>Agent</b></em>' containment reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference ENVIRONMENT__AGENT = eINSTANCE.getEnvironment_Agent();

		/**
		 * The meta object literal for the '<em><b>States</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference ENVIRONMENT__STATES = eINSTANCE.getEnvironment_States();

		/**
		 * The meta object literal for the '<em><b>Step</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation ENVIRONMENT___STEP__ACTION_STATE = eINSTANCE.getEnvironment__Step__Action_State();

		/**
		 * The meta object literal for the '{@link ca.mcmaster.ssm.rl4mt.rl.impl.StateImpl <em>State</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see ca.mcmaster.ssm.rl4mt.rl.impl.StateImpl
		 * @see ca.mcmaster.ssm.rl4mt.rl.impl.rlPackageImpl#getState()
		 * @generated
		 */
		EClass STATE = eINSTANCE.getState();

		/**
		 * The meta object literal for the '<em><b>Reward</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute STATE__REWARD = eINSTANCE.getState_Reward();

		/**
		 * The meta object literal for the '<em><b>Terminating</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute STATE__TERMINATING = eINSTANCE.getState_Terminating();

		/**
		 * The meta object literal for the '{@link ca.mcmaster.ssm.rl4mt.rl.impl.ActionImpl <em>Action</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see ca.mcmaster.ssm.rl4mt.rl.impl.ActionImpl
		 * @see ca.mcmaster.ssm.rl4mt.rl.impl.rlPackageImpl#getAction()
		 * @generated
		 */
		EClass ACTION = eINSTANCE.getAction();

		/**
		 * The meta object literal for the '<em><b>Execute</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation ACTION___EXECUTE__AGENT = eINSTANCE.getAction__Execute__Agent();

		/**
		 * The meta object literal for the '<em><b>Enabled</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation ACTION___ENABLED = eINSTANCE.getAction__Enabled();

		/**
		 * The meta object literal for the '{@link ca.mcmaster.ssm.rl4mt.rl.impl.AgentImpl <em>Agent</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see ca.mcmaster.ssm.rl4mt.rl.impl.AgentImpl
		 * @see ca.mcmaster.ssm.rl4mt.rl.impl.rlPackageImpl#getAgent()
		 * @generated
		 */
		EClass AGENT = eINSTANCE.getAgent();

		/**
		 * The meta object literal for the '<em><b>Policy</b></em>' containment reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference AGENT__POLICY = eINSTANCE.getAgent_Policy();

		/**
		 * The meta object literal for the '<em><b>Current State</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference AGENT__CURRENT_STATE = eINSTANCE.getAgent_CurrentState();

		/**
		 * The meta object literal for the '<em><b>Actions</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference AGENT__ACTIONS = eINSTANCE.getAgent_Actions();

		/**
		 * The meta object literal for the '{@link ca.mcmaster.ssm.rl4mt.rl.impl.PolicyImpl <em>Policy</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see ca.mcmaster.ssm.rl4mt.rl.impl.PolicyImpl
		 * @see ca.mcmaster.ssm.rl4mt.rl.impl.rlPackageImpl#getPolicy()
		 * @generated
		 */
		EClass POLICY = eINSTANCE.getPolicy();

		/**
		 * The meta object literal for the '<em><b>Entries</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference POLICY__ENTRIES = eINSTANCE.getPolicy_Entries();

		/**
		 * The meta object literal for the '<em><b>Initialize Policy</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation POLICY___INITIALIZE_POLICY__ELIST_ELIST = eINSTANCE.getPolicy__InitializePolicy__EList_EList();

		/**
		 * The meta object literal for the '<em><b>Choose Action</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation POLICY___CHOOSE_ACTION__STATE = eINSTANCE.getPolicy__ChooseAction__State();

		/**
		 * The meta object literal for the '{@link ca.mcmaster.ssm.rl4mt.rl.impl.PolicyEntryImpl <em>Policy Entry</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see ca.mcmaster.ssm.rl4mt.rl.impl.PolicyEntryImpl
		 * @see ca.mcmaster.ssm.rl4mt.rl.impl.rlPackageImpl#getPolicyEntry()
		 * @generated
		 */
		EClass POLICY_ENTRY = eINSTANCE.getPolicyEntry();

		/**
		 * The meta object literal for the '<em><b>State</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference POLICY_ENTRY__STATE = eINSTANCE.getPolicyEntry_State();

		/**
		 * The meta object literal for the '<em><b>Action</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference POLICY_ENTRY__ACTION = eINSTANCE.getPolicyEntry_Action();

		/**
		 * The meta object literal for the '<em><b>Theta</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute POLICY_ENTRY__THETA = eINSTANCE.getPolicyEntry_Theta();

	}

} //rlPackage

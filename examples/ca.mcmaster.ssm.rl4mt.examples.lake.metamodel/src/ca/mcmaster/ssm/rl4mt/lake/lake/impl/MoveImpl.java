/**
 */
package ca.mcmaster.ssm.rl4mt.lake.lake.impl;

import ca.mcmaster.ssm.rl4mt.lake.lake.LakePackage;
import ca.mcmaster.ssm.rl4mt.lake.lake.Move;

import ca.mcmaster.ssm.rl4mt.rl.impl.ActionImpl;

import org.eclipse.emf.ecore.EClass;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Move</b></em>'.
 * <!-- end-user-doc -->
 *
 * @generated
 */
public abstract class MoveImpl extends ActionImpl implements Move {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected MoveImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return LakePackage.Literals.MOVE;
	}

} //MoveImpl

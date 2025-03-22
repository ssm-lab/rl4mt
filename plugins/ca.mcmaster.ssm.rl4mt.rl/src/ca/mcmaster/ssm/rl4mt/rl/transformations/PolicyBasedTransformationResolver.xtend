package ca.mcmaster.ssm.rl4mt.rl.transformations

import org.eclipse.viatra.transformation.evm.api.resolver.ConflictResolver

class PolicyBasedTransformationResolver implements ConflictResolver {

	override createConflictSet() {
		return new PolicyBasedConflictSet(this);
	}

}

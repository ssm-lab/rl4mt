package ca.mcmaster.ssm.rl4mt.rl.transformations

import java.util.Collections
import java.util.HashSet
import java.util.Set
import org.eclipse.viatra.transformation.evm.api.Activation
import org.eclipse.viatra.transformation.evm.api.resolver.ChangeableConflictSet

class PolicyBasedConflictSet implements ChangeableConflictSet {

	protected Set<Activation<?>> container = new HashSet<Activation<?>>();
	val PolicyBasedTransformationResolver resolver

	new(PolicyBasedTransformationResolver resolver) {
		this.resolver = resolver;
	}

	override addActivation(Activation<?> activation) {
		return container.add(activation);
	}

	override removeActivation(Activation<?> activation) {
		return container.remove(activation);
	}

	override getConflictResolver() {
		return this.resolver
	}

	override getConflictingActivations() {
		return Collections.unmodifiableSet(new HashSet(container));
	}

	override getNextActivation() {
		val nextActivation = container.head // TODO: call to the policy
		container.clear
		return nextActivation
	}

	override getNextActivations() {
		return Collections.unmodifiableSet(new HashSet(container));
	}

}

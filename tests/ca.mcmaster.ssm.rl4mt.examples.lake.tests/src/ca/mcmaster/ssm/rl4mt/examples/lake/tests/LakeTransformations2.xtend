package ca.mcmaster.ssm.rl4mt.examples.lake.tests

import org.apache.log4j.Level
import org.apache.log4j.Logger
import org.eclipse.emf.ecore.resource.Resource
import org.eclipse.viatra.query.runtime.api.ViatraQueryEngine
import org.eclipse.viatra.query.runtime.emf.EMFScope
import org.eclipse.viatra.transformation.runtime.emf.modelmanipulation.IModelManipulations
import org.eclipse.viatra.transformation.runtime.emf.modelmanipulation.SimpleModelManipulations
import org.eclipse.viatra.transformation.runtime.emf.rules.EventDrivenTransformationRuleGroup
import org.eclipse.viatra.transformation.runtime.emf.rules.eventdriven.EventDrivenTransformationRuleFactory
import org.eclipse.viatra.transformation.runtime.emf.transformation.eventdriven.EventDrivenTransformation
import queries.LakeQueries

class LakeTransformations2 {
	extension Logger logger = Logger.getLogger(LakeTransformations2)

	extension EventDrivenTransformationRuleFactory ruleFactory = new EventDrivenTransformationRuleFactory
	extension IModelManipulations manipulation
	extension LakeQueries lakeQueries = LakeQueries::instance

	new(Resource resource) {
		Logger.getRootLogger().setLevel(Level.DEBUG);

		val scope = new EMFScope(resource)
		val engine = ViatraQueryEngine.on(scope)

		this.manipulation = new SimpleModelManipulations(engine)

		debug('''Initialize event-driven transformations''')
		EventDrivenTransformation.forEngine(engine).addRules(rules).build
		debug('''Successfully initialized event-driven transformations''')
	}

	def getRules() {
		new EventDrivenTransformationRuleGroup(
			agentIsDeadRule,
			agentFoundGoalRule
		)
	}

	val agentIsDeadRule = createRule.name("AgentIsDeadRule").precondition(agentIsDead).action [
		println('''Agent is dead! And this is printed in a model transformation.''')
	].build

	val agentFoundGoalRule = createRule.name("AgentFoundGoalRule").precondition(agentFoundGoal).action [
		println('''Agent found goal! And this is printed in a model transformation.''')
	].build
}

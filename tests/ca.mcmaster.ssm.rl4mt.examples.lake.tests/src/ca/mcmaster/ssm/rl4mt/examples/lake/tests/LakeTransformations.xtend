package ca.mcmaster.ssm.rl4mt.examples.lake.tests

import org.apache.log4j.Level
import org.apache.log4j.Logger
import org.eclipse.emf.ecore.resource.Resource
import org.eclipse.viatra.query.runtime.api.ViatraQueryEngine
import org.eclipse.viatra.query.runtime.emf.EMFScope
import org.eclipse.viatra.transformation.evm.specific.Lifecycles
import org.eclipse.viatra.transformation.evm.specific.crud.CRUDActivationStateEnum
import org.eclipse.viatra.transformation.runtime.emf.modelmanipulation.IModelManipulations
import org.eclipse.viatra.transformation.runtime.emf.modelmanipulation.SimpleModelManipulations
import org.eclipse.viatra.transformation.runtime.emf.rules.eventdriven.EventDrivenTransformationRule
import org.eclipse.viatra.transformation.runtime.emf.rules.eventdriven.EventDrivenTransformationRuleFactory
import org.eclipse.viatra.transformation.runtime.emf.transformation.eventdriven.EventDrivenTransformation
import queries.AgentIsDead
import queries.AgentFoundGoal
import org.eclipse.viatra.transformation.runtime.emf.rules.EventDrivenTransformationRuleGroup

@Deprecated
class LakeTransformations {
	extension Logger logger = Logger.getLogger(LakeTransformations)

	/* Transformation-related extensions */
	extension EventDrivenTransformation transformation

	/* Transformation rule-related extensions */
	extension EventDrivenTransformationRuleFactory = new EventDrivenTransformationRuleFactory
	extension IModelManipulations manipulation

	protected ViatraQueryEngine engine
	protected Resource resource
	protected EventDrivenTransformationRule<AgentIsDead.Match, AgentIsDead.Matcher> agentIsDeadRule
	protected EventDrivenTransformationRule<AgentFoundGoal.Match, AgentFoundGoal.Matcher> agentFoundGoalRule

	new(Resource resource) {
		Logger.getRootLogger().setLevel(Level.DEBUG);
		info("Calling constructor on LakeTransformations.xtend")
		this.resource = resource
		// Create EMF scope and EMF IncQuery engine based on the resource
		val scope = new EMFScope(resource)
		engine = ViatraQueryEngine.on(scope);

		info("Preparing transformation rules.")
		createTransformations
		info('''Prepared transformation rules''')
	}

	public def execute() {
		debug('''Executing transformation on:«resource.URI»''')
		transformation.executionSchema.startUnscheduledExecution
	}
	
	def getRules() {
		new EventDrivenTransformationRuleGroup(
			agentIsDeadRule,
			agentFoundGoalRule
		)
	}

	private def createTransformations() {
		// Initialize model manipulation API
		this.manipulation = new SimpleModelManipulations(engine)
		// Initialize event-driven transformation
		debug('''Initialize event-driven transformation''')
		getAgentIsDeadRule()
		getAgentFoundGoalRule()
		val engine = EventDrivenTransformation.forEngine(engine)
		
		//val trafo1 = engine.addRule(agentIsDeadRule)
		//transformation = trafo1.build
		
		//val trafo2 = engine.addRule(agentFoundGoalRule)
		//transformation = trafo2.build
		
		engine.addRules(rules).build
		
		debug('''Successfully initialized event-driven transformation''')
	}

	private def getAgentIsDeadRule() {
		debug('''Preparing AgentIsDead Rule''')
		if (agentIsDeadRule == null) {
			agentIsDeadRule = createRule.name("AgentIsDeadRule").precondition(AgentIsDead.Matcher.querySpecification).action(
				CRUDActivationStateEnum.CREATED) [
				println('''Agent is dead. And this is printed in a model transformation.''')
			].action(CRUDActivationStateEnum.UPDATED) [
				// *** Actions related to match update ***
			].action(CRUDActivationStateEnum.DELETED) [
				// *** Actions related to match disappearance ***
			].addLifeCycle(Lifecycles.getDefault(true, true)).build
		}
		debug('''Prepared AgentIsDead Rule''')
		return agentIsDeadRule
	}
	
	
	private def getAgentFoundGoalRule() {
		debug('''Preparing AgentFoundGoal Rule''')
		if (agentFoundGoalRule == null) {
			agentFoundGoalRule = createRule.name("AgentFoundGoalRule").precondition(AgentFoundGoal.Matcher.querySpecification).action(
				CRUDActivationStateEnum.CREATED) [
				println('''Agent found goal. And this is printed in a model transformation.''')
			].action(CRUDActivationStateEnum.UPDATED) [
				// *** Actions related to match update ***
			].action(CRUDActivationStateEnum.DELETED) [
				// *** Actions related to match disappearance ***
			].addLifeCycle(Lifecycles.getDefault(true, true)).build
		}
		debug('''Prepared AgentFoundGoal Rule''')
		return agentFoundGoalRule
	}

	// Dispose model transformation
	def dispose() {
		if (transformation != null) {
			transformation.dispose
		}
		transformation = null
		return
	}
}

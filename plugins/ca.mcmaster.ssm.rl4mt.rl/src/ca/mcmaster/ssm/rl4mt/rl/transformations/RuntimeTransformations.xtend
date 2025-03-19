package ca.mcmaster.ssm.rl4mt.rl.transformations

import ca.mcmaster.ssm.rl4mt.rl.exploration.ExplorationStrategy
import ca.mcmaster.ssm.rl4mt.rl.queries.RuntimeQueries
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

class RuntimeTransformations {
	extension Logger logger = Logger.getLogger(RuntimeTransformations)

	extension EventDrivenTransformationRuleFactory ruleFactory = new EventDrivenTransformationRuleFactory
	extension IModelManipulations manipulation
	extension RuntimeQueries runtimeQueries = RuntimeQueries::instance

	extension ExplorationStrategy explorationStrategy

	new(Resource resource, ExplorationStrategy explorationStrategy) {
		Logger.getRootLogger().setLevel(Level.DEBUG);

		val scope = new EMFScope(resource)
		val engine = ViatraQueryEngine.on(scope)

		this.manipulation = new SimpleModelManipulations(engine)

		debug('''Initialize event-driven transformations''')
		EventDrivenTransformation.forEngine(engine).addRules(rules).build
		debug('''Successfully initialized event-driven transformations''')

		debug('''Initialize exploration strategy''')
		this.explorationStrategy = explorationStrategy
		debug('''Successfully initialized exploration strategy''')
	}

	def getRules() {
		new EventDrivenTransformationRuleGroup(
			agentInNonTerminatingStateRule,
			agentInTerminatingStateRule
		)
	}

	val agentInNonTerminatingStateRule = createRule(agentInNonTerminatingState).name("AgentInNonTerminatingStateRule").
		action [
			println('''Agent in non terminating state! Continuing exploration. And this is printed in a model transformation.''')
			val action = agent.chooseAction
			action.execute(agent)
		].build

	val agentInTerminatingStateRule = createRule(agentInTerminatingState).name("AgentInTerminatingStateRule").action [
		println('''Agent is terminated! Saving state trajectory data and starting a new episode. And this is printed in a model transformation.''')
	// TODO explorationStrategy.terminateAgent(agent) -- should come here and therefore, this is not a good name. Let's figure it out.
	].build
}

package ca.mcmaster.ssm.rl4mt.rl.transformations

import ca.mcmaster.ssm.rl4mt.rl.Action
import ca.mcmaster.ssm.rl4mt.rl.Agent
import ca.mcmaster.ssm.rl4mt.rl.Environment
import ca.mcmaster.ssm.rl4mt.rl.exploration.ExplorationStrategy
import ca.mcmaster.ssm.rl4mt.rl.queries.RuntimeQueries
import ca.mcmaster.ssm.rl4mt.rl.rlFactory
import java.util.ArrayList
import java.util.List
import org.apache.log4j.Logger
import org.eclipse.emf.ecore.resource.Resource
import org.eclipse.viatra.query.runtime.api.ViatraQueryEngine
import org.eclipse.viatra.query.runtime.emf.EMFScope
import org.eclipse.viatra.transformation.runtime.emf.modelmanipulation.IModelManipulations
import org.eclipse.viatra.transformation.runtime.emf.modelmanipulation.SimpleModelManipulations
import org.eclipse.viatra.transformation.runtime.emf.rules.EventDrivenTransformationRuleGroup
import org.eclipse.viatra.transformation.runtime.emf.rules.eventdriven.EventDrivenTransformationRule
import org.eclipse.viatra.transformation.runtime.emf.rules.eventdriven.EventDrivenTransformationRuleFactory
import org.eclipse.viatra.transformation.runtime.emf.transformation.eventdriven.EventDrivenTransformation

class RuntimeTransformations {
	extension Logger logger = Logger.getLogger(RuntimeTransformations)

	extension EventDrivenTransformationRuleFactory ruleFactory = new EventDrivenTransformationRuleFactory
	extension IModelManipulations manipulation
	extension RuntimeQueries runtimeQueries = RuntimeQueries::instance

	extension ExplorationStrategy explorationStrategy

	var ViatraQueryEngine engine

//	new(Resource resource, ExplorationStrategy explorationStrategy, List<Action> externalActions) {
//		this.externalActions = externalActions

	new(Resource resource, ExplorationStrategy explorationStrategy) {
		val scope = new EMFScope(resource)
		engine = ViatraQueryEngine.on(scope)

		this.manipulation = new SimpleModelManipulations(engine)

		debug('''Initialize event-driven transformations''')
		EventDrivenTransformation.forEngine(engine).addRules(rules).setConflictResolver(new PolicyBasedTransformationResolver)
		.build
		debug('''Successfully initialized event-driven transformations''')

		debug('''Initialize exploration strategy''')
		this.explorationStrategy = explorationStrategy
		debug('''Successfully initialized exploration strategy''')
	}

	def getRules() {
		val rules = new EventDrivenTransformationRuleGroup(
			agentInNonTerminatingStateRule,
			agentInTerminatingStateRule
		)
		
//		registerExternalActions()
//		rules.addAll(new EventDrivenTransformationRuleGroup(externalRules))

		return rules
	}

//	val List<Action> externalActions
//	val externalRules = new ArrayList<EventDrivenTransformationRule>
//
//	def void registerExternalActions() {
//		externalActions.forEach[it.registerExternalAction]
//	}
//
//	def registerExternalAction(Action action) {
//		val rule = createRule(agentInNonTerminatingState).name(action.class.canonicalName).action [
//			action.execute(agent)
//		].build
//		externalRules.add(rule)
//	}


	var currentSteps = 0

	val agentInNonTerminatingStateRule = createRule(agentInNonTerminatingState).name("AgentInNonTerminatingStateRule").
		action [
			if (MAX_STEPS > currentSteps) {
				currentSteps += 1
				debug('''Agent in non terminating state. Continuing exploration with step «currentSteps».''')
				val action = agent.chooseAction

				debug('''Executing action.''')
				val newState = action.execute(agent)
				debug('''Executed action.''')

				debug('''Preparing step data.''')
				val step = rlFactory.eINSTANCE.createStepTaken
				step.state = state
				step.action = action
				step.reward = newState.reward
				debug('''Prepared step data.''')
				debug('''Assigning step data to the agent's current state trajectory.''')
				agent.currentStateTrajectory.stepsTakenInEpisode.add(step)
				debug('''Step data assigned.''')
				debug('''Leaving this MT rule.''')
			} else {
				currentSteps = 0
				agent.termination
			}
		].build

	val agentInTerminatingStateRule = createRule(agentInTerminatingState).name("AgentInTerminatingStateRule").action [
		agent.termination
	].build

	def void termination(Agent agent) {
		debug('''Agent in terminating state. Saving state trajectory data.''')
		agent.saveStateTrajectoryData

		if (MAX_EPISODES >= currentEpisodeNumber) {
			debug('''Episode: «currentEpisodeNumber»''')
			debug('''========================================================
			
			''')

			debug('''Preparing next episode''')
			agent.prepareNextEpisode
			currentSteps = 0

			debug('''Current episode will be: «currentEpisodeNumber»''')
			val initState = (agent.eContainer as Environment).states.head
			agent.currentState = initState
		} else {
			serializeRewardData
			serializePolicyData(agent)
		}
	}
}

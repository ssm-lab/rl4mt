package ca.mcmaster.ssm.rl4mt.examples.lake.tests;

import java.util.Objects;
import java.util.function.Consumer;
import org.apache.log4j.Level;
import org.apache.log4j.Logger;
import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.viatra.query.runtime.api.ViatraQueryEngine;
import org.eclipse.viatra.query.runtime.emf.EMFScope;
import org.eclipse.viatra.transformation.evm.specific.Lifecycles;
import org.eclipse.viatra.transformation.evm.specific.crud.CRUDActivationStateEnum;
import org.eclipse.viatra.transformation.runtime.emf.modelmanipulation.IModelManipulations;
import org.eclipse.viatra.transformation.runtime.emf.modelmanipulation.SimpleModelManipulations;
import org.eclipse.viatra.transformation.runtime.emf.rules.EventDrivenTransformationRuleGroup;
import org.eclipse.viatra.transformation.runtime.emf.rules.eventdriven.EventDrivenTransformationRule;
import org.eclipse.viatra.transformation.runtime.emf.rules.eventdriven.EventDrivenTransformationRuleFactory;
import org.eclipse.viatra.transformation.runtime.emf.transformation.eventdriven.EventDrivenTransformation;
import org.eclipse.xtend2.lib.StringConcatenation;
import org.eclipse.xtext.xbase.lib.Extension;
import org.eclipse.xtext.xbase.lib.InputOutput;
import queries.AgentFoundGoal;
import queries.AgentIsDead;

@Deprecated
@SuppressWarnings("all")
public class LakeTransformations {
  @Extension
  private Logger logger = Logger.getLogger(LakeTransformations.class);

  /**
   * Transformation-related extensions
   */
  @Extension
  private EventDrivenTransformation transformation;

  /**
   * Transformation rule-related extensions
   */
  @Extension
  private EventDrivenTransformationRuleFactory _eventDrivenTransformationRuleFactory = new EventDrivenTransformationRuleFactory();

  @Extension
  private IModelManipulations manipulation;

  protected ViatraQueryEngine engine;

  protected Resource resource;

  protected EventDrivenTransformationRule<AgentIsDead.Match, AgentIsDead.Matcher> agentIsDeadRule;

  protected EventDrivenTransformationRule<AgentFoundGoal.Match, AgentFoundGoal.Matcher> agentFoundGoalRule;

  public LakeTransformations(final Resource resource) {
    Logger.getRootLogger().setLevel(Level.DEBUG);
    this.logger.info("Calling constructor on LakeTransformations.xtend");
    this.resource = resource;
    final EMFScope scope = new EMFScope(resource);
    this.engine = ViatraQueryEngine.on(scope);
    this.logger.info("Preparing transformation rules.");
    this.createTransformations();
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("Prepared transformation rules");
    this.logger.info(_builder);
  }

  public void execute() {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("Executing transformation on:");
    URI _uRI = this.resource.getURI();
    _builder.append(_uRI);
    this.logger.debug(_builder);
    this.transformation.getExecutionSchema().startUnscheduledExecution();
  }

  public EventDrivenTransformationRuleGroup getRules() {
    return new EventDrivenTransformationRuleGroup(
      this.agentIsDeadRule, 
      this.agentFoundGoalRule);
  }

  private void createTransformations() {
    SimpleModelManipulations _simpleModelManipulations = new SimpleModelManipulations(this.engine);
    this.manipulation = _simpleModelManipulations;
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("Initialize event-driven transformation");
    this.logger.debug(_builder);
    this.getAgentIsDeadRule();
    this.getAgentFoundGoalRule();
    final EventDrivenTransformation.EventDrivenTransformationBuilder engine = EventDrivenTransformation.forEngine(this.engine);
    engine.addRules(this.getRules()).build();
    StringConcatenation _builder_1 = new StringConcatenation();
    _builder_1.append("Successfully initialized event-driven transformation");
    this.logger.debug(_builder_1);
  }

  private EventDrivenTransformationRule<AgentIsDead.Match, AgentIsDead.Matcher> getAgentIsDeadRule() {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("Preparing AgentIsDead Rule");
    this.logger.debug(_builder);
    boolean _equals = Objects.equals(this.agentIsDeadRule, null);
    if (_equals) {
      final Consumer<AgentIsDead.Match> _function = (AgentIsDead.Match it) -> {
        StringConcatenation _builder_1 = new StringConcatenation();
        _builder_1.append("Agent is dead. And this is printed in a model transformation.");
        InputOutput.<String>println(_builder_1.toString());
      };
      final Consumer<AgentIsDead.Match> _function_1 = (AgentIsDead.Match it) -> {
      };
      final Consumer<AgentIsDead.Match> _function_2 = (AgentIsDead.Match it) -> {
      };
      this.agentIsDeadRule = this._eventDrivenTransformationRuleFactory.<AgentIsDead.Match, AgentIsDead.Matcher>createRule().name("AgentIsDeadRule").precondition(AgentIsDead.Matcher.querySpecification()).action(
        CRUDActivationStateEnum.CREATED, _function).action(CRUDActivationStateEnum.UPDATED, _function_1).action(CRUDActivationStateEnum.DELETED, _function_2).addLifeCycle(Lifecycles.getDefault(true, true)).build();
    }
    StringConcatenation _builder_1 = new StringConcatenation();
    _builder_1.append("Prepared AgentIsDead Rule");
    this.logger.debug(_builder_1);
    return this.agentIsDeadRule;
  }

  private EventDrivenTransformationRule<AgentFoundGoal.Match, AgentFoundGoal.Matcher> getAgentFoundGoalRule() {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("Preparing AgentFoundGoal Rule");
    this.logger.debug(_builder);
    boolean _equals = Objects.equals(this.agentFoundGoalRule, null);
    if (_equals) {
      final Consumer<AgentFoundGoal.Match> _function = (AgentFoundGoal.Match it) -> {
        StringConcatenation _builder_1 = new StringConcatenation();
        _builder_1.append("Agent found goal. And this is printed in a model transformation.");
        InputOutput.<String>println(_builder_1.toString());
      };
      final Consumer<AgentFoundGoal.Match> _function_1 = (AgentFoundGoal.Match it) -> {
      };
      final Consumer<AgentFoundGoal.Match> _function_2 = (AgentFoundGoal.Match it) -> {
      };
      this.agentFoundGoalRule = this._eventDrivenTransformationRuleFactory.<AgentFoundGoal.Match, AgentFoundGoal.Matcher>createRule().name("AgentFoundGoalRule").precondition(AgentFoundGoal.Matcher.querySpecification()).action(
        CRUDActivationStateEnum.CREATED, _function).action(CRUDActivationStateEnum.UPDATED, _function_1).action(CRUDActivationStateEnum.DELETED, _function_2).addLifeCycle(Lifecycles.getDefault(true, true)).build();
    }
    StringConcatenation _builder_1 = new StringConcatenation();
    _builder_1.append("Prepared AgentFoundGoal Rule");
    this.logger.debug(_builder_1);
    return this.agentFoundGoalRule;
  }

  public void dispose() {
    boolean _notEquals = (!Objects.equals(this.transformation, null));
    if (_notEquals) {
      this.transformation.dispose();
    }
    this.transformation = null;
    return;
  }
}

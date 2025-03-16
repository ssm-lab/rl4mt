package ca.mcmaster.ssm.rl4mt.examples.lake.tests;

import java.util.function.Consumer;
import org.apache.log4j.Level;
import org.apache.log4j.Logger;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.viatra.query.runtime.api.ViatraQueryEngine;
import org.eclipse.viatra.query.runtime.emf.EMFScope;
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
import queries.LakeQueries;

@SuppressWarnings("all")
public class LakeTransformations2 {
  @Extension
  private Logger logger = Logger.getLogger(LakeTransformations2.class);

  @Extension
  private EventDrivenTransformationRuleFactory ruleFactory = new EventDrivenTransformationRuleFactory();

  @Extension
  private IModelManipulations manipulation;

  @Extension
  private LakeQueries lakeQueries = LakeQueries.instance();

  public LakeTransformations2(final Resource resource) {
    Logger.getRootLogger().setLevel(Level.DEBUG);
    final EMFScope scope = new EMFScope(resource);
    final ViatraQueryEngine engine = ViatraQueryEngine.on(scope);
    SimpleModelManipulations _simpleModelManipulations = new SimpleModelManipulations(engine);
    this.manipulation = _simpleModelManipulations;
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("Initialize event-driven transformations");
    this.logger.debug(_builder);
    EventDrivenTransformation.forEngine(engine).addRules(this.getRules()).build();
    StringConcatenation _builder_1 = new StringConcatenation();
    _builder_1.append("Successfully initialized event-driven transformations");
    this.logger.debug(_builder_1);
  }

  public EventDrivenTransformationRuleGroup getRules() {
    return new EventDrivenTransformationRuleGroup(
      this.agentIsDeadRule, 
      this.agentFoundGoalRule);
  }

  private final EventDrivenTransformationRule<AgentIsDead.Match, AgentIsDead.Matcher> agentIsDeadRule = this.ruleFactory.<AgentIsDead.Match, AgentIsDead.Matcher>createRule().name("AgentIsDeadRule").precondition(this.lakeQueries.getAgentIsDead()).action(((Consumer<AgentIsDead.Match>) (AgentIsDead.Match it) -> {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("Agent is dead! And this is printed in a model transformation.");
    InputOutput.<String>println(_builder.toString());
  })).build();

  private final EventDrivenTransformationRule<AgentFoundGoal.Match, AgentFoundGoal.Matcher> agentFoundGoalRule = this.ruleFactory.<AgentFoundGoal.Match, AgentFoundGoal.Matcher>createRule().name("AgentFoundGoalRule").precondition(this.lakeQueries.getAgentFoundGoal()).action(((Consumer<AgentFoundGoal.Match>) (AgentFoundGoal.Match it) -> {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("Agent found goal! And this is printed in a model transformation.");
    InputOutput.<String>println(_builder.toString());
  })).build();
}

package ca.mcmaster.ssm.rl4mt.examples.lake.tests;

import java.util.Objects;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.viatra.query.runtime.api.ViatraQueryEngine;
import org.eclipse.viatra.query.runtime.emf.EMFScope;
import org.eclipse.viatra.transformation.runtime.emf.modelmanipulation.IModelManipulations;
import org.eclipse.viatra.transformation.runtime.emf.modelmanipulation.SimpleModelManipulations;
import org.eclipse.viatra.transformation.runtime.emf.rules.eventdriven.EventDrivenTransformationRuleFactory;
import org.eclipse.viatra.transformation.runtime.emf.transformation.eventdriven.EventDrivenTransformation;
import org.eclipse.xtext.xbase.lib.Extension;

@SuppressWarnings("all")
public class testexample {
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

  public testexample(final Resource resource) {
    this.resource = resource;
    final EMFScope scope = new EMFScope(resource);
    this.engine = ViatraQueryEngine.on(scope);
    this.createTransformation();
  }

  public void execute() {
    this.transformation.getExecutionSchema().startUnscheduledExecution();
  }

  private EventDrivenTransformation createTransformation() {
    EventDrivenTransformation _xblockexpression = null;
    {
      SimpleModelManipulations _simpleModelManipulations = new SimpleModelManipulations(this.engine);
      this.manipulation = _simpleModelManipulations;
      _xblockexpression = this.transformation = EventDrivenTransformation.forEngine(this.engine).build();
    }
    return _xblockexpression;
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

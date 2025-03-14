package queries;

import java.util.Objects;
import org.apache.log4j.Logger;
import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.viatra.query.runtime.api.ViatraQueryEngine;
import org.eclipse.viatra.query.runtime.emf.EMFScope;
import org.eclipse.viatra.transformation.runtime.emf.modelmanipulation.IModelManipulations;
import org.eclipse.viatra.transformation.runtime.emf.modelmanipulation.SimpleModelManipulations;
import org.eclipse.viatra.transformation.runtime.emf.rules.eventdriven.EventDrivenTransformationRuleFactory;
import org.eclipse.viatra.transformation.runtime.emf.transformation.eventdriven.EventDrivenTransformation;
import org.eclipse.xtend2.lib.StringConcatenation;
import org.eclipse.xtext.xbase.lib.Extension;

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

  public LakeTransformations(final Resource resource) {
    this.resource = resource;
    final EMFScope scope = new EMFScope(resource);
    this.engine = ViatraQueryEngine.on(scope);
    this.logger.info("Preparing transformation rules.");
    this.createTransformation();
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

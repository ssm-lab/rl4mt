package ca.mcmaster.ssm.rl4mt.examples.lake.tests

import org.eclipse.viatra.query.runtime.api.ViatraQueryEngine
import org.eclipse.viatra.query.runtime.emf.EMFScope
import org.eclipse.viatra.transformation.runtime.emf.modelmanipulation.IModelManipulations
import org.eclipse.viatra.transformation.runtime.emf.rules.eventdriven.EventDrivenTransformationRuleFactory
import org.eclipse.viatra.transformation.runtime.emf.rules.eventdriven.EventDrivenTransformationRule
import org.eclipse.viatra.transformation.runtime.emf.transformation.eventdriven.EventDrivenTransformation
import org.eclipse.viatra.transformation.runtime.emf.modelmanipulation.SimpleModelManipulations
import org.eclipse.emf.ecore.resource.Resource

class testexample {

    /* Transformation-related extensions */
    extension EventDrivenTransformation transformation
    
    /* Transformation rule-related extensions */
    extension EventDrivenTransformationRuleFactory = new EventDrivenTransformationRuleFactory
    extension IModelManipulations manipulation

    protected ViatraQueryEngine engine
    protected Resource resource
    //protected EventDrivenTransformationRule<?,?> exampleRule

    new(Resource resource) {
        this.resource = resource
        // Create EMF scope and EMF IncQuery engine based on the resource
        val scope = new EMFScope(resource)
        engine = ViatraQueryEngine.on(scope);
        
        createTransformation

    }

    public def execute() {
        transformation.executionSchema.startUnscheduledExecution
    }

    private def createTransformation() {
        //Initialize model manipulation API
        this.manipulation = new SimpleModelManipulations(engine)
        //Initialize event-driven transformation
        transformation = EventDrivenTransformation.forEngine(engine)
            //.addRule(exampleRule)
            .build
    }
    
//  private def getExampleRule() {
//      if(exampleRule == null){
//        exampleRule = createRule.name("Host_Rule").precondition(ExampleMatcher.querySpecification).action(
//            CRUDActivationStateEnum.CREATED) [
//            *** Actions related to match appearance ***
//       ].action(
//            CRUDActivationStateEnum.UPDATED) [
//            *** Actions related to match update ***
//        ].action(
//            CRUDActivationStateEnum.DELETED) [
//           *** Actions related to match disappearance ***
//        ].addLifeCycle(Lifecycles.getDefault(true, true)).build
//      }
//      return exampleRule
//  }


    // Dispose model transformation
    def dispose() {
        if (transformation != null) {
            transformation.dispose
        }
        transformation = null
        return
    }
}

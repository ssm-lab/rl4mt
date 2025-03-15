package ca.mcmaster.ssm.rl4mt.examples.lake.tests;

import ca.mcmaster.ssm.rl4mt.examples.lake.Agent;
import ca.mcmaster.ssm.rl4mt.examples.lake.FrozenTile;
import ca.mcmaster.ssm.rl4mt.examples.lake.HoleTile;
import ca.mcmaster.ssm.rl4mt.examples.lake.Lake;
import ca.mcmaster.ssm.rl4mt.examples.lake.LakeFactory;
import java.util.Collections;
import java.util.Map;
import org.apache.log4j.Level;
import org.apache.log4j.Logger;
import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.resource.impl.ResourceSetImpl;
import org.eclipse.emf.ecore.xmi.impl.XMIResourceFactoryImpl;
import org.eclipse.xtend2.lib.StringConcatenation;
import org.eclipse.xtext.xbase.lib.Exceptions;
import org.eclipse.xtext.xbase.lib.Extension;
import org.eclipse.xtext.xbase.lib.InputOutput;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

@SuppressWarnings("all")
public class QueryTests {
  @Extension
  private Logger logger = Logger.getLogger(QueryTests.class);

  @BeforeEach
  public void setUp() {
    Logger.getRootLogger().setLevel(Level.DEBUG);
  }

  public Resource prepareResource() {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("preparing Resource");
    this.logger.debug(_builder);
    final ResourceSetImpl resourceSet = new ResourceSetImpl();
    final Resource resource = resourceSet.getResource(URI.createPlatformPluginURI("ca.mcmaster.ssm.rl4mt.examples.lake.metamodel/example.lake", true), true);
    return resource;
  }

  public Resource createResource(final EObject eObject) {
    try {
      final Resource.Factory.Registry reg = Resource.Factory.Registry.INSTANCE;
      final Map<String, Object> m = reg.getExtensionToFactoryMap();
      XMIResourceFactoryImpl _xMIResourceFactoryImpl = new XMIResourceFactoryImpl();
      m.put("key", _xMIResourceFactoryImpl);
      final ResourceSetImpl resSet = new ResourceSetImpl();
      final Resource resource = resSet.createResource(URI.createFileURI("lake"));
      resource.getContents().add(eObject);
      resource.save(Collections.EMPTY_MAP);
      return resource;
    } catch (Throwable _e) {
      throw Exceptions.sneakyThrow(_e);
    }
  }

  @Test
  public void dummyTest() {
    InputOutput.<String>println("apple");
    final Lake lake = LakeFactory.eINSTANCE.createLake();
    final FrozenTile tile1 = LakeFactory.eINSTANCE.createFrozenTile();
    lake.getTiles().add(tile1);
    tile1.setX(1);
    tile1.setY(1);
    final FrozenTile tile2 = LakeFactory.eINSTANCE.createFrozenTile();
    lake.getTiles().add(tile2);
    tile2.setX(1);
    tile2.setY(2);
    final HoleTile tile3 = LakeFactory.eINSTANCE.createHoleTile();
    lake.getTiles().add(tile3);
    tile3.setX(1);
    tile3.setY(3);
    final Agent agent = LakeFactory.eINSTANCE.createAgent();
    lake.setAgent(agent);
    agent.setPosition(tile1);
    final Resource resource = this.createResource(lake);
    final LakeTransformations transformations = new LakeTransformations(resource);
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("Agent is on tile (");
    int _x = agent.getPosition().getX();
    _builder.append(_x);
    _builder.append(", ");
    int _y = agent.getPosition().getY();
    _builder.append(_y);
    _builder.append(")");
    InputOutput.<String>println(_builder.toString());
    agent.setPosition(tile2);
    StringConcatenation _builder_1 = new StringConcatenation();
    _builder_1.append("Agent is on tile (");
    int _x_1 = agent.getPosition().getX();
    _builder_1.append(_x_1);
    _builder_1.append(", ");
    int _y_1 = agent.getPosition().getY();
    _builder_1.append(_y_1);
    _builder_1.append(")");
    InputOutput.<String>println(_builder_1.toString());
    agent.setPosition(tile3);
    StringConcatenation _builder_2 = new StringConcatenation();
    _builder_2.append("Agent is on tile (");
    int _x_2 = agent.getPosition().getX();
    _builder_2.append(_x_2);
    _builder_2.append(", ");
    int _y_2 = agent.getPosition().getY();
    _builder_2.append(_y_2);
    _builder_2.append(")");
    InputOutput.<String>println(_builder_2.toString());
  }
}

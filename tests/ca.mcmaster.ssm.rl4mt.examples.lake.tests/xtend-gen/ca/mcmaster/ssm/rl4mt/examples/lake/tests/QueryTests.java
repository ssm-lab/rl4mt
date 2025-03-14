package ca.mcmaster.ssm.rl4mt.examples.lake.tests;

import ca.mcmaster.ssm.rl4mt.examples.lake.Agent;
import ca.mcmaster.ssm.rl4mt.examples.lake.FrozenTile;
import ca.mcmaster.ssm.rl4mt.examples.lake.Lake;
import ca.mcmaster.ssm.rl4mt.examples.lake.LakeFactory;
import ca.mcmaster.ssm.rl4mt.examples.lake.Tile;
import java.util.stream.Stream;
import org.apache.log4j.Level;
import org.apache.log4j.Logger;
import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.resource.impl.ResourceSetImpl;
import org.eclipse.xtend2.lib.StringConcatenation;
import org.eclipse.xtext.xbase.lib.Extension;
import org.eclipse.xtext.xbase.lib.InputOutput;
import org.eclipse.xtext.xbase.lib.IterableExtensions;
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

  public Resource createResource(final Stream<EPackage> packages) {
    return null;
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
    final Agent agent = LakeFactory.eINSTANCE.createAgent();
    lake.setAgent(agent);
    agent.setPosition(tile1);
    final Resource resource = this.prepareResource();
    final LakeTransformations transformations = new LakeTransformations(resource);
    InputOutput.<Integer>println(Integer.valueOf(IterableExtensions.<Tile>head(lake.getTiles()).getX()));
    InputOutput.<Integer>println(Integer.valueOf(IterableExtensions.<Tile>head(lake.getTiles()).getY()));
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("Agent is on tile (");
    int _x = agent.getPosition().getX();
    _builder.append(_x);
    _builder.append(", ");
    int _y = agent.getPosition().getY();
    _builder.append(_y);
    _builder.append(")");
    InputOutput.<String>print(_builder.toString());
  }
}

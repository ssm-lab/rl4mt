package ca.mcmaster.ssm.rl4mt.examples.lake.tests;

import ca.mcmaster.ssm.rl4mt.examples.lake.Agent;
import ca.mcmaster.ssm.rl4mt.examples.lake.FrozenTile;
import ca.mcmaster.ssm.rl4mt.examples.lake.GoalTile;
import ca.mcmaster.ssm.rl4mt.examples.lake.HoleTile;
import ca.mcmaster.ssm.rl4mt.examples.lake.Lake;
import ca.mcmaster.ssm.rl4mt.examples.lake.LakeFactory;
import ca.mcmaster.ssm.rl4mt.examples.lake.StartTile;
import ca.mcmaster.ssm.rl4mt.examples.lake.Tile;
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
import org.eclipse.xtext.xbase.lib.Functions.Function1;
import org.eclipse.xtext.xbase.lib.IterableExtensions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

@SuppressWarnings("all")
public class QueryTests {
  public enum Direction {
    LEFT,

    DOWN,

    RIGHT,

    UP;
  }

  @Extension
  private Logger logger = Logger.getLogger(QueryTests.class);

  private final int size = 2;

  @BeforeEach
  public void setUp() {
    Logger.getRootLogger().setLevel(Level.DEBUG);
  }

  public Resource createResource(final EObject eObject) {
    try {
      final Resource.Factory.Registry registry = Resource.Factory.Registry.INSTANCE;
      final Map<String, Object> extensionToFactoryMap = registry.getExtensionToFactoryMap();
      XMIResourceFactoryImpl _xMIResourceFactoryImpl = new XMIResourceFactoryImpl();
      extensionToFactoryMap.put("frozenLake", _xMIResourceFactoryImpl);
      final ResourceSetImpl resourceSet = new ResourceSetImpl();
      final Resource resource = resourceSet.createResource(URI.createFileURI("lake"));
      resource.getContents().add(eObject);
      resource.save(Collections.EMPTY_MAP);
      return resource;
    } catch (Throwable _e) {
      throw Exceptions.sneakyThrow(_e);
    }
  }

  @Test
  public void smokeTest() {
    this.logger.debug("Starting smoke test");
    final Lake lake = LakeFactory.eINSTANCE.createLake();
    final StartTile startTile = LakeFactory.eINSTANCE.createStartTile();
    lake.getTiles().add(startTile);
    startTile.setX(0);
    startTile.setY(0);
    final FrozenTile frozenTile = LakeFactory.eINSTANCE.createFrozenTile();
    lake.getTiles().add(frozenTile);
    frozenTile.setX(1);
    frozenTile.setY(0);
    final HoleTile holeTile = LakeFactory.eINSTANCE.createHoleTile();
    lake.getTiles().add(holeTile);
    holeTile.setX(0);
    holeTile.setY(1);
    final GoalTile goalTile = LakeFactory.eINSTANCE.createGoalTile();
    lake.getTiles().add(goalTile);
    goalTile.setX(1);
    goalTile.setY(1);
    final Agent agent = LakeFactory.eINSTANCE.createAgent();
    lake.setAgent(agent);
    final Resource resource = this.createResource(lake);
    final LakeTransformations2 transformations = new LakeTransformations2(resource);
    agent.setPosition(startTile);
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("Agent starts on tile (");
    int _x = agent.getPosition().getX();
    _builder.append(_x);
    _builder.append(", ");
    int _y = agent.getPosition().getY();
    _builder.append(_y);
    _builder.append(")");
    this.logger.debug(_builder);
    this.moveRight(agent, lake);
    StringConcatenation _builder_1 = new StringConcatenation();
    _builder_1.append("Agent is on tile (");
    int _x_1 = agent.getPosition().getX();
    _builder_1.append(_x_1);
    _builder_1.append(", ");
    int _y_1 = agent.getPosition().getY();
    _builder_1.append(_y_1);
    _builder_1.append(")");
    this.logger.debug(_builder_1);
    this.moveRight(agent, lake);
    StringConcatenation _builder_2 = new StringConcatenation();
    _builder_2.append("Agent is on tile (");
    int _x_2 = agent.getPosition().getX();
    _builder_2.append(_x_2);
    _builder_2.append(", ");
    int _y_2 = agent.getPosition().getY();
    _builder_2.append(_y_2);
    _builder_2.append(")");
    this.logger.debug(_builder_2);
    this.moveLeft(agent, lake);
    StringConcatenation _builder_3 = new StringConcatenation();
    _builder_3.append("Agent is on tile (");
    int _x_3 = agent.getPosition().getX();
    _builder_3.append(_x_3);
    _builder_3.append(", ");
    int _y_3 = agent.getPosition().getY();
    _builder_3.append(_y_3);
    _builder_3.append(")");
    this.logger.debug(_builder_3);
    StringConcatenation _builder_4 = new StringConcatenation();
    _builder_4.append("Moving agent to a hole and expecting a MT to activate");
    this.logger.debug(_builder_4);
    this.moveDown(agent, lake);
    StringConcatenation _builder_5 = new StringConcatenation();
    _builder_5.append("Agent is on tile (");
    int _x_4 = agent.getPosition().getX();
    _builder_5.append(_x_4);
    _builder_5.append(", ");
    int _y_4 = agent.getPosition().getY();
    _builder_5.append(_y_4);
    _builder_5.append(")");
    this.logger.debug(_builder_5);
    StringConcatenation _builder_6 = new StringConcatenation();
    _builder_6.append("Moving agent to the goal, because it somehow survived the hole");
    this.logger.debug(_builder_6);
    this.moveRight(agent, lake);
    StringConcatenation _builder_7 = new StringConcatenation();
    _builder_7.append("Agent is on tile (");
    int _x_5 = agent.getPosition().getX();
    _builder_7.append(_x_5);
    _builder_7.append(", ");
    int _y_5 = agent.getPosition().getY();
    _builder_7.append(_y_5);
    _builder_7.append(")");
    this.logger.debug(_builder_7);
  }

  public Tile getNeighborTile(final Tile tile, final Lake lake, final QueryTests.Direction direction) {
    if (direction != null) {
      switch (direction) {
        case RIGHT:
          final Function1<Tile, Boolean> _function = (Tile it) -> {
            return Boolean.valueOf(((it.getX() == (tile.getX() + 1)) && (it.getY() == tile.getY())));
          };
          return IterableExtensions.<Tile>findFirst(lake.getTiles(), _function);
        case LEFT:
          final Function1<Tile, Boolean> _function_1 = (Tile it) -> {
            return Boolean.valueOf(((it.getX() == (tile.getX() - 1)) && (it.getY() == tile.getY())));
          };
          return IterableExtensions.<Tile>findFirst(lake.getTiles(), _function_1);
        case DOWN:
          final Function1<Tile, Boolean> _function_2 = (Tile it) -> {
            return Boolean.valueOf(((it.getX() == tile.getX()) && (it.getY() == (tile.getY() + 1))));
          };
          return IterableExtensions.<Tile>findFirst(lake.getTiles(), _function_2);
        case UP:
          final Function1<Tile, Boolean> _function_3 = (Tile it) -> {
            return Boolean.valueOf(((it.getX() == tile.getX()) && (it.getY() == (tile.getY() - 1))));
          };
          return IterableExtensions.<Tile>findFirst(lake.getTiles(), _function_3);
        default:
          break;
      }
    }
    return null;
  }

  public void moveRight(final Agent agent, final Lake lake) {
    int _x = agent.getPosition().getX();
    boolean _greaterEqualsThan = (_x >= (this.size - 1));
    if (_greaterEqualsThan) {
      StringConcatenation _builder = new StringConcatenation();
      _builder.append("Can\'t move right.");
      this.logger.debug(_builder);
      return;
    }
    StringConcatenation _builder_1 = new StringConcatenation();
    _builder_1.append("Agent is moving right from tile (");
    int _x_1 = agent.getPosition().getX();
    _builder_1.append(_x_1);
    _builder_1.append(", ");
    int _y = agent.getPosition().getY();
    _builder_1.append(_y);
    _builder_1.append(").");
    this.logger.debug(_builder_1);
    agent.setPosition(this.getNeighborTile(agent.getPosition(), lake, QueryTests.Direction.RIGHT));
  }

  public void moveLeft(final Agent agent, final Lake lake) {
    int _x = agent.getPosition().getX();
    boolean _lessEqualsThan = (_x <= 0);
    if (_lessEqualsThan) {
      StringConcatenation _builder = new StringConcatenation();
      _builder.append("Can\'t move left.");
      this.logger.debug(_builder);
      return;
    }
    StringConcatenation _builder_1 = new StringConcatenation();
    _builder_1.append("Agent is moving left from tile (");
    int _x_1 = agent.getPosition().getX();
    _builder_1.append(_x_1);
    _builder_1.append(", ");
    int _y = agent.getPosition().getY();
    _builder_1.append(_y);
    _builder_1.append(").");
    this.logger.debug(_builder_1);
    agent.setPosition(this.getNeighborTile(agent.getPosition(), lake, QueryTests.Direction.LEFT));
  }

  public void moveDown(final Agent agent, final Lake lake) {
    int _y = agent.getPosition().getY();
    boolean _greaterEqualsThan = (_y >= (this.size - 1));
    if (_greaterEqualsThan) {
      StringConcatenation _builder = new StringConcatenation();
      _builder.append("Can\'t move down.");
      this.logger.debug(_builder);
      return;
    }
    StringConcatenation _builder_1 = new StringConcatenation();
    _builder_1.append("Agent is moving down from tile (");
    int _x = agent.getPosition().getX();
    _builder_1.append(_x);
    _builder_1.append(", ");
    int _y_1 = agent.getPosition().getY();
    _builder_1.append(_y_1);
    _builder_1.append(").");
    this.logger.debug(_builder_1);
    agent.setPosition(this.getNeighborTile(agent.getPosition(), lake, QueryTests.Direction.DOWN));
  }

  public void moveUp(final Agent agent, final Lake lake) {
    int _y = agent.getPosition().getY();
    boolean _lessEqualsThan = (_y <= 0);
    if (_lessEqualsThan) {
      StringConcatenation _builder = new StringConcatenation();
      _builder.append("Can\'t move up.");
      this.logger.debug(_builder);
      return;
    }
    StringConcatenation _builder_1 = new StringConcatenation();
    _builder_1.append("Agent is moving up from tile (");
    int _x = agent.getPosition().getX();
    _builder_1.append(_x);
    _builder_1.append(", ");
    int _y_1 = agent.getPosition().getY();
    _builder_1.append(_y_1);
    _builder_1.append(").");
    this.logger.debug(_builder_1);
    agent.setPosition(this.getNeighborTile(agent.getPosition(), lake, QueryTests.Direction.UP));
  }
}

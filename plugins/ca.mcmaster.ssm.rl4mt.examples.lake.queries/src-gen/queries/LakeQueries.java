/**
 * Generated from platform:/resource/ca.mcmaster.ssm.rl4mt.examples.lake.queries/src/queries/lakeQueries.vql
 */
package queries;

import org.eclipse.viatra.query.runtime.api.ViatraQueryEngine;
import org.eclipse.viatra.query.runtime.api.impl.BaseGeneratedPatternGroup;

/**
 * A pattern group formed of all public patterns defined in lakeQueries.vql.
 * 
 * <p>Use the static instance as any {@link interface org.eclipse.viatra.query.runtime.api.IQueryGroup}, to conveniently prepare
 * a VIATRA Query engine for matching all patterns originally defined in file lakeQueries.vql,
 * in order to achieve better performance than one-by-one on-demand matcher initialization.
 * 
 * <p> From package queries, the group contains the definition of the following patterns: <ul>
 * <li>truckOnTile</li>
 * <li>agentIsDead</li>
 * <li>agentFoundGoal</li>
 * <li>agentOnFrozen</li>
 * </ul>
 * 
 * @see IQueryGroup
 * 
 */
@SuppressWarnings("all")
public final class LakeQueries extends BaseGeneratedPatternGroup {
  /**
   * Access the pattern group.
   * 
   * @return the singleton instance of the group
   * @throws ViatraQueryRuntimeException if there was an error loading the generated code of pattern specifications
   * 
   */
  public static LakeQueries instance() {
    if (INSTANCE == null) {
        INSTANCE = new LakeQueries();
    }
    return INSTANCE;
  }

  private static LakeQueries INSTANCE;

  private LakeQueries() {
    querySpecifications.add(TruckOnTile.instance());
    querySpecifications.add(AgentIsDead.instance());
    querySpecifications.add(AgentFoundGoal.instance());
    querySpecifications.add(AgentOnFrozen.instance());
  }

  public TruckOnTile getTruckOnTile() {
    return TruckOnTile.instance();
  }

  public TruckOnTile.Matcher getTruckOnTile(final ViatraQueryEngine engine) {
    return TruckOnTile.Matcher.on(engine);
  }

  public AgentIsDead getAgentIsDead() {
    return AgentIsDead.instance();
  }

  public AgentIsDead.Matcher getAgentIsDead(final ViatraQueryEngine engine) {
    return AgentIsDead.Matcher.on(engine);
  }

  public AgentFoundGoal getAgentFoundGoal() {
    return AgentFoundGoal.instance();
  }

  public AgentFoundGoal.Matcher getAgentFoundGoal(final ViatraQueryEngine engine) {
    return AgentFoundGoal.Matcher.on(engine);
  }

  public AgentOnFrozen getAgentOnFrozen() {
    return AgentOnFrozen.instance();
  }

  public AgentOnFrozen.Matcher getAgentOnFrozen(final ViatraQueryEngine engine) {
    return AgentOnFrozen.Matcher.on(engine);
  }
}

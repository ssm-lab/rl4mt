/**
 * Generated from platform:/resource/ca.mcmaster.ssm.rl4mt.examples.lake.queries/src/queries/lakeQueries.vql
 */
package queries;

import ca.mcmaster.ssm.rl4mt.examples.lake.Agent;
import ca.mcmaster.ssm.rl4mt.examples.lake.Tile;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.function.Consumer;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.apache.log4j.Logger;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.viatra.query.runtime.api.IPatternMatch;
import org.eclipse.viatra.query.runtime.api.IQuerySpecification;
import org.eclipse.viatra.query.runtime.api.ViatraQueryEngine;
import org.eclipse.viatra.query.runtime.api.impl.BaseGeneratedEMFPQuery;
import org.eclipse.viatra.query.runtime.api.impl.BaseGeneratedEMFQuerySpecification;
import org.eclipse.viatra.query.runtime.api.impl.BaseMatcher;
import org.eclipse.viatra.query.runtime.api.impl.BasePatternMatch;
import org.eclipse.viatra.query.runtime.emf.types.EClassTransitiveInstancesKey;
import org.eclipse.viatra.query.runtime.emf.types.EStructuralFeatureInstancesKey;
import org.eclipse.viatra.query.runtime.matchers.backend.QueryEvaluationHint;
import org.eclipse.viatra.query.runtime.matchers.psystem.PBody;
import org.eclipse.viatra.query.runtime.matchers.psystem.PVariable;
import org.eclipse.viatra.query.runtime.matchers.psystem.basicdeferred.Equality;
import org.eclipse.viatra.query.runtime.matchers.psystem.basicdeferred.ExportedParameter;
import org.eclipse.viatra.query.runtime.matchers.psystem.basicenumerables.TypeConstraint;
import org.eclipse.viatra.query.runtime.matchers.psystem.queries.PParameter;
import org.eclipse.viatra.query.runtime.matchers.psystem.queries.PParameterDirection;
import org.eclipse.viatra.query.runtime.matchers.psystem.queries.PVisibility;
import org.eclipse.viatra.query.runtime.matchers.tuple.Tuple;
import org.eclipse.viatra.query.runtime.matchers.tuple.Tuples;
import org.eclipse.viatra.query.runtime.util.ViatraQueryLoggingUtil;

/**
 * A pattern-specific query specification that can instantiate Matcher in a type-safe way.
 * 
 * <p>Original source:
 *         <code><pre>
 *         pattern agentOnTile(agent: Agent, tile: Tile){
 *         	Agent.position(agent, tile);
 *         }
 * </pre></code>
 * 
 * @see Matcher
 * @see Match
 * 
 */
@SuppressWarnings("all")
public final class AgentOnTile extends BaseGeneratedEMFQuerySpecification<AgentOnTile.Matcher> {
  /**
   * Pattern-specific match representation of the queries.agentOnTile pattern,
   * to be used in conjunction with {@link Matcher}.
   * 
   * <p>Class fields correspond to parameters of the pattern. Fields with value null are considered unassigned.
   * Each instance is a (possibly partial) substitution of pattern parameters,
   * usable to represent a match of the pattern in the result of a query,
   * or to specify the bound (fixed) input parameters when issuing a query.
   * 
   * @see Matcher
   * 
   */
  public static abstract class Match extends BasePatternMatch {
    private Agent fAgent;

    private Tile fTile;

    private static List<String> parameterNames = makeImmutableList("agent", "tile");

    private Match(final Agent pAgent, final Tile pTile) {
      this.fAgent = pAgent;
      this.fTile = pTile;
    }

    @Override
    public Object get(final String parameterName) {
      switch(parameterName) {
          case "agent": return this.fAgent;
          case "tile": return this.fTile;
          default: return null;
      }
    }

    @Override
    public Object get(final int index) {
      switch(index) {
          case 0: return this.fAgent;
          case 1: return this.fTile;
          default: return null;
      }
    }

    public Agent getAgent() {
      return this.fAgent;
    }

    public Tile getTile() {
      return this.fTile;
    }

    @Override
    public boolean set(final String parameterName, final Object newValue) {
      if (!isMutable()) throw new java.lang.UnsupportedOperationException();
      if ("agent".equals(parameterName) ) {
          this.fAgent = (Agent) newValue;
          return true;
      }
      if ("tile".equals(parameterName) ) {
          this.fTile = (Tile) newValue;
          return true;
      }
      return false;
    }

    public void setAgent(final Agent pAgent) {
      if (!isMutable()) throw new java.lang.UnsupportedOperationException();
      this.fAgent = pAgent;
    }

    public void setTile(final Tile pTile) {
      if (!isMutable()) throw new java.lang.UnsupportedOperationException();
      this.fTile = pTile;
    }

    @Override
    public String patternName() {
      return "queries.agentOnTile";
    }

    @Override
    public List<String> parameterNames() {
      return AgentOnTile.Match.parameterNames;
    }

    @Override
    public Object[] toArray() {
      return new Object[]{fAgent, fTile};
    }

    @Override
    public AgentOnTile.Match toImmutable() {
      return isMutable() ? newMatch(fAgent, fTile) : this;
    }

    @Override
    public String prettyPrint() {
      StringBuilder result = new StringBuilder();
      result.append("\"agent\"=" + prettyPrintValue(fAgent) + ", ");
      result.append("\"tile\"=" + prettyPrintValue(fTile));
      return result.toString();
    }

    @Override
    public int hashCode() {
      return Objects.hash(fAgent, fTile);
    }

    @Override
    public boolean equals(final Object obj) {
      if (this == obj)
          return true;
      if (obj == null) {
          return false;
      }
      if ((obj instanceof AgentOnTile.Match)) {
          AgentOnTile.Match other = (AgentOnTile.Match) obj;
          return Objects.equals(fAgent, other.fAgent) && Objects.equals(fTile, other.fTile);
      } else {
          // this should be infrequent
          if (!(obj instanceof IPatternMatch)) {
              return false;
          }
          IPatternMatch otherSig  = (IPatternMatch) obj;
          return Objects.equals(specification(), otherSig.specification()) && Arrays.deepEquals(toArray(), otherSig.toArray());
      }
    }

    @Override
    public AgentOnTile specification() {
      return AgentOnTile.instance();
    }

    /**
     * Returns an empty, mutable match.
     * Fields of the mutable match can be filled to create a partial match, usable as matcher input.
     * 
     * @return the empty match.
     * 
     */
    public static AgentOnTile.Match newEmptyMatch() {
      return new Mutable(null, null);
    }

    /**
     * Returns a mutable (partial) match.
     * Fields of the mutable match can be filled to create a partial match, usable as matcher input.
     * 
     * @param pAgent the fixed value of pattern parameter agent, or null if not bound.
     * @param pTile the fixed value of pattern parameter tile, or null if not bound.
     * @return the new, mutable (partial) match object.
     * 
     */
    public static AgentOnTile.Match newMutableMatch(final Agent pAgent, final Tile pTile) {
      return new Mutable(pAgent, pTile);
    }

    /**
     * Returns a new (partial) match.
     * This can be used e.g. to call the matcher with a partial match.
     * <p>The returned match will be immutable. Use {@link #newEmptyMatch()} to obtain a mutable match object.
     * @param pAgent the fixed value of pattern parameter agent, or null if not bound.
     * @param pTile the fixed value of pattern parameter tile, or null if not bound.
     * @return the (partial) match object.
     * 
     */
    public static AgentOnTile.Match newMatch(final Agent pAgent, final Tile pTile) {
      return new Immutable(pAgent, pTile);
    }

    private static final class Mutable extends AgentOnTile.Match {
      Mutable(final Agent pAgent, final Tile pTile) {
        super(pAgent, pTile);
      }

      @Override
      public boolean isMutable() {
        return true;
      }
    }

    private static final class Immutable extends AgentOnTile.Match {
      Immutable(final Agent pAgent, final Tile pTile) {
        super(pAgent, pTile);
      }

      @Override
      public boolean isMutable() {
        return false;
      }
    }
  }

  /**
   * Generated pattern matcher API of the queries.agentOnTile pattern,
   * providing pattern-specific query methods.
   * 
   * <p>Use the pattern matcher on a given model via {@link #on(ViatraQueryEngine)},
   * e.g. in conjunction with {@link ViatraQueryEngine#on(QueryScope)}.
   * 
   * <p>Matches of the pattern will be represented as {@link Match}.
   * 
   * <p>Original source:
   * <code><pre>
   * pattern agentOnTile(agent: Agent, tile: Tile){
   * 	Agent.position(agent, tile);
   * }
   * </pre></code>
   * 
   * @see Match
   * @see AgentOnTile
   * 
   */
  public static class Matcher extends BaseMatcher<AgentOnTile.Match> {
    /**
     * Initializes the pattern matcher within an existing VIATRA Query engine.
     * If the pattern matcher is already constructed in the engine, only a light-weight reference is returned.
     * 
     * @param engine the existing VIATRA Query engine in which this matcher will be created.
     * @throws ViatraQueryRuntimeException if an error occurs during pattern matcher creation
     * 
     */
    public static AgentOnTile.Matcher on(final ViatraQueryEngine engine) {
      // check if matcher already exists
      Matcher matcher = engine.getExistingMatcher(querySpecification());
      if (matcher == null) {
          matcher = (Matcher)engine.getMatcher(querySpecification());
      }
      return matcher;
    }

    /**
     * @throws ViatraQueryRuntimeException if an error occurs during pattern matcher creation
     * @return an initialized matcher
     * @noreference This method is for internal matcher initialization by the framework, do not call it manually.
     * 
     */
    public static AgentOnTile.Matcher create() {
      return new Matcher();
    }

    private static final int POSITION_AGENT = 0;

    private static final int POSITION_TILE = 1;

    private static final Logger LOGGER = ViatraQueryLoggingUtil.getLogger(AgentOnTile.Matcher.class);

    /**
     * Initializes the pattern matcher within an existing VIATRA Query engine.
     * If the pattern matcher is already constructed in the engine, only a light-weight reference is returned.
     * 
     * @param engine the existing VIATRA Query engine in which this matcher will be created.
     * @throws ViatraQueryRuntimeException if an error occurs during pattern matcher creation
     * 
     */
    private Matcher() {
      super(querySpecification());
    }

    /**
     * Returns the set of all matches of the pattern that conform to the given fixed values of some parameters.
     * @param pAgent the fixed value of pattern parameter agent, or null if not bound.
     * @param pTile the fixed value of pattern parameter tile, or null if not bound.
     * @return matches represented as a Match object.
     * 
     */
    public Collection<AgentOnTile.Match> getAllMatches(final Agent pAgent, final Tile pTile) {
      return rawStreamAllMatches(new Object[]{pAgent, pTile}).collect(Collectors.toSet());
    }

    /**
     * Returns a stream of all matches of the pattern that conform to the given fixed values of some parameters.
     * </p>
     * <strong>NOTE</strong>: It is important not to modify the source model while the stream is being processed.
     * If the match set of the pattern changes during processing, the contents of the stream is <strong>undefined</strong>.
     * In such cases, either rely on {@link #getAllMatches()} or collect the results of the stream in end-user code.
     * @param pAgent the fixed value of pattern parameter agent, or null if not bound.
     * @param pTile the fixed value of pattern parameter tile, or null if not bound.
     * @return a stream of matches represented as a Match object.
     * 
     */
    public Stream<AgentOnTile.Match> streamAllMatches(final Agent pAgent, final Tile pTile) {
      return rawStreamAllMatches(new Object[]{pAgent, pTile});
    }

    /**
     * Returns an arbitrarily chosen match of the pattern that conforms to the given fixed values of some parameters.
     * Neither determinism nor randomness of selection is guaranteed.
     * @param pAgent the fixed value of pattern parameter agent, or null if not bound.
     * @param pTile the fixed value of pattern parameter tile, or null if not bound.
     * @return a match represented as a Match object, or null if no match is found.
     * 
     */
    public Optional<AgentOnTile.Match> getOneArbitraryMatch(final Agent pAgent, final Tile pTile) {
      return rawGetOneArbitraryMatch(new Object[]{pAgent, pTile});
    }

    /**
     * Indicates whether the given combination of specified pattern parameters constitute a valid pattern match,
     * under any possible substitution of the unspecified parameters (if any).
     * @param pAgent the fixed value of pattern parameter agent, or null if not bound.
     * @param pTile the fixed value of pattern parameter tile, or null if not bound.
     * @return true if the input is a valid (partial) match of the pattern.
     * 
     */
    public boolean hasMatch(final Agent pAgent, final Tile pTile) {
      return rawHasMatch(new Object[]{pAgent, pTile});
    }

    /**
     * Returns the number of all matches of the pattern that conform to the given fixed values of some parameters.
     * @param pAgent the fixed value of pattern parameter agent, or null if not bound.
     * @param pTile the fixed value of pattern parameter tile, or null if not bound.
     * @return the number of pattern matches found.
     * 
     */
    public int countMatches(final Agent pAgent, final Tile pTile) {
      return rawCountMatches(new Object[]{pAgent, pTile});
    }

    /**
     * Executes the given processor on an arbitrarily chosen match of the pattern that conforms to the given fixed values of some parameters.
     * Neither determinism nor randomness of selection is guaranteed.
     * @param pAgent the fixed value of pattern parameter agent, or null if not bound.
     * @param pTile the fixed value of pattern parameter tile, or null if not bound.
     * @param processor the action that will process the selected match.
     * @return true if the pattern has at least one match with the given parameter values, false if the processor was not invoked
     * 
     */
    public boolean forOneArbitraryMatch(final Agent pAgent, final Tile pTile, final Consumer<? super AgentOnTile.Match> processor) {
      return rawForOneArbitraryMatch(new Object[]{pAgent, pTile}, processor);
    }

    /**
     * Returns a new (partial) match.
     * This can be used e.g. to call the matcher with a partial match.
     * <p>The returned match will be immutable. Use {@link #newEmptyMatch()} to obtain a mutable match object.
     * @param pAgent the fixed value of pattern parameter agent, or null if not bound.
     * @param pTile the fixed value of pattern parameter tile, or null if not bound.
     * @return the (partial) match object.
     * 
     */
    public AgentOnTile.Match newMatch(final Agent pAgent, final Tile pTile) {
      return AgentOnTile.Match.newMatch(pAgent, pTile);
    }

    /**
     * Retrieve the set of values that occur in matches for agent.
     * @return the Set of all values or empty set if there are no matches
     * 
     */
    protected Stream<Agent> rawStreamAllValuesOfagent(final Object[] parameters) {
      return rawStreamAllValues(POSITION_AGENT, parameters).map(Agent.class::cast);
    }

    /**
     * Retrieve the set of values that occur in matches for agent.
     * @return the Set of all values or empty set if there are no matches
     * 
     */
    public Set<Agent> getAllValuesOfagent() {
      return rawStreamAllValuesOfagent(emptyArray()).collect(Collectors.toSet());
    }

    /**
     * Retrieve the set of values that occur in matches for agent.
     * @return the Set of all values or empty set if there are no matches
     * 
     */
    public Stream<Agent> streamAllValuesOfagent() {
      return rawStreamAllValuesOfagent(emptyArray());
    }

    /**
     * Retrieve the set of values that occur in matches for agent.
     * </p>
     * <strong>NOTE</strong>: It is important not to modify the source model while the stream is being processed.
     * If the match set of the pattern changes during processing, the contents of the stream is <strong>undefined</strong>.
     * In such cases, either rely on {@link #getAllMatches()} or collect the results of the stream in end-user code.
     *      
     * @return the Stream of all values or empty set if there are no matches
     * 
     */
    public Stream<Agent> streamAllValuesOfagent(final AgentOnTile.Match partialMatch) {
      return rawStreamAllValuesOfagent(partialMatch.toArray());
    }

    /**
     * Retrieve the set of values that occur in matches for agent.
     * </p>
     * <strong>NOTE</strong>: It is important not to modify the source model while the stream is being processed.
     * If the match set of the pattern changes during processing, the contents of the stream is <strong>undefined</strong>.
     * In such cases, either rely on {@link #getAllMatches()} or collect the results of the stream in end-user code.
     *      
     * @return the Stream of all values or empty set if there are no matches
     * 
     */
    public Stream<Agent> streamAllValuesOfagent(final Tile pTile) {
      return rawStreamAllValuesOfagent(new Object[]{null, pTile});
    }

    /**
     * Retrieve the set of values that occur in matches for agent.
     * @return the Set of all values or empty set if there are no matches
     * 
     */
    public Set<Agent> getAllValuesOfagent(final AgentOnTile.Match partialMatch) {
      return rawStreamAllValuesOfagent(partialMatch.toArray()).collect(Collectors.toSet());
    }

    /**
     * Retrieve the set of values that occur in matches for agent.
     * @return the Set of all values or empty set if there are no matches
     * 
     */
    public Set<Agent> getAllValuesOfagent(final Tile pTile) {
      return rawStreamAllValuesOfagent(new Object[]{null, pTile}).collect(Collectors.toSet());
    }

    /**
     * Retrieve the set of values that occur in matches for tile.
     * @return the Set of all values or empty set if there are no matches
     * 
     */
    protected Stream<Tile> rawStreamAllValuesOftile(final Object[] parameters) {
      return rawStreamAllValues(POSITION_TILE, parameters).map(Tile.class::cast);
    }

    /**
     * Retrieve the set of values that occur in matches for tile.
     * @return the Set of all values or empty set if there are no matches
     * 
     */
    public Set<Tile> getAllValuesOftile() {
      return rawStreamAllValuesOftile(emptyArray()).collect(Collectors.toSet());
    }

    /**
     * Retrieve the set of values that occur in matches for tile.
     * @return the Set of all values or empty set if there are no matches
     * 
     */
    public Stream<Tile> streamAllValuesOftile() {
      return rawStreamAllValuesOftile(emptyArray());
    }

    /**
     * Retrieve the set of values that occur in matches for tile.
     * </p>
     * <strong>NOTE</strong>: It is important not to modify the source model while the stream is being processed.
     * If the match set of the pattern changes during processing, the contents of the stream is <strong>undefined</strong>.
     * In such cases, either rely on {@link #getAllMatches()} or collect the results of the stream in end-user code.
     *      
     * @return the Stream of all values or empty set if there are no matches
     * 
     */
    public Stream<Tile> streamAllValuesOftile(final AgentOnTile.Match partialMatch) {
      return rawStreamAllValuesOftile(partialMatch.toArray());
    }

    /**
     * Retrieve the set of values that occur in matches for tile.
     * </p>
     * <strong>NOTE</strong>: It is important not to modify the source model while the stream is being processed.
     * If the match set of the pattern changes during processing, the contents of the stream is <strong>undefined</strong>.
     * In such cases, either rely on {@link #getAllMatches()} or collect the results of the stream in end-user code.
     *      
     * @return the Stream of all values or empty set if there are no matches
     * 
     */
    public Stream<Tile> streamAllValuesOftile(final Agent pAgent) {
      return rawStreamAllValuesOftile(new Object[]{pAgent, null});
    }

    /**
     * Retrieve the set of values that occur in matches for tile.
     * @return the Set of all values or empty set if there are no matches
     * 
     */
    public Set<Tile> getAllValuesOftile(final AgentOnTile.Match partialMatch) {
      return rawStreamAllValuesOftile(partialMatch.toArray()).collect(Collectors.toSet());
    }

    /**
     * Retrieve the set of values that occur in matches for tile.
     * @return the Set of all values or empty set if there are no matches
     * 
     */
    public Set<Tile> getAllValuesOftile(final Agent pAgent) {
      return rawStreamAllValuesOftile(new Object[]{pAgent, null}).collect(Collectors.toSet());
    }

    @Override
    protected AgentOnTile.Match tupleToMatch(final Tuple t) {
      try {
          return AgentOnTile.Match.newMatch((Agent) t.get(POSITION_AGENT), (Tile) t.get(POSITION_TILE));
      } catch(ClassCastException e) {
          LOGGER.error("Element(s) in tuple not properly typed!",e);
          return null;
      }
    }

    @Override
    protected AgentOnTile.Match arrayToMatch(final Object[] match) {
      try {
          return AgentOnTile.Match.newMatch((Agent) match[POSITION_AGENT], (Tile) match[POSITION_TILE]);
      } catch(ClassCastException e) {
          LOGGER.error("Element(s) in array not properly typed!",e);
          return null;
      }
    }

    @Override
    protected AgentOnTile.Match arrayToMatchMutable(final Object[] match) {
      try {
          return AgentOnTile.Match.newMutableMatch((Agent) match[POSITION_AGENT], (Tile) match[POSITION_TILE]);
      } catch(ClassCastException e) {
          LOGGER.error("Element(s) in array not properly typed!",e);
          return null;
      }
    }

    /**
     * @return the singleton instance of the query specification of this pattern
     * @throws ViatraQueryRuntimeException if the pattern definition could not be loaded
     * 
     */
    public static IQuerySpecification<AgentOnTile.Matcher> querySpecification() {
      return AgentOnTile.instance();
    }
  }

  private AgentOnTile() {
    super(GeneratedPQuery.INSTANCE);
  }

  /**
   * @return the singleton instance of the query specification
   * @throws ViatraQueryRuntimeException if the pattern definition could not be loaded
   * 
   */
  public static AgentOnTile instance() {
    try{
        return LazyHolder.INSTANCE;
    } catch (ExceptionInInitializerError err) {
        throw processInitializerError(err);
    }
  }

  @Override
  protected AgentOnTile.Matcher instantiate(final ViatraQueryEngine engine) {
    return AgentOnTile.Matcher.on(engine);
  }

  @Override
  public AgentOnTile.Matcher instantiate() {
    return AgentOnTile.Matcher.create();
  }

  @Override
  public AgentOnTile.Match newEmptyMatch() {
    return AgentOnTile.Match.newEmptyMatch();
  }

  @Override
  public AgentOnTile.Match newMatch(final Object... parameters) {
    return AgentOnTile.Match.newMatch((Agent) parameters[0], (Tile) parameters[1]);
  }

  /**
   * Inner class allowing the singleton instance of {@link AgentOnTile} to be created 
   *     <b>not</b> at the class load time of the outer class, 
   *     but rather at the first call to {@link AgentOnTile#instance()}.
   * 
   * <p> This workaround is required e.g. to support recursion.
   * 
   */
  private static class LazyHolder {
    private static final AgentOnTile INSTANCE = new AgentOnTile();

    /**
     * Statically initializes the query specification <b>after</b> the field {@link #INSTANCE} is assigned.
     * This initialization order is required to support indirect recursion.
     * 
     * <p> The static initializer is defined using a helper field to work around limitations of the code generator.
     * 
     */
    private static final Object STATIC_INITIALIZER = ensureInitialized();

    public static Object ensureInitialized() {
      INSTANCE.ensureInitializedInternal();
      return null;
    }
  }

  private static class GeneratedPQuery extends BaseGeneratedEMFPQuery {
    private static final AgentOnTile.GeneratedPQuery INSTANCE = new GeneratedPQuery();

    private final PParameter parameter_agent = new PParameter("agent", "ca.mcmaster.ssm.rl4mt.examples.lake.Agent", new EClassTransitiveInstancesKey((EClass)getClassifierLiteralSafe("https://istvandavid.com/lab/rl4mt/lake/metamodel", "Agent")), PParameterDirection.INOUT);

    private final PParameter parameter_tile = new PParameter("tile", "ca.mcmaster.ssm.rl4mt.examples.lake.Tile", new EClassTransitiveInstancesKey((EClass)getClassifierLiteralSafe("https://istvandavid.com/lab/rl4mt/lake/metamodel", "Tile")), PParameterDirection.INOUT);

    private final List<PParameter> parameters = Arrays.asList(parameter_agent, parameter_tile);

    private GeneratedPQuery() {
      super(PVisibility.PUBLIC);
    }

    @Override
    public String getFullyQualifiedName() {
      return "queries.agentOnTile";
    }

    @Override
    public List<String> getParameterNames() {
      return Arrays.asList("agent","tile");
    }

    @Override
    public List<PParameter> getParameters() {
      return parameters;
    }

    @Override
    public Set<PBody> doGetContainedBodies() {
      setEvaluationHints(new QueryEvaluationHint(null, QueryEvaluationHint.BackendRequirement.UNSPECIFIED));
      Set<PBody> bodies = new LinkedHashSet<>();
      {
          PBody body = new PBody(this);
          PVariable var_agent = body.getOrCreateVariableByName("agent");
          PVariable var_tile = body.getOrCreateVariableByName("tile");
          new TypeConstraint(body, Tuples.flatTupleOf(var_agent), new EClassTransitiveInstancesKey((EClass)getClassifierLiteral("https://istvandavid.com/lab/rl4mt/lake/metamodel", "Agent")));
          new TypeConstraint(body, Tuples.flatTupleOf(var_tile), new EClassTransitiveInstancesKey((EClass)getClassifierLiteral("https://istvandavid.com/lab/rl4mt/lake/metamodel", "Tile")));
          body.setSymbolicParameters(Arrays.<ExportedParameter>asList(
             new ExportedParameter(body, var_agent, parameter_agent),
             new ExportedParameter(body, var_tile, parameter_tile)
          ));
          // 	Agent.position(agent, tile)
          new TypeConstraint(body, Tuples.flatTupleOf(var_agent), new EClassTransitiveInstancesKey((EClass)getClassifierLiteral("https://istvandavid.com/lab/rl4mt/lake/metamodel", "Agent")));
          PVariable var__virtual_0_ = body.getOrCreateVariableByName(".virtual{0}");
          new TypeConstraint(body, Tuples.flatTupleOf(var_agent, var__virtual_0_), new EStructuralFeatureInstancesKey(getFeatureLiteral("https://istvandavid.com/lab/rl4mt/lake/metamodel", "Agent", "position")));
          new TypeConstraint(body, Tuples.flatTupleOf(var__virtual_0_), new EClassTransitiveInstancesKey((EClass)getClassifierLiteral("https://istvandavid.com/lab/rl4mt/lake/metamodel", "Tile")));
          new Equality(body, var__virtual_0_, var_tile);
          bodies.add(body);
      }
      return bodies;
    }
  }
}

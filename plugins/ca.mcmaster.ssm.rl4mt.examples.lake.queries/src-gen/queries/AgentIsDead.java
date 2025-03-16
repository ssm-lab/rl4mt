/**
 * Generated from platform:/resource/ca.mcmaster.ssm.rl4mt.examples.lake.queries/src/queries/lakeQueries.vql
 */
package queries;

import ca.mcmaster.ssm.rl4mt.lake.lake.HoleTile;
import ca.mcmaster.ssm.rl4mt.lake.lake.Truck;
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
import org.eclipse.viatra.query.runtime.matchers.backend.QueryEvaluationHint;
import org.eclipse.viatra.query.runtime.matchers.psystem.PBody;
import org.eclipse.viatra.query.runtime.matchers.psystem.PVariable;
import org.eclipse.viatra.query.runtime.matchers.psystem.basicdeferred.ExportedParameter;
import org.eclipse.viatra.query.runtime.matchers.psystem.basicenumerables.PositivePatternCall;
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
 *         pattern agentIsDead(truck: Truck, tile: HoleTile){
 *         	find truckOnTile(truck, tile);
 *         }
 * </pre></code>
 * 
 * @see Matcher
 * @see Match
 * 
 */
@SuppressWarnings("all")
public final class AgentIsDead extends BaseGeneratedEMFQuerySpecification<AgentIsDead.Matcher> {
  /**
   * Pattern-specific match representation of the queries.agentIsDead pattern,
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
    private Truck fTruck;

    private HoleTile fTile;

    private static List<String> parameterNames = makeImmutableList("truck", "tile");

    private Match(final Truck pTruck, final HoleTile pTile) {
      this.fTruck = pTruck;
      this.fTile = pTile;
    }

    @Override
    public Object get(final String parameterName) {
      switch(parameterName) {
          case "truck": return this.fTruck;
          case "tile": return this.fTile;
          default: return null;
      }
    }

    @Override
    public Object get(final int index) {
      switch(index) {
          case 0: return this.fTruck;
          case 1: return this.fTile;
          default: return null;
      }
    }

    public Truck getTruck() {
      return this.fTruck;
    }

    public HoleTile getTile() {
      return this.fTile;
    }

    @Override
    public boolean set(final String parameterName, final Object newValue) {
      if (!isMutable()) throw new java.lang.UnsupportedOperationException();
      if ("truck".equals(parameterName) ) {
          this.fTruck = (Truck) newValue;
          return true;
      }
      if ("tile".equals(parameterName) ) {
          this.fTile = (HoleTile) newValue;
          return true;
      }
      return false;
    }

    public void setTruck(final Truck pTruck) {
      if (!isMutable()) throw new java.lang.UnsupportedOperationException();
      this.fTruck = pTruck;
    }

    public void setTile(final HoleTile pTile) {
      if (!isMutable()) throw new java.lang.UnsupportedOperationException();
      this.fTile = pTile;
    }

    @Override
    public String patternName() {
      return "queries.agentIsDead";
    }

    @Override
    public List<String> parameterNames() {
      return AgentIsDead.Match.parameterNames;
    }

    @Override
    public Object[] toArray() {
      return new Object[]{fTruck, fTile};
    }

    @Override
    public AgentIsDead.Match toImmutable() {
      return isMutable() ? newMatch(fTruck, fTile) : this;
    }

    @Override
    public String prettyPrint() {
      StringBuilder result = new StringBuilder();
      result.append("\"truck\"=" + prettyPrintValue(fTruck) + ", ");
      result.append("\"tile\"=" + prettyPrintValue(fTile));
      return result.toString();
    }

    @Override
    public int hashCode() {
      return Objects.hash(fTruck, fTile);
    }

    @Override
    public boolean equals(final Object obj) {
      if (this == obj)
          return true;
      if (obj == null) {
          return false;
      }
      if ((obj instanceof AgentIsDead.Match)) {
          AgentIsDead.Match other = (AgentIsDead.Match) obj;
          return Objects.equals(fTruck, other.fTruck) && Objects.equals(fTile, other.fTile);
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
    public AgentIsDead specification() {
      return AgentIsDead.instance();
    }

    /**
     * Returns an empty, mutable match.
     * Fields of the mutable match can be filled to create a partial match, usable as matcher input.
     * 
     * @return the empty match.
     * 
     */
    public static AgentIsDead.Match newEmptyMatch() {
      return new Mutable(null, null);
    }

    /**
     * Returns a mutable (partial) match.
     * Fields of the mutable match can be filled to create a partial match, usable as matcher input.
     * 
     * @param pTruck the fixed value of pattern parameter truck, or null if not bound.
     * @param pTile the fixed value of pattern parameter tile, or null if not bound.
     * @return the new, mutable (partial) match object.
     * 
     */
    public static AgentIsDead.Match newMutableMatch(final Truck pTruck, final HoleTile pTile) {
      return new Mutable(pTruck, pTile);
    }

    /**
     * Returns a new (partial) match.
     * This can be used e.g. to call the matcher with a partial match.
     * <p>The returned match will be immutable. Use {@link #newEmptyMatch()} to obtain a mutable match object.
     * @param pTruck the fixed value of pattern parameter truck, or null if not bound.
     * @param pTile the fixed value of pattern parameter tile, or null if not bound.
     * @return the (partial) match object.
     * 
     */
    public static AgentIsDead.Match newMatch(final Truck pTruck, final HoleTile pTile) {
      return new Immutable(pTruck, pTile);
    }

    private static final class Mutable extends AgentIsDead.Match {
      Mutable(final Truck pTruck, final HoleTile pTile) {
        super(pTruck, pTile);
      }

      @Override
      public boolean isMutable() {
        return true;
      }
    }

    private static final class Immutable extends AgentIsDead.Match {
      Immutable(final Truck pTruck, final HoleTile pTile) {
        super(pTruck, pTile);
      }

      @Override
      public boolean isMutable() {
        return false;
      }
    }
  }

  /**
   * Generated pattern matcher API of the queries.agentIsDead pattern,
   * providing pattern-specific query methods.
   * 
   * <p>Use the pattern matcher on a given model via {@link #on(ViatraQueryEngine)},
   * e.g. in conjunction with {@link ViatraQueryEngine#on(QueryScope)}.
   * 
   * <p>Matches of the pattern will be represented as {@link Match}.
   * 
   * <p>Original source:
   * <code><pre>
   * pattern agentIsDead(truck: Truck, tile: HoleTile){
   * 	find truckOnTile(truck, tile);
   * }
   * </pre></code>
   * 
   * @see Match
   * @see AgentIsDead
   * 
   */
  public static class Matcher extends BaseMatcher<AgentIsDead.Match> {
    /**
     * Initializes the pattern matcher within an existing VIATRA Query engine.
     * If the pattern matcher is already constructed in the engine, only a light-weight reference is returned.
     * 
     * @param engine the existing VIATRA Query engine in which this matcher will be created.
     * @throws ViatraQueryRuntimeException if an error occurs during pattern matcher creation
     * 
     */
    public static AgentIsDead.Matcher on(final ViatraQueryEngine engine) {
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
    public static AgentIsDead.Matcher create() {
      return new Matcher();
    }

    private static final int POSITION_TRUCK = 0;

    private static final int POSITION_TILE = 1;

    private static final Logger LOGGER = ViatraQueryLoggingUtil.getLogger(AgentIsDead.Matcher.class);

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
     * @param pTruck the fixed value of pattern parameter truck, or null if not bound.
     * @param pTile the fixed value of pattern parameter tile, or null if not bound.
     * @return matches represented as a Match object.
     * 
     */
    public Collection<AgentIsDead.Match> getAllMatches(final Truck pTruck, final HoleTile pTile) {
      return rawStreamAllMatches(new Object[]{pTruck, pTile}).collect(Collectors.toSet());
    }

    /**
     * Returns a stream of all matches of the pattern that conform to the given fixed values of some parameters.
     * </p>
     * <strong>NOTE</strong>: It is important not to modify the source model while the stream is being processed.
     * If the match set of the pattern changes during processing, the contents of the stream is <strong>undefined</strong>.
     * In such cases, either rely on {@link #getAllMatches()} or collect the results of the stream in end-user code.
     * @param pTruck the fixed value of pattern parameter truck, or null if not bound.
     * @param pTile the fixed value of pattern parameter tile, or null if not bound.
     * @return a stream of matches represented as a Match object.
     * 
     */
    public Stream<AgentIsDead.Match> streamAllMatches(final Truck pTruck, final HoleTile pTile) {
      return rawStreamAllMatches(new Object[]{pTruck, pTile});
    }

    /**
     * Returns an arbitrarily chosen match of the pattern that conforms to the given fixed values of some parameters.
     * Neither determinism nor randomness of selection is guaranteed.
     * @param pTruck the fixed value of pattern parameter truck, or null if not bound.
     * @param pTile the fixed value of pattern parameter tile, or null if not bound.
     * @return a match represented as a Match object, or null if no match is found.
     * 
     */
    public Optional<AgentIsDead.Match> getOneArbitraryMatch(final Truck pTruck, final HoleTile pTile) {
      return rawGetOneArbitraryMatch(new Object[]{pTruck, pTile});
    }

    /**
     * Indicates whether the given combination of specified pattern parameters constitute a valid pattern match,
     * under any possible substitution of the unspecified parameters (if any).
     * @param pTruck the fixed value of pattern parameter truck, or null if not bound.
     * @param pTile the fixed value of pattern parameter tile, or null if not bound.
     * @return true if the input is a valid (partial) match of the pattern.
     * 
     */
    public boolean hasMatch(final Truck pTruck, final HoleTile pTile) {
      return rawHasMatch(new Object[]{pTruck, pTile});
    }

    /**
     * Returns the number of all matches of the pattern that conform to the given fixed values of some parameters.
     * @param pTruck the fixed value of pattern parameter truck, or null if not bound.
     * @param pTile the fixed value of pattern parameter tile, or null if not bound.
     * @return the number of pattern matches found.
     * 
     */
    public int countMatches(final Truck pTruck, final HoleTile pTile) {
      return rawCountMatches(new Object[]{pTruck, pTile});
    }

    /**
     * Executes the given processor on an arbitrarily chosen match of the pattern that conforms to the given fixed values of some parameters.
     * Neither determinism nor randomness of selection is guaranteed.
     * @param pTruck the fixed value of pattern parameter truck, or null if not bound.
     * @param pTile the fixed value of pattern parameter tile, or null if not bound.
     * @param processor the action that will process the selected match.
     * @return true if the pattern has at least one match with the given parameter values, false if the processor was not invoked
     * 
     */
    public boolean forOneArbitraryMatch(final Truck pTruck, final HoleTile pTile, final Consumer<? super AgentIsDead.Match> processor) {
      return rawForOneArbitraryMatch(new Object[]{pTruck, pTile}, processor);
    }

    /**
     * Returns a new (partial) match.
     * This can be used e.g. to call the matcher with a partial match.
     * <p>The returned match will be immutable. Use {@link #newEmptyMatch()} to obtain a mutable match object.
     * @param pTruck the fixed value of pattern parameter truck, or null if not bound.
     * @param pTile the fixed value of pattern parameter tile, or null if not bound.
     * @return the (partial) match object.
     * 
     */
    public AgentIsDead.Match newMatch(final Truck pTruck, final HoleTile pTile) {
      return AgentIsDead.Match.newMatch(pTruck, pTile);
    }

    /**
     * Retrieve the set of values that occur in matches for truck.
     * @return the Set of all values or empty set if there are no matches
     * 
     */
    protected Stream<Truck> rawStreamAllValuesOftruck(final Object[] parameters) {
      return rawStreamAllValues(POSITION_TRUCK, parameters).map(Truck.class::cast);
    }

    /**
     * Retrieve the set of values that occur in matches for truck.
     * @return the Set of all values or empty set if there are no matches
     * 
     */
    public Set<Truck> getAllValuesOftruck() {
      return rawStreamAllValuesOftruck(emptyArray()).collect(Collectors.toSet());
    }

    /**
     * Retrieve the set of values that occur in matches for truck.
     * @return the Set of all values or empty set if there are no matches
     * 
     */
    public Stream<Truck> streamAllValuesOftruck() {
      return rawStreamAllValuesOftruck(emptyArray());
    }

    /**
     * Retrieve the set of values that occur in matches for truck.
     * </p>
     * <strong>NOTE</strong>: It is important not to modify the source model while the stream is being processed.
     * If the match set of the pattern changes during processing, the contents of the stream is <strong>undefined</strong>.
     * In such cases, either rely on {@link #getAllMatches()} or collect the results of the stream in end-user code.
     *      
     * @return the Stream of all values or empty set if there are no matches
     * 
     */
    public Stream<Truck> streamAllValuesOftruck(final AgentIsDead.Match partialMatch) {
      return rawStreamAllValuesOftruck(partialMatch.toArray());
    }

    /**
     * Retrieve the set of values that occur in matches for truck.
     * </p>
     * <strong>NOTE</strong>: It is important not to modify the source model while the stream is being processed.
     * If the match set of the pattern changes during processing, the contents of the stream is <strong>undefined</strong>.
     * In such cases, either rely on {@link #getAllMatches()} or collect the results of the stream in end-user code.
     *      
     * @return the Stream of all values or empty set if there are no matches
     * 
     */
    public Stream<Truck> streamAllValuesOftruck(final HoleTile pTile) {
      return rawStreamAllValuesOftruck(new Object[]{null, pTile});
    }

    /**
     * Retrieve the set of values that occur in matches for truck.
     * @return the Set of all values or empty set if there are no matches
     * 
     */
    public Set<Truck> getAllValuesOftruck(final AgentIsDead.Match partialMatch) {
      return rawStreamAllValuesOftruck(partialMatch.toArray()).collect(Collectors.toSet());
    }

    /**
     * Retrieve the set of values that occur in matches for truck.
     * @return the Set of all values or empty set if there are no matches
     * 
     */
    public Set<Truck> getAllValuesOftruck(final HoleTile pTile) {
      return rawStreamAllValuesOftruck(new Object[]{null, pTile}).collect(Collectors.toSet());
    }

    /**
     * Retrieve the set of values that occur in matches for tile.
     * @return the Set of all values or empty set if there are no matches
     * 
     */
    protected Stream<HoleTile> rawStreamAllValuesOftile(final Object[] parameters) {
      return rawStreamAllValues(POSITION_TILE, parameters).map(HoleTile.class::cast);
    }

    /**
     * Retrieve the set of values that occur in matches for tile.
     * @return the Set of all values or empty set if there are no matches
     * 
     */
    public Set<HoleTile> getAllValuesOftile() {
      return rawStreamAllValuesOftile(emptyArray()).collect(Collectors.toSet());
    }

    /**
     * Retrieve the set of values that occur in matches for tile.
     * @return the Set of all values or empty set if there are no matches
     * 
     */
    public Stream<HoleTile> streamAllValuesOftile() {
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
    public Stream<HoleTile> streamAllValuesOftile(final AgentIsDead.Match partialMatch) {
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
    public Stream<HoleTile> streamAllValuesOftile(final Truck pTruck) {
      return rawStreamAllValuesOftile(new Object[]{pTruck, null});
    }

    /**
     * Retrieve the set of values that occur in matches for tile.
     * @return the Set of all values or empty set if there are no matches
     * 
     */
    public Set<HoleTile> getAllValuesOftile(final AgentIsDead.Match partialMatch) {
      return rawStreamAllValuesOftile(partialMatch.toArray()).collect(Collectors.toSet());
    }

    /**
     * Retrieve the set of values that occur in matches for tile.
     * @return the Set of all values or empty set if there are no matches
     * 
     */
    public Set<HoleTile> getAllValuesOftile(final Truck pTruck) {
      return rawStreamAllValuesOftile(new Object[]{pTruck, null}).collect(Collectors.toSet());
    }

    @Override
    protected AgentIsDead.Match tupleToMatch(final Tuple t) {
      try {
          return AgentIsDead.Match.newMatch((Truck) t.get(POSITION_TRUCK), (HoleTile) t.get(POSITION_TILE));
      } catch(ClassCastException e) {
          LOGGER.error("Element(s) in tuple not properly typed!",e);
          return null;
      }
    }

    @Override
    protected AgentIsDead.Match arrayToMatch(final Object[] match) {
      try {
          return AgentIsDead.Match.newMatch((Truck) match[POSITION_TRUCK], (HoleTile) match[POSITION_TILE]);
      } catch(ClassCastException e) {
          LOGGER.error("Element(s) in array not properly typed!",e);
          return null;
      }
    }

    @Override
    protected AgentIsDead.Match arrayToMatchMutable(final Object[] match) {
      try {
          return AgentIsDead.Match.newMutableMatch((Truck) match[POSITION_TRUCK], (HoleTile) match[POSITION_TILE]);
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
    public static IQuerySpecification<AgentIsDead.Matcher> querySpecification() {
      return AgentIsDead.instance();
    }
  }

  private AgentIsDead() {
    super(GeneratedPQuery.INSTANCE);
  }

  /**
   * @return the singleton instance of the query specification
   * @throws ViatraQueryRuntimeException if the pattern definition could not be loaded
   * 
   */
  public static AgentIsDead instance() {
    try{
        return LazyHolder.INSTANCE;
    } catch (ExceptionInInitializerError err) {
        throw processInitializerError(err);
    }
  }

  @Override
  protected AgentIsDead.Matcher instantiate(final ViatraQueryEngine engine) {
    return AgentIsDead.Matcher.on(engine);
  }

  @Override
  public AgentIsDead.Matcher instantiate() {
    return AgentIsDead.Matcher.create();
  }

  @Override
  public AgentIsDead.Match newEmptyMatch() {
    return AgentIsDead.Match.newEmptyMatch();
  }

  @Override
  public AgentIsDead.Match newMatch(final Object... parameters) {
    return AgentIsDead.Match.newMatch((Truck) parameters[0], (HoleTile) parameters[1]);
  }

  /**
   * Inner class allowing the singleton instance of {@link AgentIsDead} to be created 
   *     <b>not</b> at the class load time of the outer class, 
   *     but rather at the first call to {@link AgentIsDead#instance()}.
   * 
   * <p> This workaround is required e.g. to support recursion.
   * 
   */
  private static class LazyHolder {
    private static final AgentIsDead INSTANCE = new AgentIsDead();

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
    private static final AgentIsDead.GeneratedPQuery INSTANCE = new GeneratedPQuery();

    private final PParameter parameter_truck = new PParameter("truck", "ca.mcmaster.ssm.rl4mt.lake.lake.Truck", new EClassTransitiveInstancesKey((EClass)getClassifierLiteralSafe("https://mcmaster.ca/rl4mt/lake/metamodel", "Truck")), PParameterDirection.INOUT);

    private final PParameter parameter_tile = new PParameter("tile", "ca.mcmaster.ssm.rl4mt.lake.lake.HoleTile", new EClassTransitiveInstancesKey((EClass)getClassifierLiteralSafe("https://mcmaster.ca/rl4mt/lake/metamodel", "HoleTile")), PParameterDirection.INOUT);

    private final List<PParameter> parameters = Arrays.asList(parameter_truck, parameter_tile);

    private GeneratedPQuery() {
      super(PVisibility.PUBLIC);
    }

    @Override
    public String getFullyQualifiedName() {
      return "queries.agentIsDead";
    }

    @Override
    public List<String> getParameterNames() {
      return Arrays.asList("truck","tile");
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
          PVariable var_truck = body.getOrCreateVariableByName("truck");
          PVariable var_tile = body.getOrCreateVariableByName("tile");
          new TypeConstraint(body, Tuples.flatTupleOf(var_truck), new EClassTransitiveInstancesKey((EClass)getClassifierLiteral("https://mcmaster.ca/rl4mt/lake/metamodel", "Truck")));
          new TypeConstraint(body, Tuples.flatTupleOf(var_tile), new EClassTransitiveInstancesKey((EClass)getClassifierLiteral("https://mcmaster.ca/rl4mt/lake/metamodel", "HoleTile")));
          body.setSymbolicParameters(Arrays.<ExportedParameter>asList(
             new ExportedParameter(body, var_truck, parameter_truck),
             new ExportedParameter(body, var_tile, parameter_tile)
          ));
          // 	find truckOnTile(truck, tile)
          new PositivePatternCall(body, Tuples.flatTupleOf(var_truck, var_tile), TruckOnTile.instance().getInternalQueryRepresentation());
          bodies.add(body);
      }
      return bodies;
    }
  }
}

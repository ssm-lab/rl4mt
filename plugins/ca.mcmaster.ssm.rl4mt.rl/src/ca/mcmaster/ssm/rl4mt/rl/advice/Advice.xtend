package ca.mcmaster.ssm.rl4mt.rl.advice
import ca.mcmaster.ssm.rl4mt.rl.State
import org.eclipse.xtend.lib.annotations.Accessors

class Advice {
	@Accessors val State state
    @Accessors val int value

	new(State state, int value) {
		this.state = state
		this.value = value
	}
	
}
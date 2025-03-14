package ca.mcmaster.ssm.rl4mt.rl;

public class ActionResult {
    private MoveStrategy action;
    private double probability;
    private double[] probVector;

    public ActionResult(MoveStrategy action, double probability, double[] probVector) {
        this.action = action;
        this.probability = probability;
        this.probVector = probVector;
    }

    public MoveStrategy getAction(){
        return action;
    }

    public double getProbability() {
        return probability;
    }

    public double[] getProbVector() {
        return probVector;
    }
}

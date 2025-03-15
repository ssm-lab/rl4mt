package ca.mcmaster.ssm.rl4mt.rl;
import java.util.Random;
import java.util.ArrayList;
import java.util.List;

public class Policy {
    private Random random = new Random();
    private double[][] theta;
    private int numStates;
    private int numActions;
    private double gamma = 0.9;
    private double alpha = 0.01;

    public Policy (Environment environment) {
        System.out.println("POLICY CREATED...");
        this.numStates = environment.getNumStates();
        this.numActions = environment.getNumActions();
        this.theta = new double[numStates][numActions];

        //initialize matrix
        for (int i = 0; i < numStates; i++) {
            for (int j = 0; j < numActions; j++) {
                theta[i][j] = 0;
            }
        }
    }

    public void printMatrix() {
        System.out.println("\nPolicy Probabilities:");
        for (int i = 0; i < numStates; i++) {
            double[] probs = computeProbabilities(i);
            for (int j = 0; j < numActions; j++) {
                System.out.print(probs[j] + "\t");
            }
            System.out.println();
        }
    }

    public ActionResult chooseAction(int stateID) {
        double[] probabilities = computeProbabilities(stateID);
        double cumulative = 0.0;
        double randomNum = random.nextDouble();
        int actionChoice  = 0;
        double actionProb = 0.0;

        for (int i = 0; i < probabilities.length; i++) {
            cumulative += probabilities[i];
            if (randomNum < cumulative) {
                actionChoice = i;
                actionProb = probabilities[i];
                break;
            }      
        }

        MoveStrategy moveAction;
        switch (actionChoice) {
            case 0:
                moveAction = new MoveUp();
                break;
            case 1:
                moveAction = new MoveDown();
                break;
            case 2:
                moveAction = new MoveLeft();
                break;
            case 3:
                moveAction = new MoveRight();
                break;
            default:
                moveAction = new MoveUp();
                break;
        }
        return new ActionResult(moveAction, actionProb, probabilities);
    }
   
    private List<Double> calculateReturn(List<Integer> rewards) {
        int T = rewards.size(); 
        List<Double> returns = new ArrayList<>(T);
        double G = 0.0;
        
        for (int i = 0; i < T; i++) {
            returns.add(0.0);
        }

        for (int t = T - 1; t >= 0; t--) {
            G = rewards.get(t) + gamma * G;
            returns.set(t, G); 
        }

        return returns;
    }

    public void updatePolicy(List<Integer> epStates, List<MoveStrategy> epActions, 
                            List<double[]> epProbs, List<Integer> epRewards) {
        List<Double> epReturns = calculateReturn(epRewards);

        for (int t = 0; t < epRewards.size(); t++) {
            int state = epStates.get(t);
            MoveStrategy move = epActions.get(t);
            int actionIndex = moveStrategyToIndex(move);
            double[] probs = epProbs.get(t); 
            double actionReturn = epReturns.get(t);

            for (int a = 0; a < numActions; a++) {
                double indicator = (a == actionIndex) ? 1.0 : 0.0;
                theta[state][a] += alpha * actionReturn * (indicator - probs[a]);
            }

        }

    }

    private double[] computeProbabilities(int stateID) {
        double[] logits = theta[stateID];
        double maxLogit = Double.NEGATIVE_INFINITY;
        for (double val : logits) {
            if (val > maxLogit) {
                maxLogit = val;
            }
        }
        double sumExp = 0.0;
        double[] probs = new double[numActions];
        for (int i = 0; i < numActions; i++) {
            probs[i] = Math.exp(theta[stateID][i] - maxLogit);
            sumExp += probs[i];
        }
        for (int i = 0; i < numActions; i++) {
            probs[i] /= sumExp;
        }
        return probs;
    }
    
    private int moveStrategyToIndex(MoveStrategy move) {
        if (move instanceof MoveUp) {
            return 0;
        } else if (move instanceof MoveDown) {
            return 1;
        } else if (move instanceof MoveLeft) {
            return 2;
        } else if (move instanceof MoveRight) {
            return 3;
        } else {
            throw new IllegalArgumentException("Unknown MoveStrategy: " + move);
        }
    }
}

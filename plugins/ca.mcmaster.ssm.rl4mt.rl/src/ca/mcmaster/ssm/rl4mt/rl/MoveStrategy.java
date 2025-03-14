package ca.mcmaster.ssm.rl4mt.rl;

public interface MoveStrategy {
    void move();
}

class MoveUp implements MoveStrategy {
    @Override
    public void move() {
        System.out.println("Moving up...");
    }
}

class MoveDown implements MoveStrategy {
    @Override
    public void move() {
        System.out.println("Moving down...");
    }
}

class MoveLeft implements MoveStrategy {
    @Override
    public void move() {
        System.out.println("Moving left...");
    }
}

class MoveRight implements MoveStrategy {
    @Override
    public void move() {
        System.out.println("Moving right...");
    }
}
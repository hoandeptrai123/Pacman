package core.entity.ghost;

import core.graph.Node;

/**
 * Chase state - ghost uses its strategy to chase Pacman.
 */
public class ChaseState implements GhostState {
    private final GhostMovementStrategy strategy;
    
    public ChaseState(GhostMovementStrategy strategy) {
        this.strategy = strategy;
    }
    
    @Override
    public Node getTargetNode(GhostContext context) {
        return strategy.getTargetNode(context);
    }
    
    @Override
    public String getPathfindingAlgorithm() {
        return strategy.getPathfindingAlgorithm();
    }
    
    @Override
    public GhostState checkTransition(GhostContext context) {
        if (context.isPowerPelletActive()) {
            return new FrightenedState();
        }
        return this;
    }
}


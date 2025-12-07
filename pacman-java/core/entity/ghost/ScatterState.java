package core.entity.ghost;

import core.graph.Node;

/**
 * Scatter state - ghost moves to its corner.
 */
public class ScatterState implements GhostState {
    private final Node scatterTarget;
    
    public ScatterState(Node scatterTarget) {
        this.scatterTarget = scatterTarget;
    }
    
    @Override
    public Node getTargetNode(GhostContext context) {
        return scatterTarget;
    }
    
    @Override
    public String getPathfindingAlgorithm() {
        return "AStar";
    }
    
    @Override
    public GhostState checkTransition(GhostContext context) {
        if (context.isPowerPelletActive()) {
            return new FrightenedState();
        }
        // In real Pacman, scatter/chase alternates based on timer
        // For simplicity, we'll keep scatter for now
        return this;
    }
}


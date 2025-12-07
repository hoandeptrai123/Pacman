package core.entity.ghost;

import core.graph.Node;

/**
 * Eaten state - ghost returns to starting position.
 */
public class EatenState implements GhostState {
    private final Node startNode;
    
    public EatenState(Node startNode) {
        this.startNode = startNode;
    }
    
    @Override
    public Node getTargetNode(GhostContext context) {
        return startNode;
    }
    
    @Override
    public String getPathfindingAlgorithm() {
        return "Dijkstra"; // Use Dijkstra for reliable path to home
    }
    
    @Override
    public GhostState checkTransition(GhostContext context) {
        if (context.getGhostNode().equals(startNode)) {
            return new ChaseState(context.getGhost().getMovementStrategy());
        }
        return this;
    }
}


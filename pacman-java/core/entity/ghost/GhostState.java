package core.entity.ghost;

import core.graph.Node;

/**
 * State interface for Ghost behavior using State pattern.
 */
public interface GhostState {
    /**
     * Get the target node for pathfinding in this state.
     */
    Node getTargetNode(GhostContext context);
    
    /**
     * Get the pathfinding algorithm to use in this state.
     */
    String getPathfindingAlgorithm();
    
    /**
     * Check if this state should transition to another state.
     */
    GhostState checkTransition(GhostContext context);
}


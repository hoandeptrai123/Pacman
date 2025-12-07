package core.entity.ghost;

import core.graph.Node;

/**
 * Strategy interface for ghost movement behavior.
 * Each ghost type implements its own chase strategy.
 */
public interface GhostMovementStrategy {
    /**
     * Get the target node for this ghost's movement strategy.
     */
    Node getTargetNode(GhostContext context);
    
    /**
     * Get the pathfinding algorithm to use.
     */
    String getPathfindingAlgorithm();
}


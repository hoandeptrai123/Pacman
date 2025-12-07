package core.entity.ghost;

import core.graph.Node;

/**
 * Blinky (Red Ghost) - Directly chases Pacman.
 * Uses A* pathfinding for intelligent pursuit.
 */
public class BlinkyChaseStrategy implements GhostMovementStrategy {
    @Override
    public Node getTargetNode(GhostContext context) {
        // Directly target Pacman's position
        return context.getPacmanNode();
    }
    
    @Override
    public String getPathfindingAlgorithm() {
        return "AStar";
    }
}


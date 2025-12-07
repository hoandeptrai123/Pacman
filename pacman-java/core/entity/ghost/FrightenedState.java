package core.entity.ghost;

import core.graph.Node;
import java.util.List;
import java.util.Random;

/**
 * Frightened state - ghost runs away from Pacman.
 */
public class FrightenedState implements GhostState {
    private static final Random random = new Random();
    
    @Override
    public Node getTargetNode(GhostContext context) {
        // In frightened mode, pick a random nearby node
        List<Node> neighbors = context.getGhost().getGraph().getNeighbors(context.getGhostNode());
        if (neighbors.isEmpty()) {
            return context.getGhostNode();
        }
        return neighbors.get(random.nextInt(neighbors.size()));
    }
    
    @Override
    public String getPathfindingAlgorithm() {
        return "BFS"; // Simple pathfinding when frightened
    }
    
    @Override
    public GhostState checkTransition(GhostContext context) {
        if (!context.isPowerPelletActive()) {
            return new ChaseState(context.getGhost().getMovementStrategy());
        }
        return this;
    }
}


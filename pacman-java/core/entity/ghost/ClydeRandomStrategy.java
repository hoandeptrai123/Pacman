package core.entity.ghost;

import core.graph.Node;
import java.util.List;
import java.util.Random;

/**
 * Clyde (Orange Ghost) - Uses random movement when far from Pacman,
 * chases directly when close.
 */
public class ClydeRandomStrategy implements GhostMovementStrategy {
    private static final Random random = new Random();
    private static final int CHASE_DISTANCE = 8; // tiles
    
    @Override
    public Node getTargetNode(GhostContext context) {
        Node ghostNode = context.getGhostNode();
        Node pacmanNode = context.getPacmanNode();
        
        // Calculate Manhattan distance
        int distance = Math.abs(ghostNode.getGridX() - pacmanNode.getGridX()) +
                      Math.abs(ghostNode.getGridY() - pacmanNode.getGridY());
        
        if (distance < CHASE_DISTANCE) {
            // Chase Pacman when close
            return pacmanNode;
        } else {
            // Random movement when far
            List<Node> neighbors = context.getGhost().getGraph().getNeighbors(ghostNode);
            if (neighbors.isEmpty()) {
                return ghostNode;
            }
            return neighbors.get(random.nextInt(neighbors.size()));
        }
    }
    
    @Override
    public String getPathfindingAlgorithm() {
        return "BFS"; // Simple pathfinding for random behavior
    }
}


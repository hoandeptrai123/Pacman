package core.entity.ghost;

import core.graph.Node;
import utils.MapConfig;

/**
 * Pinky (Pink Ghost) - Ambushes Pacman by targeting 4 tiles ahead.
 * Predicts where Pacman will be.
 */
public class PinkyAmbushStrategy implements GhostMovementStrategy {
    @Override
    public Node getTargetNode(GhostContext context) {
        // Target 4 tiles ahead of Pacman in its current direction
        Node pacmanNode = context.getPacmanNode();
        int targetGridX = pacmanNode.getGridX();
        int targetGridY = pacmanNode.getGridY();
        
        char pacmanDirection = context.getPacman().getDirection();
        switch (pacmanDirection) {
            case 'U':
                targetGridY -= 4;
                break;
            case 'D':
                targetGridY += 4;
                break;
            case 'L':
                targetGridX -= 4;
                break;
            case 'R':
                targetGridX += 4;
                break;
        }
        
        // Clamp to map bounds
        targetGridX = Math.max(0, Math.min(MapConfig.COLUMN_COUNT - 1, targetGridX));
        targetGridY = Math.max(0, Math.min(MapConfig.ROW_COUNT - 1, targetGridY));
        
        Node target = context.getGhost().getGraph().getNode(targetGridX, targetGridY);
        if (target == null) {
            // Fallback to Pacman's position
            return pacmanNode;
        }
        return target;
    }
    
    @Override
    public String getPathfindingAlgorithm() {
        return "AStar";
    }
}


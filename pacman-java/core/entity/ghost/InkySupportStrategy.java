package core.entity.ghost;

import core.graph.Node;
import utils.MapConfig;

/**
 * Inky (Blue Ghost) - Uses a complex strategy involving Blinky's position.
 * Targets a point that is double the vector from Blinky to 2 tiles ahead of Pacman.
 */
public class InkySupportStrategy implements GhostMovementStrategy {
    private final Ghost blinky;
    
    public InkySupportStrategy(Ghost blinky) {
        this.blinky = blinky;
    }
    
    @Override
    public Node getTargetNode(GhostContext context) {
        // If Blinky is not available, fallback to Pacman's position
        if (blinky == null) {
            return context.getPacmanNode();
        }
        
        // Get point 2 tiles ahead of Pacman
        Node pacmanNode = context.getPacmanNode();
        int aheadX = pacmanNode.getGridX();
        int aheadY = pacmanNode.getGridY();
        
        char pacmanDirection = context.getPacman().getDirection();
        switch (pacmanDirection) {
            case 'U':
                aheadY -= 2;
                break;
            case 'D':
                aheadY += 2;
                break;
            case 'L':
                aheadX -= 2;
                break;
            case 'R':
                aheadX += 2;
                break;
        }
        
        // Get Blinky's position
        Node blinkyNode = blinky.getCurrentNode();
        if (blinkyNode == null) {
            return pacmanNode; // Fallback
        }
        
        // Calculate target: double the vector from Blinky to ahead point
        int targetX = aheadX + (aheadX - blinkyNode.getGridX());
        int targetY = aheadY + (aheadY - blinkyNode.getGridY());
        
        // Clamp to map bounds
        targetX = Math.max(0, Math.min(MapConfig.COLUMN_COUNT - 1, targetX));
        targetY = Math.max(0, Math.min(MapConfig.ROW_COUNT - 1, targetY));
        
        Node target = context.getGhost().getGraph().getNode(targetX, targetY);
        if (target == null) {
            return pacmanNode; // Fallback
        }
        return target;
    }
    
    @Override
    public String getPathfindingAlgorithm() {
        return "AStar";
    }
}


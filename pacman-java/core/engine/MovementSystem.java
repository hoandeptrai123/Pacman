package core.engine;

import core.entity.MovingEntity;
import core.entity.Pacman;
import core.entity.ghost.Ghost;
import utils.MapConfig;
import java.util.Set;

/**
 * Handles movement logic for all entities.
 */
public class MovementSystem {
    private final CollisionSystem collisionSystem;
    
    public MovementSystem(CollisionSystem collisionSystem) {
        this.collisionSystem = collisionSystem;
    }
    
    /**
     * Update Pacman's movement.
     */
    public void updatePacman(Pacman pacman) {
        // Check wall collision before moving
        if (!collisionSystem.checkWallCollision(pacman)) {
            pacman.move();
        }
        // If collision, don't move (velocity will be applied next frame if direction changes)
        
        // Handle wraparound (left/right edges)
        if (pacman.getX() < -MapConfig.TILE_SIZE) {
            pacman.setX(MapConfig.BOARD_WIDTH);
        } else if (pacman.getX() >= MapConfig.BOARD_WIDTH) {
            pacman.setX(-MapConfig.TILE_SIZE);
        }
        
        // Also check Y bounds (though map doesn't wrap vertically)
        if (pacman.getY() < 0) {
            pacman.setY(0);
        } else if (pacman.getY() + pacman.getHeight() >= MapConfig.BOARD_HEIGHT) {
            pacman.setY(MapConfig.BOARD_HEIGHT - pacman.getHeight());
        }
    }
    
    /**
     * Update ghost movement.
     */
    public void updateGhost(Ghost ghost) {
        // Check wall collision before moving
        if (!collisionSystem.checkWallCollision(ghost)) {
            ghost.move();
        }
        // If collision, don't move
        
        // Handle wraparound (left/right edges)
        if (ghost.getX() < -MapConfig.TILE_SIZE) {
            ghost.setX(MapConfig.BOARD_WIDTH);
        } else if (ghost.getX() >= MapConfig.BOARD_WIDTH) {
            ghost.setX(-MapConfig.TILE_SIZE);
        }
        
        // Also check Y bounds
        if (ghost.getY() < 0) {
            ghost.setY(0);
        } else if (ghost.getY() + ghost.getHeight() >= MapConfig.BOARD_HEIGHT) {
            ghost.setY(MapConfig.BOARD_HEIGHT - ghost.getHeight());
        }
    }
    
    /**
     * Update all ghosts.
     */
    public void updateGhosts(Set<Ghost> ghosts) {
        for (Ghost ghost : ghosts) {
            updateGhost(ghost);
        }
    }
}


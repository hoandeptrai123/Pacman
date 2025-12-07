package core.engine;

import core.entity.Entity;
import core.entity.MovingEntity;
import core.entity.Pacman;
import core.entity.ghost.Ghost;
import core.map.TileMapLoader;
import utils.MapConfig;
import java.util.Set;

/**
 * Handles all collision detection in the game.
 */
public class CollisionSystem {
    private final TileMapLoader tileMapLoader;
    
    public CollisionSystem(TileMapLoader tileMapLoader) {
        this.tileMapLoader = tileMapLoader;
    }
    
    /**
     * Check collision between two entities.
     */
    public boolean checkCollision(Entity a, Entity b) {
        return a.collidesWith(b);
    }
    
    /**
     * Check if entity collides with walls.
     * Checks the tiles the entity would occupy after movement.
     */
    public boolean checkWallCollision(MovingEntity entity) {
        // Calculate position after movement
        int nextX = entity.getX() + entity.getVelocityX();
        int nextY = entity.getY() + entity.getVelocityY();
        
        // Check bounds (allow wraparound)
        if (nextX < -MapConfig.TILE_SIZE || nextX >= MapConfig.BOARD_WIDTH + MapConfig.TILE_SIZE) {
            return false; // Out of bounds, will be handled by wraparound
        }
        if (nextY < 0 || nextY >= MapConfig.BOARD_HEIGHT) {
            return true; // Block vertical movement out of bounds
        }
        
        // Check multiple points of the entity for better collision detection
        // Top-left corner
        int gridX1 = nextX / MapConfig.TILE_SIZE;
        int gridY1 = nextY / MapConfig.TILE_SIZE;
        
        // Top-right corner
        int gridX2 = (nextX + entity.getWidth() - 1) / MapConfig.TILE_SIZE;
        int gridY2 = nextY / MapConfig.TILE_SIZE;
        
        // Bottom-left corner
        int gridX3 = nextX / MapConfig.TILE_SIZE;
        int gridY3 = (nextY + entity.getHeight() - 1) / MapConfig.TILE_SIZE;
        
        // Bottom-right corner
        int gridX4 = (nextX + entity.getWidth() - 1) / MapConfig.TILE_SIZE;
        int gridY4 = (nextY + entity.getHeight() - 1) / MapConfig.TILE_SIZE;
        
        // Center point
        int centerX = nextX + entity.getWidth() / 2;
        int centerY = nextY + entity.getHeight() / 2;
        int centerGridX = centerX / MapConfig.TILE_SIZE;
        int centerGridY = centerY / MapConfig.TILE_SIZE;
        
        // Check if any corner or center would be in a wall
        // Clamp grid coordinates to valid range
        int maxRow = tileMapLoader.getRowCount() - 1;
        int maxCol = tileMapLoader.getColumnCount() - 1;
        
        return (gridY1 >= 0 && gridY1 <= maxRow && gridX1 >= 0 && gridX1 <= maxCol && tileMapLoader.isWall(gridY1, gridX1)) ||
               (gridY2 >= 0 && gridY2 <= maxRow && gridX2 >= 0 && gridX2 <= maxCol && tileMapLoader.isWall(gridY2, gridX2)) ||
               (gridY3 >= 0 && gridY3 <= maxRow && gridX3 >= 0 && gridX3 <= maxCol && tileMapLoader.isWall(gridY3, gridX3)) ||
               (gridY4 >= 0 && gridY4 <= maxRow && gridX4 >= 0 && gridX4 <= maxCol && tileMapLoader.isWall(gridY4, gridX4)) ||
               (centerGridY >= 0 && centerGridY <= maxRow && centerGridX >= 0 && centerGridX <= maxCol && tileMapLoader.isWall(centerGridY, centerGridX));
    }
    
    /**
     * Handle Pacman-ghost collision.
     */
    public boolean handlePacmanGhostCollision(Pacman pacman, Set<Ghost> ghosts) {
        for (Ghost ghost : ghosts) {
            if (checkCollision(pacman, ghost)) {
                return true;
            }
        }
        return false;
    }
    
    /**
     * Find food at Pacman's position.
     */
    public Entity findFoodAtPosition(int x, int y, Set<Entity> foods) {
        // Check collision using bounding box
        for (Entity food : foods) {
            if (x < food.getX() + food.getWidth() &&
                x + MapConfig.TILE_SIZE > food.getX() &&
                y < food.getY() + food.getHeight() &&
                y + MapConfig.TILE_SIZE > food.getY()) {
                return food;
            }
        }
        return null;
    }
}


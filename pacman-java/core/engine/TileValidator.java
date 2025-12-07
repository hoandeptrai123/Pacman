package core.engine;

import core.map.TileMapLoader;
import utils.MapConfig;

/**
 * Validates tile positions and movement.
 */
public class TileValidator {
    private final TileMapLoader tileMapLoader;
    
    public TileValidator(TileMapLoader tileMapLoader) {
        this.tileMapLoader = tileMapLoader;
    }
    
    /**
     * Check if a position is valid (not a wall).
     */
    public boolean isValidPosition(int x, int y) {
        int gridX = x / MapConfig.TILE_SIZE;
        int gridY = y / MapConfig.TILE_SIZE;
        return tileMapLoader.isWalkable(gridY, gridX);
    }
    
    /**
     * Check if movement in a direction is valid.
     */
    public boolean canMove(int x, int y, char direction) {
        int gridX = x / MapConfig.TILE_SIZE;
        int gridY = y / MapConfig.TILE_SIZE;
        
        switch (direction) {
            case 'U':
                return tileMapLoader.isWalkable(gridY - 1, gridX);
            case 'D':
                return tileMapLoader.isWalkable(gridY + 1, gridX);
            case 'L':
                return tileMapLoader.isWalkable(gridY, gridX - 1);
            case 'R':
                return tileMapLoader.isWalkable(gridY, gridX + 1);
            default:
                return false;
        }
    }
    
    /**
     * Check bounds (for wraparound).
     */
    public boolean isOutOfBounds(int x, int y) {
        return x < 0 || x >= MapConfig.BOARD_WIDTH || 
               y < 0 || y >= MapConfig.BOARD_HEIGHT;
    }
}


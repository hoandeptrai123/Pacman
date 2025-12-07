package core.entity;

import utils.MapConfig;

/**
 * Represents a wall tile in the game.
 */
public class Wall extends Entity {
    public Wall(int x, int y) {
        super(x, y, MapConfig.TILE_SIZE, MapConfig.TILE_SIZE);
    }
}


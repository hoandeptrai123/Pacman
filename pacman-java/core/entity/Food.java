package core.entity;

import utils.MapConfig;

/**
 * Represents a food pellet in the game.
 */
public class Food extends Entity {
    public Food(int x, int y) {
        super(x, y, MapConfig.FOOD_SIZE, MapConfig.FOOD_SIZE);
    }
}


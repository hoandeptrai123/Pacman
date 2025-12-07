package utils;

/**
 * Configuration for map dimensions and tile settings.
 */
public class MapConfig {
    // Map dimensions
    public static final int ROW_COUNT = 21;
    public static final int COLUMN_COUNT = 19;
    public static final int TILE_SIZE = 32;
    
    // Calculated dimensions
    public static final int BOARD_WIDTH = COLUMN_COUNT * TILE_SIZE;
    public static final int BOARD_HEIGHT = ROW_COUNT * TILE_SIZE;
    
    // Tile map characters
    public static final char TILE_WALL = 'X';
    public static final char TILE_EMPTY = ' ';
    public static final char TILE_SKIP = 'O';
    public static final char TILE_PACMAN = 'P';
    public static final char TILE_BLUE_GHOST = 'b';
    public static final char TILE_ORANGE_GHOST = 'o';
    public static final char TILE_PINK_GHOST = 'p';
    public static final char TILE_RED_GHOST = 'r';
    public static final char TILE_POWER_PELLET = '*';
    
    // Food positioning (centered in tile)
    public static final int FOOD_SIZE = 4;
    public static final int FOOD_OFFSET = (TILE_SIZE - FOOD_SIZE) / 2;
    
    private MapConfig() {
        // Utility class - prevent instantiation
    }
}


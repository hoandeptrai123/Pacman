package utils;

/**
 * Central configuration for game constants and settings.
 * All magic numbers should be moved here for maintainability.
 */
public class GameConfig {
    // Game loop settings
    public static final int FPS = 20;
    public static final int FRAME_DELAY_MS = 1000 / FPS;
    
    // Game rules
    public static final int INITIAL_LIVES = 3;
    public static final int FOOD_SCORE = 10;
    public static final int POWER_PELLET_SCORE = 50;
    public static final int GHOST_SCORE = 200;
    
    // Movement settings
    public static final int MOVEMENT_SPEED = 8; // pixels per frame (tileSize/4)
    
    // Ghost behavior
    public static final int GHOST_SCATTER_DURATION = 7000; // milliseconds
    public static final int GHOST_CHASE_DURATION = 20000; // milliseconds
    public static final int GHOST_FRIGHTENED_DURATION = 5000; // milliseconds
    
    // Animation
    public static final int ANIMATION_FRAME_DELAY = 5; // frames per animation frame
    
    private GameConfig() {
        // Utility class - prevent instantiation
    }
}


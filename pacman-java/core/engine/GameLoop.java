package core.engine;

import core.entity.Entity;
import core.entity.Pacman;
import core.entity.ghost.Ghost;
import core.map.GraphBuilder;
import utils.GameConfig;
import utils.MapConfig;
import java.util.HashSet;
import java.util.Set;

/**
 * Main game loop that updates game state.
 */
public class GameLoop {
    private Pacman pacman;
    private Set<Ghost> ghosts;
    private Set<Entity> foods;
    private final CollisionSystem collisionSystem;
    private final MovementSystem movementSystem;
    private final GraphBuilder graphBuilder;
    
    private int score = 0;
    private int lives = GameConfig.INITIAL_LIVES;
    private boolean gameOver = false;
    private boolean powerPelletActive = false;
    private long gameTime = 0;
    private long powerPelletEndTime = 0;
    
    public GameLoop(CollisionSystem collisionSystem, MovementSystem movementSystem,
                   GraphBuilder graphBuilder) {
        this.collisionSystem = collisionSystem;
        this.movementSystem = movementSystem;
        this.graphBuilder = graphBuilder;
    }
    
    /**
     * Set entities (called after map loading).
     */
    public void setEntities(Pacman pacman, Set<Ghost> ghosts, Set<Entity> foods) {
        this.pacman = pacman;
        this.ghosts = ghosts;
        this.foods = foods;
    }
    
    /**
     * Update game state (called each frame).
     */
    public void update() {
        if (gameOver || pacman == null || ghosts == null || foods == null) {
            return;
        }
        
        gameTime += GameConfig.FRAME_DELAY_MS;
        
        // Update power pellet timer
        if (powerPelletActive && gameTime >= powerPelletEndTime) {
            powerPelletActive = false;
        }
        
        // Update Pacman
        movementSystem.updatePacman(pacman);
        
        // Update ghosts
        for (Ghost ghost : ghosts) {
            ghost.update(pacman, gameTime, powerPelletActive);
        }
        movementSystem.updateGhosts(ghosts);
        
        // Check Pacman-ghost collision
        if (collisionSystem.handlePacmanGhostCollision(pacman, ghosts)) {
            if (powerPelletActive) {
                // Ghost eaten - would need to implement eaten state properly
                // For now, just reset ghost
            } else {
                lives--;
                if (lives <= 0) {
                    gameOver = true;
                } else {
                    resetPositions();
                }
            }
        }
        
        // Check food collision
        Entity foodEaten = collisionSystem.findFoodAtPosition(
            pacman.getCenterX(), pacman.getCenterY(), foods);
        if (foodEaten != null) {
            foods.remove(foodEaten);
            score += GameConfig.FOOD_SCORE;
        }
    }
    
    /**
     * Reset all entity positions.
     */
    public void resetPositions() {
        pacman.reset();
        pacman.setDirection('R');
        for (Ghost ghost : ghosts) {
            ghost.reset();
        }
    }
    
    /**
     * Reset game state.
     */
    public void resetGame() {
        score = 0;
        lives = GameConfig.INITIAL_LIVES;
        gameOver = false;
        powerPelletActive = false;
        gameTime = 0;
        resetPositions();
    }
    
    // Getters
    public int getScore() { return score; }
    public int getLives() { return lives; }
    public boolean isGameOver() { return gameOver; }
    public boolean isPowerPelletActive() { return powerPelletActive; }
    public Set<Entity> getFoods() { return foods; }
    
    public void setPowerPelletActive(boolean active) {
        this.powerPelletActive = active;
        if (active) {
            this.powerPelletEndTime = gameTime + GameConfig.GHOST_FRIGHTENED_DURATION;
        }
    }
}


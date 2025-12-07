package ui.render;

import core.entity.Entity;
import core.entity.Pacman;
import core.entity.ghost.Ghost;
import core.engine.GameLoop;
import utils.MapConfig;
import java.awt.*;
import java.util.Set;

/**
 * Handles all rendering operations.
 * Separated from game logic.
 */
public class Renderer {
    private final SpriteManager spriteManager;
    
    public Renderer(SpriteManager spriteManager) {
        this.spriteManager = spriteManager;
    }
    
    /**
     * Render the entire game frame.
     */
    public void render(Graphics g, Pacman pacman, Set<Ghost> ghosts, 
                      Set<Entity> walls, Set<Entity> foods, GameLoop gameLoop) {
        // Clear screen
        g.setColor(Color.BLACK);
        g.fillRect(0, 0, MapConfig.BOARD_WIDTH, MapConfig.BOARD_HEIGHT);
        
        // Draw walls
        for (Entity wall : walls) {
            g.drawImage(spriteManager.getWallImage(), 
                       wall.getX(), wall.getY(), 
                       wall.getWidth(), wall.getHeight(), null);
        }
        
        // Draw food
        g.setColor(Color.WHITE);
        for (Entity food : foods) {
            g.fillRect(food.getX(), food.getY(), food.getWidth(), food.getHeight());
        }
        
        // Draw ghosts
        for (Ghost ghost : ghosts) {
            g.drawImage(ghost.getCurrentImage(), 
                       ghost.getX(), ghost.getY(), 
                       ghost.getWidth(), ghost.getHeight(), null);
        }
        
        // Draw Pacman
        g.drawImage(pacman.getCurrentImage(), 
                   pacman.getX(), pacman.getY(), 
                   pacman.getWidth(), pacman.getHeight(), null);
        
        // Draw UI
        drawUI(g, gameLoop);
    }
    
    private void drawUI(Graphics g, GameLoop gameLoop) {
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.PLAIN, 18));
        
        if (gameLoop.isGameOver()) {
            g.drawString("Game Over: " + gameLoop.getScore(), 
                        MapConfig.TILE_SIZE / 2, MapConfig.TILE_SIZE / 2);
        } else {
            g.drawString("x" + gameLoop.getLives() + " Score: " + gameLoop.getScore(), 
                        MapConfig.TILE_SIZE / 2, MapConfig.TILE_SIZE / 2);
        }
    }
}


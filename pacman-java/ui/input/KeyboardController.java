package ui.input;

import core.entity.Pacman;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

/**
 * Handles keyboard input for the game.
 */
public class KeyboardController implements KeyListener {
    private final Pacman pacman;
    private boolean gameOver;
    private Runnable onGameRestart;
    
    public KeyboardController(Pacman pacman) {
        this.pacman = pacman;
        this.gameOver = false;
    }
    
    public void setGameOver(boolean gameOver) {
        this.gameOver = gameOver;
    }
    
    public void setOnGameRestart(Runnable callback) {
        this.onGameRestart = callback;
    }
    
    @Override
    public void keyTyped(KeyEvent e) {
        // Not used
    }
    
    @Override
    public void keyPressed(KeyEvent e) {
        // Not used
    }
    
    @Override
    public void keyReleased(KeyEvent e) {
        if (gameOver) {
            if (onGameRestart != null) {
                onGameRestart.run();
            }
            return;
        }
        
        // Handle direction changes
        switch (e.getKeyCode()) {
            case KeyEvent.VK_UP:
                pacman.setDirection('U');
                break;
            case KeyEvent.VK_DOWN:
                pacman.setDirection('D');
                break;
            case KeyEvent.VK_LEFT:
                pacman.setDirection('L');
                break;
            case KeyEvent.VK_RIGHT:
                pacman.setDirection('R');
                break;
        }
    }
}


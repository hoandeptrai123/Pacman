package core.state;

import core.engine.GameLoop;

/**
 * Play state - normal gameplay.
 */
public class PlayState implements GameState {
    private final GameLoop gameLoop;
    
    public PlayState(GameLoop gameLoop) {
        this.gameLoop = gameLoop;
    }
    
    @Override
    public void enter() {
        // Resume game if paused
    }
    
    @Override
    public void update() {
        gameLoop.update();
    }
    
    @Override
    public void exit() {
        // Pause game
    }
    
    @Override
    public GameStateType getType() {
        return GameStateType.PLAY;
    }
}


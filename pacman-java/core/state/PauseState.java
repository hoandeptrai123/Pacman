package core.state;

/**
 * Pause state - game is paused.
 */
public class PauseState implements GameState {
    @Override
    public void enter() {
        // Game paused
    }
    
    @Override
    public void update() {
        // No updates while paused
    }
    
    @Override
    public void exit() {
        // Resume game
    }
    
    @Override
    public GameStateType getType() {
        return GameStateType.PAUSE;
    }
}


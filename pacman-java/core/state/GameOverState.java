package core.state;

/**
 * Game Over state - game has ended.
 */
public class GameOverState implements GameState {
    @Override
    public void enter() {
        // Game over
    }
    
    @Override
    public void update() {
        // No updates when game over
    }
    
    @Override
    public void exit() {
        // Reset game
    }
    
    @Override
    public GameStateType getType() {
        return GameStateType.GAME_OVER;
    }
}


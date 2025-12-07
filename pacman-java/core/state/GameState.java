package core.state;

/**
 * Base interface for game states.
 */
public interface GameState {
    void enter();
    void update();
    void exit();
    GameStateType getType();
}


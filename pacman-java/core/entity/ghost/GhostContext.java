package core.entity.ghost;

import core.entity.Pacman;
import core.entity.ghost.Ghost;
import core.graph.Node;

/**
 * Context information for ghost state decisions.
 */
public class GhostContext {
    private final Ghost ghost;
    private final Pacman pacman;
    private final Node ghostNode;
    private final Node pacmanNode;
    private long gameTime;
    private boolean powerPelletActive;
    
    public GhostContext(Ghost ghost, Pacman pacman, Node ghostNode, Node pacmanNode, 
                       long gameTime, boolean powerPelletActive) {
        this.ghost = ghost;
        this.pacman = pacman;
        this.ghostNode = ghostNode;
        this.pacmanNode = pacmanNode;
        this.gameTime = gameTime;
        this.powerPelletActive = powerPelletActive;
    }
    
    public Ghost getGhost() {
        return ghost;
    }
    
    public Pacman getPacman() {
        return pacman;
    }
    
    public Node getGhostNode() {
        return ghostNode;
    }
    
    public Node getPacmanNode() {
        return pacmanNode;
    }
    
    public long getGameTime() {
        return gameTime;
    }
    
    public boolean isPowerPelletActive() {
        return powerPelletActive;
    }
}


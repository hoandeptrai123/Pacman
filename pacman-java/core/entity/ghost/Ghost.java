package core.entity.ghost;

import core.entity.MovingEntity;
import core.graph.Graph;
import core.graph.Node;
import core.map.GraphBuilder;
import core.pathfinding.*;
import java.awt.Image;
import java.util.List;

/**
 * Abstract base class for all ghosts.
 * Implements state pattern for behavior and strategy pattern for movement.
 */
public abstract class Ghost extends MovingEntity {
    protected final Graph graph;
    protected final GraphBuilder graphBuilder;
    protected final Image normalImage;
    protected final Image scaredImage;
    protected Image currentImage;
    protected GhostState currentState;
    protected GhostMovementStrategy movementStrategy;
    protected Node currentTargetNode;
    protected List<Node> currentPath;
    protected int pathIndex;
    protected final Node startNode;
    protected final Node scatterTarget;
    
    public Ghost(int x, int y, int width, int height, 
                Graph graph, GraphBuilder graphBuilder,
                Image normalImage, Image scaredImage,
                Node startNode, Node scatterTarget,
                GhostMovementStrategy movementStrategy) {
        super(x, y, width, height);
        this.graph = graph;
        this.graphBuilder = graphBuilder;
        this.normalImage = normalImage;
        this.scaredImage = scaredImage;
        this.currentImage = normalImage;
        this.movementStrategy = movementStrategy;
        this.startNode = startNode;
        this.scatterTarget = scatterTarget;
        this.currentState = new ChaseState(movementStrategy);
        this.currentPath = List.of();
        this.pathIndex = 0;
    }
    
    public Graph getGraph() {
        return graph;
    }
    
    public GhostMovementStrategy getMovementStrategy() {
        return movementStrategy;
    }
    
    public Node getCurrentNode() {
        return graphBuilder.findNearestNode(graph, getCenterX(), getCenterY());
    }
    
    public Image getCurrentImage() {
        return currentImage;
    }
    
    /**
     * Update ghost state and pathfinding.
     */
    public void update(core.entity.Pacman pacman, long gameTime, boolean powerPelletActive) {
        Node ghostNode = getCurrentNode();
        Node pacmanNode = graphBuilder.findNearestNode(graph, pacman.getCenterX(), pacman.getCenterY());
        
        if (ghostNode == null || pacmanNode == null) {
            return;
        }
        
        GhostContext context = new GhostContext(this, pacman, ghostNode, pacmanNode, gameTime, powerPelletActive);
        
        // Check for state transition
        GhostState newState = currentState.checkTransition(context);
        if (newState != currentState) {
            currentState = newState;
            currentPath = List.of(); // Clear path on state change
            pathIndex = 0;
        }
        
        // Update image based on state
        if (currentState instanceof FrightenedState) {
            currentImage = scaredImage;
        } else {
            currentImage = normalImage;
        }
        
        // Update target and path
        Node target = currentState.getTargetNode(context);
        if (target == null) {
            target = ghostNode; // Fallback to current node
        }
        
        // Recompute path if:
        // 1. Target changed (different node)
        // 2. Path is empty
        // 3. Reached end of path
        // 4. Target is Pacman and we're far from current path target (Pacman moved significantly)
        boolean targetChanged = currentTargetNode == null || !target.equals(currentTargetNode);
        boolean pacmanMovedSignificantly = false;
        
        // If targeting Pacman directly, recompute more frequently
        if (target.equals(pacmanNode) && currentTargetNode != null && currentTargetNode.equals(pacmanNode)) {
            // Check if Pacman moved to a different node
            Node currentPathTarget = (pathIndex < currentPath.size()) ? 
                currentPath.get(Math.min(pathIndex, currentPath.size() - 1)) : null;
            if (currentPathTarget != null) {
                int distToPathTarget = Math.abs(pacmanNode.getGridX() - currentPathTarget.getGridX()) +
                                     Math.abs(pacmanNode.getGridY() - currentPathTarget.getGridY());
                // If Pacman is more than 2 tiles away from current path target, recompute
                pacmanMovedSignificantly = distToPathTarget > 2;
            }
        }
        
        if (targetChanged || currentPath.isEmpty() || pathIndex >= currentPath.size() || pacmanMovedSignificantly) {
            currentTargetNode = target;
            computePath(ghostNode, target);
            
            // If still no path, try to find any valid neighbor
            if (currentPath.isEmpty()) {
                List<Node> neighbors = graph.getNeighbors(ghostNode);
                if (!neighbors.isEmpty()) {
                    // Pick first neighbor as fallback
                    currentPath = List.of(neighbors.get(0));
                    pathIndex = 0;
                }
            }
        }
        
        // Follow path
        followPath();
    }
    
    /**
     * Compute path to target using appropriate algorithm.
     */
    private void computePath(Node start, Node target) {
        PathfindingAlgorithm algorithm = getPathfindingAlgorithm(currentState.getPathfindingAlgorithm());
        currentPath = algorithm.findPath(start, target);
        pathIndex = 0;
    }
    
    /**
     * Get pathfinding algorithm by name.
     */
    private PathfindingAlgorithm getPathfindingAlgorithm(String name) {
        switch (name) {
            case "BFS":
                return new BFS(graph);
            case "AStar":
                return new AStar(graph);
            case "Dijkstra":
                return new Dijkstra(graph);
            default:
                return new BFS(graph);
        }
    }
    
    /**
     * Follow the computed path.
     */
    private void followPath() {
        if (currentPath.isEmpty() || pathIndex >= currentPath.size()) {
            // No path, try to continue in current direction or pick random
            return;
        }
        
        Node targetNode = currentPath.get(pathIndex);
        int targetX = targetNode.getX();
        int targetY = targetNode.getY();
        
        int currentX = getCenterX();
        int currentY = getCenterY();
        
        // Check if we've reached the current node in the path
        int threshold = 12; // pixels - increased threshold for smoother movement
        if (Math.abs(currentX - targetX) < threshold && Math.abs(currentY - targetY) < threshold) {
            pathIndex++;
            if (pathIndex >= currentPath.size()) {
                // Reached destination, will recompute path next frame
                return;
            }
            targetNode = currentPath.get(pathIndex);
        }
        
        // Determine direction to next node
        int dx = targetNode.getX() - currentX;
        int dy = targetNode.getY() - currentY;
        
        // Only change direction if there's significant difference
        if (Math.abs(dx) > Math.abs(dy)) {
            if (Math.abs(dx) > 4) { // Only change if meaningful distance
                setDirection(dx > 0 ? 'R' : 'L');
            }
        } else {
            if (Math.abs(dy) > 4) { // Only change if meaningful distance
                setDirection(dy > 0 ? 'D' : 'U');
            }
        }
    }
}


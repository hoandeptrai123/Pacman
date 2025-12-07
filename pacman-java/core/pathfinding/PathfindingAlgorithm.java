package core.pathfinding;

import core.graph.Node;
import java.util.List;

/**
 * Interface for pathfinding algorithms.
 */
public interface PathfindingAlgorithm {
    /**
     * Find a path from start to target node.
     * @return List of nodes representing the path, or empty list if no path exists.
     */
    List<Node> findPath(Node start, Node target);
}


package core.pathfinding;

import core.graph.Graph;
import core.graph.Node;
import java.util.*;

/**
 * Breadth-First Search pathfinding algorithm.
 * Guarantees shortest path in unweighted graphs.
 * Uses Queue data structure.
 */
public class BFS implements PathfindingAlgorithm {
    private final Graph graph;
    
    public BFS(Graph graph) {
        this.graph = graph;
    }
    
    @Override
    public List<Node> findPath(Node start, Node target) {
        if (start == null || target == null || !graph.containsNode(start) || !graph.containsNode(target)) {
            return Collections.emptyList();
        }
        
        if (start.equals(target)) {
            return Collections.singletonList(start);
        }
        
        Queue<Node> queue = new LinkedList<>();
        Map<Node, Node> parentMap = new HashMap<>();
        Set<Node> visited = new HashSet<>();
        
        queue.offer(start);
        visited.add(start);
        
        while (!queue.isEmpty()) {
            Node current = queue.poll();
            
            if (current.equals(target)) {
                return reconstructPath(parentMap, start, target);
            }
            
            for (Node neighbor : graph.getNeighbors(current)) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    parentMap.put(neighbor, current);
                    queue.offer(neighbor);
                }
            }
        }
        
        return Collections.emptyList(); // No path found
    }
    
    private List<Node> reconstructPath(Map<Node, Node> parentMap, Node start, Node target) {
        List<Node> path = new LinkedList<>();
        Node current = target;
        
        while (current != null) {
            path.add(0, current);
            current = parentMap.get(current);
        }
        
        return path;
    }
}


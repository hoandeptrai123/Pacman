package core.pathfinding;

import core.graph.Graph;
import core.graph.Node;
import java.util.*;

/**
 * A* pathfinding algorithm.
 * Uses heuristic function (Manhattan distance) for intelligent pathfinding.
 * Uses PriorityQueue for efficient node exploration.
 */
public class AStar implements PathfindingAlgorithm {
    private final Graph graph;
    
    public AStar(Graph graph) {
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
        
        PriorityQueue<AStarNode> openSet = new PriorityQueue<>(Comparator.comparingDouble(n -> n.fCost));
        Map<Node, Node> cameFrom = new HashMap<>();
        Map<Node, Double> gScore = new HashMap<>();
        Map<Node, Double> fScore = new HashMap<>();
        Set<Node> closedSet = new HashSet<>();
        
        gScore.put(start, 0.0);
        fScore.put(start, heuristic(start, target));
        openSet.offer(new AStarNode(start, fScore.get(start)));
        
        while (!openSet.isEmpty()) {
            AStarNode current = openSet.poll();
            Node currentNode = current.node;
            
            if (closedSet.contains(currentNode)) {
                continue;
            }
            
            closedSet.add(currentNode);
            
            if (currentNode.equals(target)) {
                return reconstructPath(cameFrom, start, target);
            }
            
            for (Node neighbor : graph.getNeighbors(currentNode)) {
                if (closedSet.contains(neighbor)) {
                    continue;
                }
                
                double tentativeGScore = gScore.get(currentNode) + graph.getEdgeCost(currentNode, neighbor);
                
                if (!gScore.containsKey(neighbor) || tentativeGScore < gScore.get(neighbor)) {
                    cameFrom.put(neighbor, currentNode);
                    gScore.put(neighbor, tentativeGScore);
                    fScore.put(neighbor, tentativeGScore + heuristic(neighbor, target));
                    openSet.offer(new AStarNode(neighbor, fScore.get(neighbor)));
                }
            }
        }
        
        return Collections.emptyList(); // No path found
    }
    
    private double heuristic(Node a, Node b) {
        // Manhattan distance
        return Math.abs(a.getGridX() - b.getGridX()) + Math.abs(a.getGridY() - b.getGridY());
    }
    
    private List<Node> reconstructPath(Map<Node, Node> cameFrom, Node start, Node target) {
        List<Node> path = new LinkedList<>();
        Node current = target;
        
        while (current != null) {
            path.add(0, current);
            current = cameFrom.get(current);
        }
        
        return path;
    }
    
    private static class AStarNode {
        final Node node;
        final double fCost;
        
        AStarNode(Node node, double fCost) {
            this.node = node;
            this.fCost = fCost;
        }
    }
}


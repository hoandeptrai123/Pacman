package core.pathfinding;

import core.graph.Graph;
import core.graph.Node;
import java.util.*;

/**
 * Dijkstra's algorithm for uniform-cost pathfinding.
 * Finds shortest path in weighted graphs.
 * Uses PriorityQueue for efficient node exploration.
 */
public class Dijkstra implements PathfindingAlgorithm {
    private final Graph graph;
    
    public Dijkstra(Graph graph) {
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
        
        PriorityQueue<DijkstraNode> priorityQueue = new PriorityQueue<>(Comparator.comparingDouble(n -> n.distance));
        Map<Node, Double> distances = new HashMap<>();
        Map<Node, Node> previous = new HashMap<>();
        Set<Node> visited = new HashSet<>();
        
        distances.put(start, 0.0);
        priorityQueue.offer(new DijkstraNode(start, 0.0));
        
        while (!priorityQueue.isEmpty()) {
            DijkstraNode current = priorityQueue.poll();
            Node currentNode = current.node;
            
            if (visited.contains(currentNode)) {
                continue;
            }
            
            visited.add(currentNode);
            
            if (currentNode.equals(target)) {
                return reconstructPath(previous, start, target);
            }
            
            for (Node neighbor : graph.getNeighbors(currentNode)) {
                if (visited.contains(neighbor)) {
                    continue;
                }
                
                double edgeCost = graph.getEdgeCost(currentNode, neighbor);
                double newDistance = distances.get(currentNode) + edgeCost;
                
                if (!distances.containsKey(neighbor) || newDistance < distances.get(neighbor)) {
                    distances.put(neighbor, newDistance);
                    previous.put(neighbor, currentNode);
                    priorityQueue.offer(new DijkstraNode(neighbor, newDistance));
                }
            }
        }
        
        return Collections.emptyList(); // No path found
    }
    
    private List<Node> reconstructPath(Map<Node, Node> previous, Node start, Node target) {
        List<Node> path = new LinkedList<>();
        Node current = target;
        
        while (current != null) {
            path.add(0, current);
            current = previous.get(current);
        }
        
        return path;
    }
    
    private static class DijkstraNode {
        final Node node;
        final double distance;
        
        DijkstraNode(Node node, double distance) {
            this.node = node;
            this.distance = distance;
        }
    }
}


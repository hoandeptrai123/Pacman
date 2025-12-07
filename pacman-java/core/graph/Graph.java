package core.graph;

import java.util.*;

/**
 * Graph data structure using adjacency list representation.
 * Used for pathfinding and navigation in the Pacman maze.
 */
public class Graph {
    private final Map<Node, List<Edge>> adjacencyList;
    private final Map<String, Node> nodeMap; // Key: "gridX,gridY"
    
    public Graph() {
        this.adjacencyList = new HashMap<>();
        this.nodeMap = new HashMap<>();
    }
    
    /**
     * Add a node to the graph.
     */
    public void addNode(Node node) {
        if (!adjacencyList.containsKey(node)) {
            adjacencyList.put(node, new ArrayList<>());
            String key = node.getGridX() + "," + node.getGridY();
            nodeMap.put(key, node);
        }
    }
    
    /**
     * Add an edge between two nodes (bidirectional).
     */
    public void addEdge(Node from, Node to, double cost) {
        addNode(from);
        addNode(to);
        adjacencyList.get(from).add(new Edge(to, cost));
        adjacencyList.get(to).add(new Edge(from, cost));
    }
    
    /**
     * Add an edge with default cost of 1.0.
     */
    public void addEdge(Node from, Node to) {
        addEdge(from, to, 1.0);
    }
    
    /**
     * Get all neighbors of a node.
     * This is the core API for pathfinding algorithms.
     */
    public List<Node> getNeighbors(Node node) {
        List<Node> neighbors = new ArrayList<>();
        List<Edge> edges = adjacencyList.get(node);
        if (edges != null) {
            for (Edge edge : edges) {
                neighbors.add(edge.getTarget());
            }
        }
        return neighbors;
    }
    
    /**
     * Get edges from a node (includes cost information).
     */
    public List<Edge> getEdges(Node node) {
        return new ArrayList<>(adjacencyList.getOrDefault(node, Collections.emptyList()));
    }
    
    /**
     * Get a node by its grid coordinates.
     */
    public Node getNode(int gridX, int gridY) {
        String key = gridX + "," + gridY;
        return nodeMap.get(key);
    }
    
    /**
     * Get all nodes in the graph.
     */
    public Set<Node> getAllNodes() {
        return new HashSet<>(adjacencyList.keySet());
    }
    
    /**
     * Check if a node exists in the graph.
     */
    public boolean containsNode(Node node) {
        return adjacencyList.containsKey(node);
    }
    
    /**
     * Get the cost to move from one node to another.
     */
    public double getEdgeCost(Node from, Node to) {
        List<Edge> edges = adjacencyList.get(from);
        if (edges != null) {
            for (Edge edge : edges) {
                if (edge.getTarget().equals(to)) {
                    return edge.getCost();
                }
            }
        }
        return Double.POSITIVE_INFINITY;
    }
}


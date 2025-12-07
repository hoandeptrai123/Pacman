package core.graph;

/**
 * Represents an edge between two nodes in the graph.
 * Contains the target node and the cost to traverse this edge.
 */
public class Edge {
    private final Node target;
    private final double cost;
    
    public Edge(Node target, double cost) {
        this.target = target;
        this.cost = cost;
    }
    
    public Edge(Node target) {
        this(target, 1.0);
    }
    
    public Node getTarget() {
        return target;
    }
    
    public double getCost() {
        return cost;
    }
}


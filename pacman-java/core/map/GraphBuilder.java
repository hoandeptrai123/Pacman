package core.map;

import core.graph.Graph;
import core.graph.Node;
import utils.MapConfig;

/**
 * Builds a graph representation from the tile map.
 * Creates nodes at walkable positions and connects them with edges.
 */
public class GraphBuilder {
    private final TileMapLoader tileMapLoader;
    
    public GraphBuilder(TileMapLoader tileMapLoader) {
        this.tileMapLoader = tileMapLoader;
    }
    
    /**
     * Build a graph from the tile map.
     * Creates nodes at all walkable positions and connects adjacent walkable tiles.
     */
    public Graph buildGraph() {
        Graph graph = new Graph();
        
        for (int row = 0; row < tileMapLoader.getRowCount(); row++) {
            for (int col = 0; col < tileMapLoader.getColumnCount(); col++) {
                if (tileMapLoader.isWalkable(row, col)) {
                    Node node = createNode(col, row);
                    graph.addNode(node);
                    
                    // Connect to adjacent walkable nodes
                    connectAdjacentNodes(graph, node, row, col);
                }
            }
        }
        
        return graph;
    }
    
    /**
     * Create a node from grid coordinates.
     */
    private Node createNode(int gridX, int gridY) {
        int x = gridX * MapConfig.TILE_SIZE + MapConfig.TILE_SIZE / 2;
        int y = gridY * MapConfig.TILE_SIZE + MapConfig.TILE_SIZE / 2;
        return new Node(x, y, gridX, gridY);
    }
    
    /**
     * Connect a node to its adjacent walkable neighbors.
     */
    private void connectAdjacentNodes(Graph graph, Node node, int row, int col) {
        // Check four directions: up, down, left, right
        int[][] directions = {{0, -1}, {0, 1}, {-1, 0}, {1, 0}};
        
        for (int[] dir : directions) {
            int newRow = row + dir[1];
            int newCol = col + dir[0];
            
            if (tileMapLoader.isWalkable(newRow, newCol)) {
                Node neighbor = graph.getNode(newCol, newRow);
                if (neighbor == null) {
                    neighbor = createNode(newCol, newRow);
                    graph.addNode(neighbor);
                }
                graph.addEdge(node, neighbor);
            }
        }
    }
    
    /**
     * Get a node at specific grid coordinates.
     */
    public Node getNodeAt(Graph graph, int gridX, int gridY) {
        return graph.getNode(gridX, gridY);
    }
    
    /**
     * Find the nearest node to a pixel position.
     */
    public Node findNearestNode(Graph graph, int pixelX, int pixelY) {
        Node nearest = null;
        double minDistance = Double.MAX_VALUE;
        
        for (Node node : graph.getAllNodes()) {
            double distance = Math.sqrt(
                Math.pow(node.getX() - pixelX, 2) + 
                Math.pow(node.getY() - pixelY, 2)
            );
            if (distance < minDistance) {
                minDistance = distance;
                nearest = node;
            }
        }
        
        return nearest;
    }
}


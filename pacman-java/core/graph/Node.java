package core.graph;

import java.util.Objects;

/**
 * Represents a node in the game graph.
 * Each node corresponds to a walkable position in the maze.
 */
public class Node {
    private final int x;
    private final int y;
    private final int gridX;
    private final int gridY;
    
    public Node(int x, int y, int gridX, int gridY) {
        this.x = x;
        this.y = y;
        this.gridX = gridX;
        this.gridY = gridY;
    }
    
    public int getX() {
        return x;
    }
    
    public int getY() {
        return y;
    }
    
    public int getGridX() {
        return gridX;
    }
    
    public int getGridY() {
        return gridY;
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Node node = (Node) o;
        return x == node.x && y == node.y;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }
    
    @Override
    public String toString() {
        return "Node(" + gridX + "," + gridY + ")";
    }
}


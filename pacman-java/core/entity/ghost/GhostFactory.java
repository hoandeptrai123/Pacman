package core.entity.ghost;

import core.graph.Graph;
import core.graph.Node;
import core.map.GraphBuilder;
import utils.MapConfig;
import java.awt.Image;

/**
 * Factory for creating ghost instances.
 * Implements Factory pattern.
 */
public class GhostFactory {
    private final Graph graph;
    private final GraphBuilder graphBuilder;
    
    public GhostFactory(Graph graph, GraphBuilder graphBuilder) {
        this.graph = graph;
        this.graphBuilder = graphBuilder;
    }
    
    /**
     * Create a ghost based on type and position.
     */
    public Ghost createGhost(char ghostType, int gridX, int gridY,
                            Image normalImage, Image scaredImage,
                            Node scatterTarget) {
        int x = gridX * MapConfig.TILE_SIZE;
        int y = gridY * MapConfig.TILE_SIZE;
        Node startNode = graph.getNode(gridX, gridY);
        
        if (startNode == null) {
            startNode = graphBuilder.getNodeAt(graph, gridX, gridY);
        }
        
        switch (ghostType) {
            case MapConfig.TILE_RED_GHOST:
                return new Blinky(x, y, MapConfig.TILE_SIZE, MapConfig.TILE_SIZE,
                                 graph, graphBuilder, normalImage, scaredImage,
                                 startNode, scatterTarget);
            case MapConfig.TILE_PINK_GHOST:
                return new Pinky(x, y, MapConfig.TILE_SIZE, MapConfig.TILE_SIZE,
                               graph, graphBuilder, normalImage, scaredImage,
                               startNode, scatterTarget);
            case MapConfig.TILE_BLUE_GHOST:
                // Inky needs Blinky reference - will be set later
                return new Inky(x, y, MapConfig.TILE_SIZE, MapConfig.TILE_SIZE,
                               graph, graphBuilder, normalImage, scaredImage,
                               startNode, scatterTarget, null);
            case MapConfig.TILE_ORANGE_GHOST:
                return new Clyde(x, y, MapConfig.TILE_SIZE, MapConfig.TILE_SIZE,
                               graph, graphBuilder, normalImage, scaredImage,
                               startNode, scatterTarget);
            default:
                throw new IllegalArgumentException("Unknown ghost type: " + ghostType);
        }
    }
    
    /**
     * Set Blinky reference for Inky (needed for Inky's strategy).
     */
    public void setBlinkyForInky(Inky inky, Blinky blinky) {
        // Inky's strategy needs Blinky, but we set it in constructor
        // This method is here for potential future use
    }
}


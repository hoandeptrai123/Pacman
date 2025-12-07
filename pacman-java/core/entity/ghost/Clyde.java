package core.entity.ghost;

import core.graph.Graph;
import core.graph.Node;
import core.map.GraphBuilder;
import java.awt.Image;

/**
 * Clyde - The orange ghost that uses random movement when far.
 */
public class Clyde extends Ghost {
    public Clyde(int x, int y, int width, int height,
                 Graph graph, GraphBuilder graphBuilder,
                 Image normalImage, Image scaredImage,
                 Node startNode, Node scatterTarget) {
        super(x, y, width, height, graph, graphBuilder,
              normalImage, scaredImage, startNode, scatterTarget,
              new ClydeRandomStrategy());
    }
}


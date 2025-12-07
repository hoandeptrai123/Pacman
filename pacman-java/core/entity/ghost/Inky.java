package core.entity.ghost;

import core.graph.Graph;
import core.graph.Node;
import core.map.GraphBuilder;
import java.awt.Image;

/**
 * Inky - The blue ghost that uses a support strategy.
 */
public class Inky extends Ghost {
    public Inky(int x, int y, int width, int height,
                Graph graph, GraphBuilder graphBuilder,
                Image normalImage, Image scaredImage,
                Node startNode, Node scatterTarget,
                Ghost blinky) {
        super(x, y, width, height, graph, graphBuilder,
              normalImage, scaredImage, startNode, scatterTarget,
              new InkySupportStrategy(blinky));
    }
}


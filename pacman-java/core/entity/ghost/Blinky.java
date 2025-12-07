package core.entity.ghost;

import core.graph.Graph;
import core.graph.Node;
import core.map.GraphBuilder;
import java.awt.Image;

/**
 * Blinky - The red ghost that directly chases Pacman.
 */
public class Blinky extends Ghost {
    public Blinky(int x, int y, int width, int height,
                  Graph graph, GraphBuilder graphBuilder,
                  Image normalImage, Image scaredImage,
                  Node startNode, Node scatterTarget) {
        super(x, y, width, height, graph, graphBuilder,
              normalImage, scaredImage, startNode, scatterTarget,
              new BlinkyChaseStrategy());
    }
}


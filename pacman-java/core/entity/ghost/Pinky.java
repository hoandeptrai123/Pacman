package core.entity.ghost;

import core.graph.Graph;
import core.graph.Node;
import core.map.GraphBuilder;
import java.awt.Image;

/**
 * Pinky - The pink ghost that ambushes Pacman.
 */
public class Pinky extends Ghost {
    public Pinky(int x, int y, int width, int height,
                 Graph graph, GraphBuilder graphBuilder,
                 Image normalImage, Image scaredImage,
                 Node startNode, Node scatterTarget) {
        super(x, y, width, height, graph, graphBuilder,
              normalImage, scaredImage, startNode, scatterTarget,
              new PinkyAmbushStrategy());
    }
}


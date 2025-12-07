package ui.render;

import java.awt.Image;
import javax.swing.ImageIcon;

/**
 * Manages sprite loading and caching.
 */
public class SpriteManager {
    private Image wallImage;
    private Image blueGhostImage;
    private Image orangeGhostImage;
    private Image pinkGhostImage;
    private Image redGhostImage;
    private Image scaredGhostImage;
    private Image pacmanUpImage;
    private Image pacmanDownImage;
    private Image pacmanLeftImage;
    private Image pacmanRightImage;
    private Image cherryImage;
    private Image powerFoodImage;
    
    public SpriteManager() {
        loadSprites();
    }
    
    private void loadSprites() {
        // Load sprites using the same approach as original code
        // Sprites are in the pacman-java root directory
        // We use the class loader to find resources relative to the classpath root
        try {
            // Try loading from classpath root first (standard approach)
            ClassLoader classLoader = getClass().getClassLoader();
            wallImage = new ImageIcon(classLoader.getResource("wall.png")).getImage();
            blueGhostImage = new ImageIcon(classLoader.getResource("blueGhost.png")).getImage();
            orangeGhostImage = new ImageIcon(classLoader.getResource("orangeGhost.png")).getImage();
            pinkGhostImage = new ImageIcon(classLoader.getResource("pinkGhost.png")).getImage();
            redGhostImage = new ImageIcon(classLoader.getResource("redGhost.png")).getImage();
            scaredGhostImage = new ImageIcon(classLoader.getResource("scaredGhost.png")).getImage();
            pacmanUpImage = new ImageIcon(classLoader.getResource("pacmanUp.png")).getImage();
            pacmanDownImage = new ImageIcon(classLoader.getResource("pacmanDown.png")).getImage();
            pacmanLeftImage = new ImageIcon(classLoader.getResource("pacmanLeft.png")).getImage();
            pacmanRightImage = new ImageIcon(classLoader.getResource("pacmanRight.png")).getImage();
            cherryImage = new ImageIcon(classLoader.getResource("cherry.png")).getImage();
            powerFoodImage = new ImageIcon(classLoader.getResource("powerFood.png")).getImage();
        } catch (Exception e) {
            // Fallback: try relative to this class (original approach)
            try {
                wallImage = new ImageIcon(getClass().getResource("../../wall.png")).getImage();
                blueGhostImage = new ImageIcon(getClass().getResource("../../blueGhost.png")).getImage();
                orangeGhostImage = new ImageIcon(getClass().getResource("../../orangeGhost.png")).getImage();
                pinkGhostImage = new ImageIcon(getClass().getResource("../../pinkGhost.png")).getImage();
                redGhostImage = new ImageIcon(getClass().getResource("../../redGhost.png")).getImage();
                scaredGhostImage = new ImageIcon(getClass().getResource("../../scaredGhost.png")).getImage();
                pacmanUpImage = new ImageIcon(getClass().getResource("../../pacmanUp.png")).getImage();
                pacmanDownImage = new ImageIcon(getClass().getResource("../../pacmanDown.png")).getImage();
                pacmanLeftImage = new ImageIcon(getClass().getResource("../../pacmanLeft.png")).getImage();
                pacmanRightImage = new ImageIcon(getClass().getResource("../../pacmanRight.png")).getImage();
                cherryImage = new ImageIcon(getClass().getResource("../../cherry.png")).getImage();
                powerFoodImage = new ImageIcon(getClass().getResource("../../powerFood.png")).getImage();
            } catch (Exception e2) {
                System.err.println("Error loading sprites: " + e2.getMessage());
                e2.printStackTrace();
            }
        }
    }
    
    // Getters
    public Image getWallImage() { return wallImage; }
    public Image getBlueGhostImage() { return blueGhostImage; }
    public Image getOrangeGhostImage() { return orangeGhostImage; }
    public Image getPinkGhostImage() { return pinkGhostImage; }
    public Image getRedGhostImage() { return redGhostImage; }
    public Image getScaredGhostImage() { return scaredGhostImage; }
    public Image getPacmanUpImage() { return pacmanUpImage; }
    public Image getPacmanDownImage() { return pacmanDownImage; }
    public Image getPacmanLeftImage() { return pacmanLeftImage; }
    public Image getPacmanRightImage() { return pacmanRightImage; }
    public Image getCherryImage() { return cherryImage; }
    public Image getPowerFoodImage() { return powerFoodImage; }
}


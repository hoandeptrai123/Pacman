package core.entity;

import java.awt.Image;

/**
 * Represents the Pacman player entity.
 */
public class Pacman extends MovingEntity {
    private Image currentImage;
    private Image upImage;
    private Image downImage;
    private Image leftImage;
    private Image rightImage;
    
    public Pacman(int x, int y, int width, int height, 
                  Image upImage, Image downImage, Image leftImage, Image rightImage) {
        super(x, y, width, height);
        this.upImage = upImage;
        this.downImage = downImage;
        this.leftImage = leftImage;
        this.rightImage = rightImage;
        this.currentImage = rightImage;
    }
    
    public Image getCurrentImage() {
        return currentImage;
    }
    
    @Override
    public void setDirection(char newDirection) {
        super.setDirection(newDirection);
        updateImage();
    }
    
    private void updateImage() {
        switch (direction) {
            case 'U':
                currentImage = upImage;
                break;
            case 'D':
                currentImage = downImage;
                break;
            case 'L':
                currentImage = leftImage;
                break;
            case 'R':
                currentImage = rightImage;
                break;
        }
    }
}


package core.entity;

/**
 * Base class for all game entities.
 * Provides position and basic properties.
 */
public abstract class Entity {
    protected int x;
    protected int y;
    protected int width;
    protected int height;
    protected final int startX;
    protected final int startY;
    
    public Entity(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.startX = x;
        this.startY = y;
    }
    
    public int getX() {
        return x;
    }
    
    public int getY() {
        return y;
    }
    
    public int getWidth() {
        return width;
    }
    
    public int getHeight() {
        return height;
    }
    
    public int getStartX() {
        return startX;
    }
    
    public int getStartY() {
        return startY;
    }
    
    public int getCenterX() {
        return x + width / 2;
    }
    
    public int getCenterY() {
        return y + height / 2;
    }
    
    /**
     * Set X position.
     */
    public void setX(int x) {
        this.x = x;
    }
    
    /**
     * Set Y position.
     */
    public void setY(int y) {
        this.y = y;
    }
    
    /**
     * Reset entity to its starting position.
     */
    public void reset() {
        this.x = startX;
        this.y = startY;
    }
    
    /**
     * Check collision with another entity.
     */
    public boolean collidesWith(Entity other) {
        return x < other.x + other.width &&
               x + width > other.x &&
               y < other.y + other.height &&
               y + height > other.y;
    }
}


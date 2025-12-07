package core.entity;

import utils.GameConfig;

/**
 * Base class for entities that can move.
 * Handles velocity and direction.
 */
public abstract class MovingEntity extends Entity {
    protected int velocityX;
    protected int velocityY;
    protected char direction; // 'U', 'D', 'L', 'R'
    
    public MovingEntity(int x, int y, int width, int height) {
        super(x, y, width, height);
        this.velocityX = 0;
        this.velocityY = 0;
        this.direction = 'U';
    }
    
    public int getVelocityX() {
        return velocityX;
    }
    
    public int getVelocityY() {
        return velocityY;
    }
    
    public char getDirection() {
        return direction;
    }
    
    /**
     * Update velocity based on direction.
     */
    protected void updateVelocity() {
        switch (direction) {
            case 'U':
                velocityX = 0;
                velocityY = -GameConfig.MOVEMENT_SPEED;
                break;
            case 'D':
                velocityX = 0;
                velocityY = GameConfig.MOVEMENT_SPEED;
                break;
            case 'L':
                velocityX = -GameConfig.MOVEMENT_SPEED;
                velocityY = 0;
                break;
            case 'R':
                velocityX = GameConfig.MOVEMENT_SPEED;
                velocityY = 0;
                break;
            default:
                velocityX = 0;
                velocityY = 0;
        }
    }
    
    /**
     * Set direction and update velocity.
     */
    public void setDirection(char newDirection) {
        this.direction = newDirection;
        updateVelocity();
    }
    
    /**
     * Move the entity by its velocity.
     */
    public void move() {
        this.x += velocityX;
        this.y += velocityY;
    }
    
    /**
     * Move the entity back (undo last move).
     */
    public void moveBack() {
        this.x -= velocityX;
        this.y -= velocityY;
    }
    
    @Override
    public void reset() {
        super.reset();
        this.velocityX = 0;
        this.velocityY = 0;
    }
}


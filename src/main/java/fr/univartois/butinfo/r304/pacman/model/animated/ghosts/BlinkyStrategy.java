package fr.univartois.butinfo.r304.pacman.model.animated.ghosts;

import fr.univartois.butinfo.r304.pacman.model.PacmanGame;

/**
 * Blinky strategy implementation for ghost movement.
 * This ghost directly chases Pac-Man by moving along the axis with the greatest distance.
 * @author FANTASIA Enzo
 */
public class BlinkyStrategy implements FantomeStrategy {
    
    /**
     * Movement speed for Blinky, set to 80% of default game speed.
     */
    private static final double SPEED = PacmanGame.DEFAULT_SPEED * 0.8;

    /**
     * Moves the ghost towards Pac-Man's current position.
     * The ghost prioritizes movement on the axis where the distance to the player is greatest.
     * 
     * @param fantome the ghost to move
     * @param delta the time elapsed since last update
     */
    @Override
    public void move(Fantomes fantome, long delta) {
        // Get positions
        int ghostX = fantome.getX();
        int ghostY = fantome.getY();
        int playerX = fantome.getGame().getPlayer().getX();
        int playerY = fantome.getGame().getPlayer().getY();
        
        // Calculate differences
        int dx = playerX - ghostX;
        int dy = playerY - ghostY;
        
        // Move on the axis with the greatest distance
        if (Math.abs(dx) > Math.abs(dy)) {
            // Move horizontally
            fantome.setHorizontalSpeed(dx > 0 ? SPEED : -SPEED);
            fantome.setVerticalSpeed(0);
        } else {
            // Move vertically
            fantome.setVerticalSpeed(dy > 0 ? SPEED : -SPEED);
            fantome.setHorizontalSpeed(0);
        }
    }
}
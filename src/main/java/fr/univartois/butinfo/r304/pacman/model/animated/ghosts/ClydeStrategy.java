package fr.univartois.butinfo.r304.pacman.model.animated.ghosts;

import fr.univartois.butinfo.r304.pacman.model.PacmanGame;

/**
 * Clyde strategy implementation for ghost movement.
 * This ghost alternates between chasing and fleeing behavior.
 * Chases Pac-Man when far away, flees when close.
 * @author FANTASIA Enzo
 */
public class ClydeStrategy implements FantomeStrategy {
    
    /**
     * Movement speed for Clyde, set to 70% of default game speed.
     */
    private static final double SPEED = PacmanGame.DEFAULT_SPEED * 0.7;
    
    /**
     * Distance threshold below which Clyde switches to flee behavior.
     */
    private static final int FLEE_DISTANCE = 150;

    /**
     * Moves the ghost based on distance to Pac-Man.
     * Chases when distance is greater than FLEE_DISTANCE, otherwise flees.
     * 
     * @param fantome the ghost to move
     * @param delta the time elapsed since last update
     */
    @Override
    public void move(Fantomes fantome, long delta) {
        int ghostX = fantome.getX();
        int ghostY = fantome.getY();
        int playerX = fantome.getGame().getPlayer().getX();
        int playerY = fantome.getGame().getPlayer().getY();
        
        double distance = Math.sqrt(
            Math.pow(playerX - ghostX, 2) + 
            Math.pow(playerY - ghostY, 2)
        );
        
        int targetX, targetY;
        if (distance > FLEE_DISTANCE) {
            // Chase behavior
            targetX = playerX;
            targetY = playerY;
        } else {
            // Flee behavior
            targetX = ghostX - (playerX - ghostX);
            targetY = ghostY - (playerY - ghostY);
        }
        
        int dx = targetX - ghostX;
        int dy = targetY - ghostY;
        
        if (Math.abs(dx) > Math.abs(dy)) {
            fantome.setHorizontalSpeed(dx > 0 ? SPEED : -SPEED);
            fantome.setVerticalSpeed(0);
        } else {
            fantome.setVerticalSpeed(dy > 0 ? SPEED : -SPEED);
            fantome.setHorizontalSpeed(0);
        }
    }
}
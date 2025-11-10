package fr.univartois.butinfo.r304.pacman.model.animated.ghosts;

import fr.univartois.butinfo.r304.pacman.model.PacmanGame;
import fr.univartois.butinfo.r304.pacman.model.animated.Pacman;

/**
 * Pinky and Inky strategy implementation for ghost movement.
 * This ghost predicts Pac-Man's future position based on current movement direction
 * and targets a position ahead of Pac-Man.
 * @author FANTASIA Enzo
 */
public class PinkyInkyStrategy implements FantomeStrategy {
    
    /**
     * Movement speed for Pinky/Inky, set to 75% of default game speed.
     */
    private static final double SPEED = PacmanGame.DEFAULT_SPEED * 0.75;
    
    /**
     * Distance ahead of Pac-Man to target for prediction.
     */
    private static final int distance = 100;

    /**
     * Moves the ghost towards a predicted position ahead of Pac-Man.
     * The target position is calculated based on Pac-Man's current movement direction.
     * 
     * @param fantome the ghost to move
     * @param delta the time elapsed since last update
     */
    @Override
    public void move(Fantomes fantome, long delta) {
        Pacman player = fantome.getGame().getPlayer();
        int playerX = player.getX();
        int playerY = player.getY();
        int pacmanX = playerX;
        int pacmanY = playerY;
        
        // Predict future position based on movement direction
        if (player.getHorizontalSpeed() > 0) {
            pacmanX += distance;
        } else if (player.getHorizontalSpeed() < 0) {
            pacmanX -= distance;
        }
        
        if (player.getVerticalSpeed() > 0) {
            pacmanY += distance;
        } else if (player.getVerticalSpeed() < 0) {
            pacmanY -= distance;
        }
        
        int ghostX = fantome.getX();
        int ghostY = fantome.getY();
        int dx = pacmanX - ghostX;
        int dy = pacmanY - ghostY;
        
        if (Math.abs(dx) > Math.abs(dy)) {
            fantome.setHorizontalSpeed(dx > 0 ? SPEED : -SPEED);
            fantome.setVerticalSpeed(0);
        } else {
            fantome.setVerticalSpeed(dy > 0 ? SPEED : -SPEED);
            fantome.setHorizontalSpeed(0);
        }
    }
}
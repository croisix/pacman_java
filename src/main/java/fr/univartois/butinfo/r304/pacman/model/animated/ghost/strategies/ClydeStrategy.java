package fr.univartois.butinfo.r304.pacman.model.animated.ghost.strategies;

import fr.univartois.butinfo.r304.pacman.model.PacmanGame;
import fr.univartois.butinfo.r304.pacman.model.animated.ghost.Fantomes;


/**
 * Stratégie Clyde : alterne entre chasse et fuite.
 * Chasse Pac-Man quand il est loin, fuit quand il est proche.
 */
public class ClydeStrategy implements FantomeStrategy {
    private static final double SPEED = PacmanGame.DEFAULT_SPEED * 0.7;
    private static final int FLEE_DISTANCE = 150;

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
            targetX = playerX;
            targetY = playerY;
        } else {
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
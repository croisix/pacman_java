package fr.univartois.butinfo.r304.pacman.model.animated.ghost.strategies;

import fr.univartois.butinfo.r304.pacman.model.PacmanGame;
import fr.univartois.butinfo.r304.pacman.model.animated.pacman.Pacman;
import fr.univartois.butinfo.r304.pacman.model.animated.ghost.Fantomes;

public class PinkyInkyStrategy implements FantomeStrategy {
    
    private static final double SPEED = PacmanGame.DEFAULT_SPEED * 0.75;
    private static final int distance = 100;

    @Override
    public void move(Fantomes fantome, long delta) {
        Pacman player = fantome.getGame().getPlayer();
        int playerX = player.getX();
        int playerY = player.getY();
        int pacmanX = playerX;
        int pacmanY = playerY;
        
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
package fr.univartois.butinfo.r304.pacman.model.animated.ghost.strategies;

import fr.univartois.butinfo.r304.pacman.model.PacmanGame;
import fr.univartois.butinfo.r304.pacman.model.animated.ghost.Fantomes;

public class BlinkyStrategy implements FantomeStrategy {
    
    private static final double SPEED = PacmanGame.DEFAULT_SPEED * 0.8;

    @Override
    public void move(Fantomes fantome, long delta) {
        // Récupérer les positions
        int ghostX = fantome.getX();
        int ghostY = fantome.getY();
        int playerX = fantome.getGame().getPlayer().getX();
        int playerY = fantome.getGame().getPlayer().getY();
        
        // Calculer les différences
        int dx = playerX - ghostX;
        int dy = playerY - ghostY;
        
        // Se déplacer sur l'axe où la distance est la plus grande
        if (Math.abs(dx) > Math.abs(dy)) {
            // Se déplacer horizontalement
            fantome.setHorizontalSpeed(dx > 0 ? SPEED : -SPEED);
            fantome.setVerticalSpeed(0);
        } else {
            // Se déplacer verticalement
            fantome.setVerticalSpeed(dy > 0 ? SPEED : -SPEED);
            fantome.setHorizontalSpeed(0);
        }
    }
}
package fr.univartois.butinfo.r304.pacman.model.animated.ghost.GhostState;

import fr.univartois.butinfo.r304.pacman.model.PacmanGame;
import fr.univartois.butinfo.r304.pacman.model.animated.pacman.Pacman;
import fr.univartois.butinfo.r304.pacman.model.animated.ghost.Fantomes;

/*
 * implements GhostStateInterface for invulnerable behavior : normal move
 */
public class InvulnerableState implements GhostStateInterface{
    private long startTime;
    private static final long ANIMATION_SPEED = 200; // Change d'image toutes les 200ms

    @Override
    public void move(Fantomes ghost, long delta) {
        ghost.getStrategy().move(ghost, delta);
    }

    @Override
    public void collideWithPacman(Fantomes ghost, PacmanGame game, Pacman pacman) {
        pacman.takeDamage();
        this.startTime = System.currentTimeMillis();
    }

    @Override
    public String getSpriteIdentifier(Fantomes ghost) {
        long elapsedTime = System.currentTimeMillis() - startTime;
        int frame = (int) ((elapsedTime / ANIMATION_SPEED) % 2) + 1;
        return Fantomes.getSpriteIdentifier(ghost.getCouleurOriginale(), frame);
    }
}

package fr.univartois.butinfo.r304.pacman.model.animated.ghost.GhostState;

import fr.univartois.butinfo.r304.pacman.model.PacmanGame;
import fr.univartois.butinfo.r304.pacman.model.animated.ghost.Fantomes;

/*
 * Interface for Ghost's state
 */
public interface GhostStateInterface {
    void move(Fantomes ghost, long delta);

    void collideWithPacman(Fantomes ghost, PacmanGame game);

    String getSpriteIdentifier(Fantomes ghost);
}

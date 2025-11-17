package fr.univartois.butinfo.r304.pacman.model.animated.ghost.GhostState;

import fr.univartois.butinfo.r304.pacman.model.PacmanGame;
import fr.univartois.butinfo.r304.pacman.model.animated.ghost.Fantomes;

/*
 * implements GhostStateInterface for fleeing behavior, when pacman bite the ghost : flee faster than vulnerableState
 */
public class FleeingState implements GhostStateInterface{
    @Override
    public void move(Fantomes ghost, long delta) {
        ghost.getStrategy().move(ghost, delta);
        double distance = Math.sqrt(Math.pow(ghost.getX() - ghost.getOriginalX(), 2)
                + Math.pow(ghost.getY() - ghost.getOriginalY(), 2));
        if (distance < 5) {
            ghost.setX(ghost.getOriginalX());
            ghost.setY(ghost.getOriginalY());
            ghost.setState(new InvulnerableState());
        }
    }

    @Override
    public void collideWithPacman(Fantomes ghost, PacmanGame game) {
    }

    @Override
    public String getSpriteIdentifier(Fantomes ghost) {
        return "ghosts/afraid/1";
    }
}

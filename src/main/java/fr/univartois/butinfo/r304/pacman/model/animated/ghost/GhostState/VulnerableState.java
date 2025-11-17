package fr.univartois.butinfo.r304.pacman.model.animated.ghost.GhostState;

import fr.univartois.butinfo.r304.pacman.model.PacmanGame;
import fr.univartois.butinfo.r304.pacman.model.animated.ghost.Fantomes;

/*
 * implements GhostStateInterface for vulnerable behavior, when pacman eat a megagum : move slower and flee pacman
 */
public class VulnerableState implements GhostStateInterface{
    private long startTime;
    private static final long DURATION = 7000;

    public VulnerableState() {
        this.startTime = System.currentTimeMillis();
    }

    @Override
    public void move(Fantomes ghost, long delta) {
        if (System.currentTimeMillis() - startTime > DURATION) {
            ghost.setState(new InvulnerableState());
            return;
        }
        ghost.getStrategy().move(ghost, delta);
    }

    @Override
    public void collideWithPacman(Fantomes ghost, PacmanGame game) {
        ghost.setState(new FleeingState());
    }

    @Override
    public String getSpriteIdentifier(Fantomes ghost) {
        return "ghosts/afraid/1";
    }
}

package fr.univartois.butinfo.r304.pacman.model.animated.ghost.GhostState;

import fr.univartois.butinfo.r304.pacman.model.PacmanGame;
import fr.univartois.butinfo.r304.pacman.model.animated.ghost.Fantomes;

public class RecoveringState implements GhostStateInterface {
    private long startTime;

    public RecoveringState() {
        this.startTime = System.currentTimeMillis();
    }

    @Override
    public void move(Fantomes ghost, long delta) {
        if (System.currentTimeMillis() - startTime > 2000) {
            ghost.setState(new InvulnerableState());
        }
        ghost.getStrategy().move(ghost, delta);
    }

    @Override
    public void collideWithPacman(Fantomes ghost, PacmanGame game) {
        ghost.setState(new FleeingState());
    }

    @Override
    public String getSpriteIdentifier(Fantomes ghost) {
        return "ghosts/hurt/1";
    }
}
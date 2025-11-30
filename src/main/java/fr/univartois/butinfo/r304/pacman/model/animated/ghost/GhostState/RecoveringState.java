package fr.univartois.butinfo.r304.pacman.model.animated.ghost.GhostState;

import fr.univartois.butinfo.r304.pacman.model.PacmanGame;
import fr.univartois.butinfo.r304.pacman.model.animated.pacman.Pacman;
import fr.univartois.butinfo.r304.pacman.model.animated.ghost.Fantomes;

public class RecoveringState implements GhostStateInterface {
    private long startTime;
    private static final long DURATION = 2000; // Durée de l'état
    private static final long BLINK_INTERVAL = 200; // Clignote toutes les 200ms

    public RecoveringState() {
        this.startTime = System.currentTimeMillis();
    }

    @Override
    public void move(Fantomes ghost, long delta) {
        if (System.currentTimeMillis() - startTime > DURATION) {
            ghost.setState(new InvulnerableState());
        }
        ghost.getStrategy().move(ghost, delta);
    }

    @Override
    public void collideWithPacman(Fantomes ghost, PacmanGame game, Pacman pacman) {
        ghost.setState(new FleeingState());
        game.ghostEaten();
    }

    @Override
    public String getSpriteIdentifier(Fantomes ghost) {
        long elapsedTime = System.currentTimeMillis() - startTime;

        if ((elapsedTime / BLINK_INTERVAL) % 2 == 0) {
            return "ghosts/hurt/1";
        } else {
            return "ghosts/afraid/2";
        }
    }
}
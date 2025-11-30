package fr.univartois.butinfo.r304.pacman.model.animated.ghost.GhostState;

import fr.univartois.butinfo.r304.pacman.model.PacmanGame;
import fr.univartois.butinfo.r304.pacman.model.animated.pacman.Pacman;
import fr.univartois.butinfo.r304.pacman.model.animated.ghost.Fantomes;

/*
 * implements GhostStateInterface for vulnerable behavior, when pacman eat a megagum : move slower and flee pacman
 */
public class VulnerableState implements GhostStateInterface{
    private long startTime;
    private static final long BLINK_INTERVAL = 200; // Clignote toutes les 200ms
    private static final long DURATION = 5000;

    private static final double SLOW_SPEED_FACTOR = 0.5;

    public VulnerableState() {
        this.startTime = System.currentTimeMillis();
    }

    @Override
    public void move(Fantomes ghost, long delta) {
        if (System.currentTimeMillis() - startTime > DURATION) {
            ghost.setState(new RecoveringState());
            return;
        }

        ghost.getStrategy().move(ghost, (long) (delta * SLOW_SPEED_FACTOR));
    }


    @Override
    public void collideWithPacman(Fantomes ghost, PacmanGame game, Pacman pacman) {
        ghost.setState(new FleeingState());
        game.ghostEaten();
    }

    @Override
    public String getSpriteIdentifier(Fantomes ghost) {
        long elapsedTime = System.currentTimeMillis() - startTime;

        if (elapsedTime > DURATION - 2000) {
            if ((elapsedTime / BLINK_INTERVAL) % 2 == 0) {
                return "ghosts/hurt/1";
            } else {
                return "ghosts/hurt/2";
            }
        }

        return "ghosts/hurt/1";
    }
}
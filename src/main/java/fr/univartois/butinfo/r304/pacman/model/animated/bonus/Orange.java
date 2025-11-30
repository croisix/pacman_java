package fr.univartois.butinfo.r304.pacman.model.animated.bonus;

import java.util.Timer;
import java.util.TimerTask;

import fr.univartois.butinfo.r304.pacman.model.PacmanGame;
import fr.univartois.butinfo.r304.pacman.model.animated.pacman.Pacman;
import fr.univartois.butinfo.r304.pacman.view.Sprite;

public class Orange extends AbstractBonus {

    public Orange (PacmanGame game, double xPosition, double yPosition, Sprite sprite) {
        super(game, xPosition, yPosition, sprite);
   
    }

    // l'orange augmente la vitesse du joueur pendant 5s
    @Override
    protected void applyEffect() {
        Pacman player = game.getPlayer();
        player.onCollisionWithOrange(this);
    }
    
}

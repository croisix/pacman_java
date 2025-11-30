package fr.univartois.butinfo.r304.pacman.model.animated.bonus;

import fr.univartois.butinfo.r304.pacman.model.PacmanGame;
import fr.univartois.butinfo.r304.pacman.model.animated.pacman.Pacman;
import fr.univartois.butinfo.r304.pacman.view.Sprite;

public class Cherry extends AbstractBonus {

    public Cherry(PacmanGame game, double xPosition, double yPosition, Sprite sprite) {
        super(game, xPosition, yPosition, sprite);
   
    }

    // la cerise rajoute 1 vie
    @Override
    protected void applyEffect() {
        Pacman player = game.getPlayer();
        player.onCollisionWithCherry(this);
    }
}

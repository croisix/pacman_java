package fr.univartois.butinfo.r304.pacman.model.animated.bonus;

import fr.univartois.butinfo.r304.pacman.model.PacmanGame;
import fr.univartois.butinfo.r304.pacman.model.animated.pacman.Pacman;
import fr.univartois.butinfo.r304.pacman.view.Sprite;

public class Bell extends AbstractBonus {


    public Bell(PacmanGame game, double xPosition, double yPosition, Sprite sprite) {
        super(game, xPosition, yPosition, sprite);
   
    }

    // la cloche est un mega bonus
    @Override
    protected void applyEffect() {
        Pacman player = game.getPlayer();
        player.onCollisionWithApple(this);
        player.onCollisionWithCherry(this);
        player.onCollisionWithOrange(this);
    }
    
}

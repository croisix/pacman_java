package fr.univartois.butinfo.r304.pacman.model.animated.bonus;

import fr.univartois.butinfo.r304.pacman.model.PacmanGame;
import fr.univartois.butinfo.r304.pacman.model.animated.pacman.Pacman;
import fr.univartois.butinfo.r304.pacman.view.Sprite;

public class Apple extends AbstractBonus {


    public Apple(PacmanGame game, double xPosition, double yPosition, Sprite sprite) {
        super(game, xPosition, yPosition, sprite);
   
    }

    // la pomme rajoute 100 au score
    @Override
    protected void applyEffect() {
        Pacman player = game.getPlayer();
        player.onCollisionWithApple(this);
    }
    
}

package fr.univartois.butinfo.r304.pacman.model.animated.gums;

import fr.univartois.butinfo.r304.pacman.model.IAnimated;
import fr.univartois.butinfo.r304.pacman.model.PacmanGame;
import fr.univartois.butinfo.r304.pacman.model.animated.pacman.AbstractAnimated;
import fr.univartois.butinfo.r304.pacman.view.Sprite;

public class MegaGum extends AbstractAnimated{

    public MegaGum(PacmanGame game, double xPosition, double yPosition, Sprite sprite) {
        super(game, xPosition, yPosition, sprite);
        game.incrementGumCount();
    }

    @Override
    public void onCollisionWithPacMan(IAnimated $other) {
        this.game.megaGumEaten(this);
    }
}

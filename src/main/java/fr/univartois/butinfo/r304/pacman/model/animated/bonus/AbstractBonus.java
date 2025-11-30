package fr.univartois.butinfo.r304.pacman.model.animated.bonus;

import fr.univartois.butinfo.r304.pacman.model.IAnimated;
import fr.univartois.butinfo.r304.pacman.model.PacmanGame;
import fr.univartois.butinfo.r304.pacman.model.animated.pacman.AbstractAnimated;
import fr.univartois.butinfo.r304.pacman.view.Sprite;

public abstract class AbstractBonus extends AbstractAnimated {
    
    public AbstractBonus(PacmanGame game, double xPosition, double yPosition, Sprite sprite) {
        super(game, xPosition, yPosition, sprite);
    }

    @Override
    public void onCollisionWithPacMan(IAnimated other) {
        applyEffect();
        this.game.bonusEaten(this);
    }

    protected abstract void applyEffect();
}

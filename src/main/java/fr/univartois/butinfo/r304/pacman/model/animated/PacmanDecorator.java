package fr.univartois.butinfo.r304.pacman.model.animated;

import fr.univartois.butinfo.r304.pacman.model.IAnimated;
import fr.univartois.butinfo.r304.pacman.view.ISpriteStore;
import fr.univartois.butinfo.r304.pacman.view.Sprite;

public class PacmanDecorator extends Pacman {
    
    private PacmanStateInterface currentState;
    private Sprite vulnerableSprite;
    private Sprite invulnerableSprite;

    public PacmanDecorator(Pacman pacman) {
        super(pacman.game, pacman.getX(), pacman.getY(),
                pacman.getSprite(), pacman.getPointDeVie(), pacman.getScore());
        this.vulnerableSprite = pacman.getSprite();
        ISpriteStore spriteStore = pacman.game.getSpriteStore();
        this.invulnerableSprite = spriteStore.getSprite("pacman/closed");
        this.currentState = new InvulnerableState(this, 5000);
    }
    
    public void setState(PacmanStateInterface state) {
        this.currentState = state;
    }
    
    public PacmanStateInterface getState() {
        return currentState;
    }
    
    public void setInvulnerableAppearance() {
        setSprite(invulnerableSprite);
    }

    public void setVulnerableAppearance() {
        setSprite(vulnerableSprite);
    }

    @Override
    public void onCollisionWithGhost(IAnimated other) {
        currentState.onDamage();
    }
    
    @Override
    public boolean onStep(long delta) {
        currentState.update(delta);
        return super.onStep(delta);
    }
}
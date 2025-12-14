package fr.univartois.butinfo.r304.pacman.model.animated.pacman;

import fr.univartois.butinfo.r304.pacman.model.IAnimated;
import fr.univartois.butinfo.r304.pacman.model.animated.gums.MegaGum;
import fr.univartois.butinfo.r304.pacman.view.ISpriteStore;
import fr.univartois.butinfo.r304.pacman.view.Sprite;

public class PacmanDecorator extends Pacman {
    
    private PacmanStateInterface currentState;
    private Sprite vulnerableSprite;
    private Sprite invulnerableSprite;
    private double originalX;
    private double originalY;
    private boolean spawnRecorded = false;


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
    public void onSpawn() {
        super.onSpawn();
        if (!spawnRecorded) {
            originalX = getX();
            originalY = getY();
            spawnRecorded = true;
        }
    }

    @Override
    public void takeDamage() {
        currentState.onDamage();
    }

    @Override
    public void onCollisionWithPacGum(IAnimated other) {
        if (other instanceof MegaGum && !other.isDestroyed()) {
            other.setDestroyed(true);
            this.setState(new SuperState(this));
            game.megaGumEaten(other);
        }
        else {
            super.onCollisionWithPacGum(other);

        }
    }
    
    @Override
    public boolean onStep(long delta) {
        currentState.update(delta);
        return super.onStep(delta);
    }

    public double getOriginalX() {
        return originalX;
    }


    public double getOriginalY() {
        return originalY;
    }

}
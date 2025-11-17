package fr.univartois.butinfo.r304.pacman.model.animated.ghost;

import fr.univartois.butinfo.r304.pacman.model.IAnimated;
import fr.univartois.butinfo.r304.pacman.model.PacmanGame;
import fr.univartois.butinfo.r304.pacman.model.animated.AbstractAnimated;
import fr.univartois.butinfo.r304.pacman.model.animated.ghost.GhostState.*;
import fr.univartois.butinfo.r304.pacman.view.Sprite;
import fr.univartois.butinfo.r304.pacman.model.animated.ghost.strategies.*;

public class Fantomes extends AbstractAnimated {
    private FantomeStrategy strategy;
    private GhostStateInterface state;
    private Couleur couleur;
    private Couleur couleurOriginale;
    private int originalX;
    private int originalY;

    public enum Couleur {
        ROUGE, BLEU, ORANGE, ROSE
    }

    public Fantomes(PacmanGame game, double xPosition, double yPosition, 
                    Sprite sprite, Couleur couleur, FantomeStrategy strategy) {
        super(game, xPosition, yPosition, sprite);
        this.couleur = couleur;
        this.strategy = strategy;
        this.couleurOriginale = couleur;
        this.state = new InvulnerableState();
    }

    @Override
    public void onCollisionWith(IAnimated other) {
        if (other instanceof fr.univartois.butinfo.r304.pacman.model.animated.Pacman) {
            this.collideWithPacman();
        }
    }

    public static String getSpriteIdentifier(Couleur couleur) {
        return switch (couleur) {
            case ROUGE -> "ghosts/red/1";
            case BLEU -> "ghosts/blue/1";
            case ORANGE -> "ghosts/orange/1";
            case ROSE -> "ghosts/pink/1";
        };
    }

    @Override
    public void onSpawn() {
        super.onSpawn();
        this.originalX = getX();
        this.originalY = getY();
    }

    @Override
    public boolean onStep(long delta) {
        if (state != null) {
            state.move(this, delta);
            Sprite newSprite = getGame().getSpriteStore().getSprite(state.getSpriteIdentifier(this));
            if (newSprite != null && newSprite != this.getSprite()) {
                this.spriteProperty().set(newSprite);
            }
        }
        return super.onStep(delta);
    }

    public void collideWithPacman() {
        state.collideWithPacman(this, getGame());
    }

    public void setState(GhostStateInterface newState) {
        this.state = newState;
    }

    public FantomeStrategy getStrategy() { return strategy; }

    public Couleur getCouleurOriginale() { return couleurOriginale; }

    public Couleur getCouleur() {
        return couleur;
    }

    public void setCouleur(Couleur couleur) {
        this.couleur = couleur;
    }

    public void setStrategy(FantomeStrategy strategy) {
        this.strategy = strategy;
    }

    public int getOriginalX() {
        return originalX;
    }

    public int getOriginalY() {
        return originalY;
    }
}
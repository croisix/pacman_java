package fr.univartois.butinfo.r304.pacman.model.animated.ghost;

import fr.univartois.butinfo.r304.pacman.model.IAnimated;
import fr.univartois.butinfo.r304.pacman.model.PacmanGame;
import fr.univartois.butinfo.r304.pacman.model.animated.pacman.AbstractAnimated;
import fr.univartois.butinfo.r304.pacman.model.animated.pacman.Pacman;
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

    public Fantomes(PacmanGame game, double xPosition, double yPosition, Sprite sprite, Couleur couleur, FantomeStrategy strategy) {
        super(game, xPosition, yPosition, sprite);
        this.couleur = couleur;
        this.strategy = strategy;
        this.couleurOriginale = couleur;
        this.state = new InvulnerableState();
    }

    public static String getSpriteIdentifier(Couleur couleur, int frame) {
        String colorName = switch (couleur) {
            case ROUGE -> "red";
            case BLEU -> "blue";
            case ORANGE -> "orange";
            case ROSE -> "pink";
        };
        return "ghosts/" + colorName + "/" + frame;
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
                this.setSprite(newSprite);
            }
        }
        return super.onStep(delta);
    }

    @Override
    public void onCollisionWith(IAnimated other) {
        if (other instanceof Pacman pacman) {
            this.collideWithPacman(pacman);
        }
    }

    public void collideWithPacman(Pacman pacman) {
        state.collideWithPacman(this, getGame(), pacman);
    }

    public void setState(GhostStateInterface newState) {
        this.state = newState;
    }

    public Couleur getCouleurOriginale() { return couleurOriginale; }

    public Couleur getCurrentCOuleur() { return this.couleur;}

    public FantomeStrategy getStrategy() { return strategy; }

    public int getOriginalX() {
        return originalX;
    }

    public int getOriginalY() {
        return originalY;
    }

    @Override
    public void becomeVulnerable() {
        this.setState(new VulnerableState());
    }
}
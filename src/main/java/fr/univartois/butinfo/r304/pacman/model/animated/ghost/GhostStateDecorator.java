package fr.univartois.butinfo.r304.pacman.model.animated.ghost;

import fr.univartois.butinfo.r304.pacman.model.IAnimated;
import fr.univartois.butinfo.r304.pacman.model.PacmanGame;
import fr.univartois.butinfo.r304.pacman.model.animated.AbstractAnimated;
import fr.univartois.butinfo.r304.pacman.model.animated.ghost.GhostState.GhostStateInterface;
import fr.univartois.butinfo.r304.pacman.view.Sprite;
import fr.univartois.butinfo.r304.pacman.model.animated.ghost.strategies.FantomeStrategy;

public class GhostStateDecorator extends AbstractAnimated {

    private final Fantomes ghost;
    private GhostStateInterface state;

    public GhostStateDecorator(Fantomes ghost, GhostStateInterface initialState) {
        super(ghost.getGame(), ghost.getX(), ghost.getY(), ghost.getSprite());
        this.ghost = ghost;
        this.state = initialState;
    }

    public void setState(GhostStateInterface newState) {
        this.state = newState;
    }

    public GhostStateInterface getState() {
        return state;
    }

    @Override
    public void onSpawn() {
        ghost.onSpawn();
    }

    @Override
    public boolean onStep(long delta) {

        state.move(ghost, delta);

        Sprite s = getGame().getSpriteStore().getSprite(
                state.getSpriteIdentifier(ghost)
        );

        if (s != null && s != ghost.getSprite()) {
            ghost.spriteProperty().set(s);
        }

        return ghost.onStep(delta);
    }

    @Override
    public void onCollisionWith(IAnimated other) {
        if (other instanceof fr.univartois.butinfo.r304.pacman.model.animated.Pacman) {
            state.collideWithPacman(ghost, getGame());
        } else {
            ghost.onCollisionWith(other);
        }
    }

    /*
     * --- délégation strictement nécessaire au moteur ---
     */
    @Override public int getX() { return ghost.getX(); }
    @Override public int getY() { return ghost.getY(); }
    @Override public Sprite getSprite() { return ghost.getSprite(); }
    @Override public PacmanGame getGame() { return ghost.getGame(); }

    public Fantomes.Couleur getCouleur() { return ghost.getCouleur(); }
    public Fantomes.Couleur getCouleurOriginale() { return ghost.getCouleurOriginale(); }
    public FantomeStrategy getStrategy() { return ghost.getStrategy(); }
}

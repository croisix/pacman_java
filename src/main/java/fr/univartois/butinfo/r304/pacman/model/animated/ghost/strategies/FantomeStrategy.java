package fr.univartois.butinfo.r304.pacman.model.animated.ghost.strategies;

import fr.univartois.butinfo.r304.pacman.model.animated.ghost.Fantomes;

public interface FantomeStrategy {
    /**
     * Détermine et applique le déplacement du fantôme.
     * Modifie les vitesses horizontale et verticale du fantôme.
     *
     * @param fantome
     * @param delta
     */
    void move(Fantomes fantome, long delta);
}

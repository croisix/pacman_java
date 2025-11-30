package fr.univartois.butinfo.r304.pacman.model.animated.bonus;


import fr.univartois.butinfo.r304.pacman.model.IAnimated;
import fr.univartois.butinfo.r304.pacman.model.PacmanGame;
import fr.univartois.butinfo.r304.pacman.model.map.Cell;
import fr.univartois.butinfo.r304.pacman.view.ISpriteStore;


/**
 * Interface pour déterminer quel type d'objet apparaît dans une Cellule.
 */
public interface BonusGeneratorInterface {

    /**
     * Détermine et crée l'objet animé (PacGum, MegaGum, Bonus) pour une cellule donnée.
     * @param game Le jeu Pacman.
     * @param cell La cellule vide où l'objet doit apparaître.
     * @param spriteStore Le magasin de sprites.
     * @return L'objet animé (IAnimated), ou null si la cellule doit rester vide.
     */
    IAnimated generateItem(PacmanGame game, Cell cell, ISpriteStore spriteStore);
}

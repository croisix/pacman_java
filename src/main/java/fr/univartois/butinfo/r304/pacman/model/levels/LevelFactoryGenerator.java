package fr.univartois.butinfo.r304.pacman.model.levels;

import fr.univartois.butinfo.r304.pacman.model.animated.bonus.BonusGeneratorInterface;
import fr.univartois.butinfo.r304.pacman.model.animated.ghost.strategies.FantomeStrategy;
import fr.univartois.butinfo.r304.pacman.model.map.GeneratorMapInterface;

public interface LevelFactoryGenerator {
    /**
     * Crée le générateur de carte spécifique à un niveau.
     */
    GeneratorMapInterface createMapGenerator();

    /**
     * Crée la stratégie de mouvement des fantômes spécifique à un niveau.
     */
    FantomeStrategy createGhostStrategy(int ghostIndex);


    /**
     * Crée le générateur de bonus/pac-gommes spécifique à un niveau.
     */
    BonusGeneratorInterface createBonusGenerator();

}

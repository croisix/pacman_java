package fr.univartois.butinfo.r304.pacman.model.levels;

import fr.univartois.butinfo.r304.pacman.model.animated.bonus.BonusGeneratorInterface;
import fr.univartois.butinfo.r304.pacman.model.animated.bonus.EasyBonusGenerator;
import fr.univartois.butinfo.r304.pacman.model.animated.ghost.strategies.BlinkyStrategy;
import fr.univartois.butinfo.r304.pacman.model.animated.ghost.strategies.FantomeStrategy;
import fr.univartois.butinfo.r304.pacman.model.map.GeneratorMapInterface;
import fr.univartois.butinfo.r304.pacman.model.map.GeneratorWallMap;

public class EasyLevelFactory implements LevelFactoryGenerator {
    @Override
    public GeneratorMapInterface createMapGenerator() {
        return new GeneratorWallMap();
    }

    @Override
    public FantomeStrategy createGhostStrategy(int ghostIndex) {
        return new BlinkyStrategy();
    }

    @Override
    public BonusGeneratorInterface createBonusGenerator() {
        return new EasyBonusGenerator();
    }
}

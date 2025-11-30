package fr.univartois.butinfo.r304.pacman.model.levels;

import fr.univartois.butinfo.r304.pacman.model.animated.bonus.BonusGeneratorInterface;
import fr.univartois.butinfo.r304.pacman.model.animated.bonus.HardBonusGenerator;
import fr.univartois.butinfo.r304.pacman.model.animated.ghost.strategies.BlinkyStrategy;
import fr.univartois.butinfo.r304.pacman.model.animated.ghost.strategies.ClydeStrategy;
import fr.univartois.butinfo.r304.pacman.model.animated.ghost.strategies.FantomeStrategy;
import fr.univartois.butinfo.r304.pacman.model.animated.ghost.strategies.PinkyInkyStrategy;
import fr.univartois.butinfo.r304.pacman.model.map.GeneratorMap;
import fr.univartois.butinfo.r304.pacman.model.map.GeneratorMapInterface;
import fr.univartois.butinfo.r304.pacman.model.map.GeneratorWallMap;
import fr.univartois.butinfo.r304.pacman.model.map.GeneratorWallMapDecorator;

public class HardLevelFactory implements LevelFactoryGenerator {

    private final FantomeStrategy[] hardStrategies = {
            new BlinkyStrategy(),
            new PinkyInkyStrategy(),
            new ClydeStrategy(),
            new PinkyInkyStrategy()
    };

    @Override
    public GeneratorMapInterface createMapGenerator() {
        GeneratorMapInterface generator = new GeneratorWallMap();
        generator = new GeneratorWallMapDecorator(generator);
        return generator;
    }

    @Override
    public FantomeStrategy createGhostStrategy(int ghostIndex) {
        return hardStrategies[ghostIndex % hardStrategies.length];
    }

    @Override
    public BonusGeneratorInterface createBonusGenerator() {
        return new HardBonusGenerator();
    }
}

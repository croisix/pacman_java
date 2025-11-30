package fr.univartois.butinfo.r304.pacman.model.animated.bonus;

import fr.univartois.butinfo.r304.pacman.model.IAnimated;
import fr.univartois.butinfo.r304.pacman.model.PacmanGame;
import fr.univartois.butinfo.r304.pacman.model.animated.gums.MegaGum;
import fr.univartois.butinfo.r304.pacman.model.animated.gums.PacGum;
import fr.univartois.butinfo.r304.pacman.model.map.Cell;
import fr.univartois.butinfo.r304.pacman.view.ISpriteStore;

import java.util.Random;

public class EasyBonusGenerator implements BonusGeneratorInterface {

    private static final Random RANDOM = PacmanGame.RANDOM;

    @Override
    public IAnimated generateItem(PacmanGame game, Cell cell, ISpriteStore spriteStore) {
        int x = cell.getColumn() * spriteStore.getSpriteSize();
        int y = cell.getRow() * spriteStore.getSpriteSize();


        int n = RANDOM.nextInt(1, 140);
        switch (n) {
            case 130: // Taux faible pour les gros scores (Apple)
                return new Apple(game, cell.getColumn(), cell.getRow(), spriteStore.getSprite("bonus/apple"));
            case 100: // Taux faible pour les MegaGum
                return new MegaGum(game, cell.getColumn(), cell.getRow(), spriteStore.getSprite("megagum"));
            case 101, 102: // Taux doublé pour les Cerises (vies)
                return new Cherry(game, cell.getColumn(), cell.getRow(), spriteStore.getSprite("bonus/cherries"));
            case 104:
                return new Bell(game, cell.getColumn(), cell.getRow(), spriteStore.getSprite("bonus/bell"));
            default:
                // La grande majorité sont des PacGum
                return new PacGum(game, cell.getColumn(), cell.getRow(), spriteStore.getSprite("pacgum"));
        }
    }

}


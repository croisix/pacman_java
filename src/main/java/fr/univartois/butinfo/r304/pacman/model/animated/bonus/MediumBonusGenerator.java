package fr.univartois.butinfo.r304.pacman.model.animated.bonus;

import fr.univartois.butinfo.r304.pacman.model.IAnimated;
import fr.univartois.butinfo.r304.pacman.model.PacmanGame;
import fr.univartois.butinfo.r304.pacman.model.animated.gums.MegaGum;
import fr.univartois.butinfo.r304.pacman.model.animated.gums.PacGum;
import fr.univartois.butinfo.r304.pacman.model.map.Cell;
import fr.univartois.butinfo.r304.pacman.view.ISpriteStore;

import static fr.univartois.butinfo.r304.pacman.model.PacmanGame.RANDOM;

public class MediumBonusGenerator implements BonusGeneratorInterface {

    @Override
    public IAnimated generateItem(PacmanGame game, Cell cell, ISpriteStore spriteStore) {
        int x = cell.getColumn() * spriteStore.getSpriteSize();
        int y = cell.getRow() * spriteStore.getSpriteSize();

        int n = RANDOM.nextInt(1, 140);
        switch (n) {
            case 99, 100: // Taux doublé pour les megagums
                return new MegaGum(game, cell.getColumn(), cell.getRow(), spriteStore.getSprite("megagum"));
            case 101: // Taux normal pour Apple
                return new Apple(game, cell.getColumn(), cell.getRow(), spriteStore.getSprite("bonus/apple"));
            case 102: // Taux normal pour les cerises
                return new Cherry(game, cell.getColumn(), cell.getRow(), spriteStore.getSprite("bonus/cherries"));
            case 103: // Taux normal pour les oranges
                return new Orange(game, cell.getColumn(), cell.getRow(), spriteStore.getSprite("bonus/orange"));

            case 104:
                return new Bell(game, cell.getColumn(), cell.getRow(), spriteStore.getSprite("bonus/bell"));

            default:
                // La grande majorité sont des PacGums
                return new PacGum(game, cell.getColumn(), cell.getRow(), spriteStore.getSprite("pacgum"));
        }
    }

}


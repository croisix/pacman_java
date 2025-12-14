package fr.univartois.butinfo.r304.pacman.model.map;

import fr.univartois.butinfo.r304.pacman.view.ISpriteStore;
import fr.univartois.butinfo.r304.pacman.view.Sprite;


public class GeneratorWallMap implements GeneratorMapInterface {

    private GameMap gameMap;


    public GeneratorWallMap() {

    }


    /**
     * Génère une carte : murs sur les bords, chemins ailleurs.
     */
    public void generateMap(int width, int height, ISpriteStore spriteStore) {
        // on crée la map 
        this.gameMap = new GameMap(height, width);

        Sprite wall = spriteStore.getSprite("wall");
        Sprite path = spriteStore.getSprite("path");

        // générer les contours de la map : 
        for (int row = 0; row < height; row++) {
            for (int col = 0; col < width; col++) {
                if (row == 0 || row == height - 1 || col == 0 || col == width - 1) {
                    gameMap.setAt(row, col, new Cell(new Wall(wall)));
                } else {
                    gameMap.setAt(row, col, new Cell(path));
                }
            }
        }

    
    }


    public GameMap getMap() {
        return this.gameMap; //return la map entière
    }

}
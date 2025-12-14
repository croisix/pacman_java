package fr.univartois.butinfo.r304.pacman.model.map;

import fr.univartois.butinfo.r304.pacman.view.ISpriteStore;
import fr.univartois.butinfo.r304.pacman.view.Sprite;


public class GeneratorWallMapDecorator implements GeneratorMapInterface{

    private GeneratorMapInterface generator;
    private GameMap gameMap;


    public GeneratorWallMapDecorator(GeneratorMapInterface generator) {
        this.generator = generator;
    }


    /**
     * Génère une carte : murs sur les bords, chemins ailleurs.
     */
    public void generateMap(int width, int height, ISpriteStore spriteStore) {
        // on crée la map 
        this.generator.generateMap(width, height, spriteStore);
        this.gameMap = this.generator.getMap();

        Sprite wall = spriteStore.getSprite("wall");
        Sprite path = spriteStore.getSprite("path");

        // placer des blocs isolés : 
        for (int row = 1; row < height - 1; row++) {
            for (int col = 1; col < width - 1; col++) {
                if (row % 2 == 0 && col % 2 == 0) {
                    gameMap.setAt(row, col, new Cell(new Wall(wall)));
                }
                else {
                    gameMap.setAt(row, col, new Cell(path));
                }
            }
        }
    }


    public GameMap getMap() {
        return this.gameMap; //return la map entière
    }

}
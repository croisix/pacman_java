/**
 * Ce logiciel est distribué à des fins éducatives.
 *
 * Il est fourni "tel quel", sans garantie d'aucune sorte, explicite
 * ou implicite, notamment sans garantie de qualité marchande, d'adéquation
 * à un usage particulier et d'absence de contrefaçon.
 * En aucun cas, les auteurs ou titulaires du droit d'auteur ne seront
 * responsables de tout dommage, réclamation ou autre responsabilité, que ce
 * soit dans le cadre d'un contrat, d'un délit ou autre, en provenance de,
 * consécutif à ou en relation avec le logiciel ou son utilisation, ou avec
 * d'autres éléments du logiciel.
 *
 * (c) 2022-2025 Romain Wallon - Université d'Artois.
 * Tous droits réservés.
 */

package fr.univartois.butinfo.r304.pacman.model;

import java.util.List;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArrayList;

import fr.univartois.butinfo.r304.pacman.model.animated.bonus.BonusGeneratorInterface;
import fr.univartois.butinfo.r304.pacman.model.animated.ghost.GhostState.VulnerableState;
import fr.univartois.butinfo.r304.pacman.model.animated.ghost.strategies.*;
import fr.univartois.butinfo.r304.pacman.model.animated.ghost.Fantomes;
import fr.univartois.butinfo.r304.pacman.model.animated.gums.MegaGum;
import fr.univartois.butinfo.r304.pacman.model.animated.gums.PacGum;
import fr.univartois.butinfo.r304.pacman.model.animated.pacman.Pacman;
import fr.univartois.butinfo.r304.pacman.model.animated.pacman.PacmanDecorator;
import fr.univartois.butinfo.r304.pacman.model.levels.HardLevelFactory;
import fr.univartois.butinfo.r304.pacman.model.levels.LevelFactoryGenerator;
import fr.univartois.butinfo.r304.pacman.model.levels.MediumLevelFactory;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import fr.univartois.butinfo.r304.pacman.model.map.Cell;
import fr.univartois.butinfo.r304.pacman.model.map.GameMap;
import fr.univartois.butinfo.r304.pacman.model.map.GeneratorMapInterface;
import fr.univartois.butinfo.r304.pacman.view.ISpriteStore;
import fr.univartois.butinfo.r304.pacman.view.Sprite;
import javafx.animation.AnimationTimer;

/**
 * La classe {@link PacmanGame} gère une partie du jeu Pac-Man.
 *
 * @author Romain Wallon
 *
 * @version 0.1.0
 */
public final class PacmanGame {

    /**
     * L'unique instance de pacmangame
     */
    private static PacmanGame instance;

    /**
     * Le génarateur de nombres aléatoires utilisé dans le jeu.
     */
    public static final Random RANDOM = new Random();

    /**
     * La vitesse de déplacement du joueur (en pixels/s).
     */
    public static final int DEFAULT_SPEED = 150;

    /**
     * Le score de base pour manger le premier fantôme.
     */
    public static final int BASE_GHOST_SCORE = 200;

    // le multiplicateur de la vitesse
    private double multiplicateur = 1;

    /**
     * La largeur de la carte du jeu (en pixels).
     */
    private final int width;

    /**
     * La hauteur de la carte du jeu (en pixels).
     */
    private final int height;

    /**
     * L'instance de {@link ISpriteStore} permettant de créer les {@link Sprite} du jeu.
     */
    private final ISpriteStore spriteStore;

    /**
     * La carte du jeu.
     */
    private GameMap gameMap;


    /*
     * Le générateur de map
     */
    private GeneratorMapInterface generatorMap;

    /**
     * La Fabrique Abstraite utilisée pour créer les éléments du niveau.
     */
    private LevelFactoryGenerator levelFactory;

    /**
     * Le personnage du joueur.
     */
    private Pacman player;

    /**
     * La position en x du spawn initial du joueur.
     */
    private int spawnX;

    /**
     * La position en y du spawn initial du joueur.
     */
    private int spawnY;


    /**
     * Compteur des fantômes mangés depuis la dernière Méga-Gomme (utilisé pour le score).
     */
    private int ghostMultiplier = 0;

    /**
     * Le nombre de fantômes initialement dans le jeu.
     */
    private int nbGhosts;

    /**
     * Le nombre de pac-gommes initialement dans le jeu.
     */
    private int nbGums;

    /**
     * Le niveau actuel du jeu (1 = Facile, 2 = Moyen, 3 = Difficile).
     */
    private int currentLevel = 1;

    /**
     * La liste des objets mobiles du jeu.
     */
    private final List<IAnimated> movingObjects = new CopyOnWriteArrayList<>();

    /**
     * La liste des objets animés du jeu.
     */
    private final List<IAnimated> animatedObjects = new CopyOnWriteArrayList<>();

    /**
     * L'animation du jeu, qui s'assure que les différents objets évoluent.
     */
    private final AnimationTimer animation = new GameAnimation(movingObjects, animatedObjects);

    /**
     * Le contrôleur du jeu.
     */
    private IPacmanController controller;

    /**
     * Crée une nouvelle instance de PacmanGame.
     *
     * @param gameWidth La largeur de la carte du jeu.
     * @param gameHeight La hauteur de la carte du jeu.
     * @param spriteStore L'instance de {@link ISpriteStore} permettant de créer les
     *        {@link Sprite} du jeu.
     * @param nbGhosts Le nombre de fantômes dans le jeu.
     */
    private PacmanGame(int gameWidth, int gameHeight, ISpriteStore spriteStore, int nbGhosts) {
        this.width = gameWidth;
        this.height = gameHeight;
        this.spriteStore = spriteStore;
        this.nbGhosts = nbGhosts;
    }

    /**
     * Initialise l'instance unique du jeu. 
     * Cette méthode doit être appelée une seule fois au début de l'application.
     *
     * @param gameWidth La largeur de la carte du jeu.
     * @param gameHeight La hauteur de la carte du jeu.
     * @param spriteStore L'instance de {@link ISpriteStore}.
     * @param nbGhosts Le nombre de fantômes.
     * @return L'instance créée.
     */
    public static synchronized PacmanGame initialize(int gameWidth, int gameHeight, ISpriteStore spriteStore, int nbGhosts) {
        if (instance == null) {
            instance = new PacmanGame(gameWidth, gameHeight, spriteStore, nbGhosts);
        }
        return instance;
    }

    /**
     * Récupère l'instance unique du jeu.
     * Lève une exception si le jeu n'a pas été initialisé via initialize().
     *
     * @return L'instance unique de PacmanGame.
     * @throws IllegalStateException Si le jeu n'est pas initialisé.
     */
    public static PacmanGame getInstance() {
        if (instance == null) {
            throw new IllegalStateException("PacmanGame n'a pas été initialisé ! Appelez initialize() d'abord.");
        }
        return instance;
    }

    /**
     * Modifie le contrôleur avec lequel interagir pour mettre à jour l'affichage.
     *
     * @param controller Le contrôleur avec lequel interagir.
     */
    public void setController(IPacmanController controller) {
        this.controller = controller;
    }

    /**
     * Donne l'instance de {@link ISpriteStore} permettant de créer les {@link Sprite} du
     * jeu.
     *
     * @return L'instance de {@link ISpriteStore} permettant de créer les {@link Sprite}
     *         du jeu.
     */
    public ISpriteStore getSpriteStore() {
        return spriteStore;
    }

    /**
     * Donne la largeur de la carte du jeu (en pixels).
     *
     * @return La largeur de la carte du jeu.
     */
    public int getWidth() {
        return width;
    }

    /**
     * Donne la hauteur de la carte du jeu (en pixels).
     *
     * @return La hauteur de la carte du jeu.
     */
    public int getHeight() {
        return height;
    }

    /**
     * permet de définir le génrateur de map
     */
    public void setGeneratorMap(GeneratorMapInterface generatorMap) {
        this.generatorMap = generatorMap;
    }

    /**
     * permet de définir la fabrique de niveau (Abstract Factory).
     * @param factory La fabrique de niveau à utiliser.
     */
    public void setLevelFactory(LevelFactoryGenerator factory) {
        this.levelFactory = factory;
        this.generatorMap = factory.createMapGenerator();
    }


    /**
     * Prépare une partie de Pac-Man avant qu'elle ne démarre.
     */
    public void prepare() {
        gameMap = createMap();
        controller.prepare(gameMap);
    }

    /**
     * Crée la carte du jeu, en respectant les dimensions de la fenêtre.
     *
     * @return La carte du jeu ayant été créée.
     */
    private GameMap createMap() {
        int nbCols = this.width / spriteStore.getSpriteSize();
        int nbRows = this.height / spriteStore.getSpriteSize();

        generatorMap.generateMap(nbCols, nbRows, spriteStore);
        return generatorMap.getMap();
    }

    /**
     * Démarre la partie de Pac-Man.
     */
    public void start() {
        prepare();
        createAnimated();
        initStatistics();
        animation.start();
    }

    /**
     * Crée les différents objets animés présents au début de la partie.
     */
    private void createAnimated() {
        // On commence par enlever tous les éléments mobiles encore présents.
        clearAnimated();
        if (player == null) {
            Sprite pacmanSprite = spriteStore.getSprite("pacman/half-open" );

            IntegerProperty pointDeVie = new SimpleIntegerProperty(3);
            pointDeVie.set(3);
            IntegerProperty score = new SimpleIntegerProperty(0);
            score.set(0);
            player = new PacmanDecorator(new Pacman(this, 0, 0, pacmanSprite, pointDeVie, score));
        }
        else {
            player.setDestroyed(false);
        }

        animatedObjects.add(player);
        spawnAnimated(player);

        String[] ghostColor = {"red", "blue", "pink", "orange"};
        Fantomes.Couleur[] couleurs = {
            Fantomes.Couleur.ROUGE,
            Fantomes.Couleur.BLEU,
            Fantomes.Couleur.ROSE,
            Fantomes.Couleur.ORANGE
        };

        for (int i = 0; i < nbGhosts; i++) {
            int colorIndex = i % ghostColor.length;
            Sprite ghostSprite = spriteStore.getSprite("ghosts/" + ghostColor[colorIndex] + "/1");
            FantomeStrategy strategy = levelFactory.createGhostStrategy(i);
            Fantomes ghost = new Fantomes(
                    this,
                    0,
                    0,
                    ghostSprite,
                    couleurs[colorIndex],
                    strategy
            );

        spawnAnimated(ghost);
    }


        BonusGeneratorInterface bonusGenerator = levelFactory.createBonusGenerator();
        // ajout des PACGUM
        List<Cell> emptyCells = gameMap.getEmptyCells();
        nbGums = 0;  // mise à jour du compteur de pacgum

        for (Cell cell : emptyCells) { // Crée un item pour chaque cellule vide et le positionne
            IAnimated item = bonusGenerator.generateItem(this, cell, spriteStore);
            if (item != null) {
                item.setX(cell.getColumn() * spriteStore.getSpriteSize());
                item.setY(cell.getRow() * spriteStore.getSpriteSize());
                addAnimated(item);
            }
        }
    }

    /**
     * Incrémente le nombre de gommes à manger pour gagner.
     * Appelée automatiquement par les constructeurs de PacGum et MegaGum.
     */
    public void incrementGumCount() {
        this.nbGums++;
    }

    /**
     * Recentre le joueur sur la grille pour faciliter les virages.
     * @param axe "x" pour aligner horizontalement (avant un mouvement vertical),
     * "y" pour aligner verticalement (avant un mouvement horizontal).
     */
    private void realignPlayer(String axe) {
        int cellSize = spriteStore.getSpriteSize();

        if (axe.equals("x")) {
            int alignedX = (int) Math.round((double) player.getX() / cellSize) * cellSize;
            player.setX(alignedX);
        } else {
            int alignedY = (int) Math.round((double) player.getY() / cellSize) * cellSize;
            player.setY(alignedY);
        }
    }

    /**
     * Initialise les statistiques de cette partie.
     */
    private void initStatistics() {
        controller.bindLife(player.getPointDeVie());
        controller.bindScore(player.getScore());
    }

    /**
     * Fait apparaître un objet animé sur la carte du jeu.
     *
     * @param animated L'objet à faire apparaître.
     */
    private void spawnAnimated(IAnimated animated) {
        List<Cell> spawnableCells = gameMap.getEmptyCells();
        if (!spawnableCells.isEmpty()) {
            Cell cell = spawnableCells.get(RANDOM.nextInt(spawnableCells.size()));
            int x = cell.getColumn() * spriteStore.getSpriteSize();
            int y = cell.getRow() * spriteStore.getSpriteSize();
            animated.setX(x);
            animated.setY(y);
            addMoving(animated);
            if (animated.self() == player.self()) {
                this.spawnX = x;
                this.spawnY = y;
            }
        }
    }

    public void setMultiplicateur(double multiplicateur){
        this.multiplicateur = multiplicateur;
    }

    /**
     * Déplace le personnage du joueur vers le haut.
     */
    public void moveUp() {
        stopMoving();
        realignPlayer("x");
        player.setVerticalSpeed(-DEFAULT_SPEED * multiplicateur);
        player.setRotate(270);
    }

    /**
     * Déplace le personnage du joueur vers la droite.
     */
    public void moveRight() {
        stopMoving();
        realignPlayer("y");
        player.setHorizontalSpeed(DEFAULT_SPEED * multiplicateur);
        player.setRotate(0);
    }

    /**
     * Déplace le personnage du joueur vers le bas.
     */
    public void moveDown() {
        stopMoving();
        realignPlayer("x");
        player.setVerticalSpeed(DEFAULT_SPEED * multiplicateur);
        player.setRotate(90);
    }

    /**
     * Déplace le personnage du joueur vers la gauche.
     */
    public void moveLeft() {
        stopMoving();
        realignPlayer("y");
        player.setHorizontalSpeed(-DEFAULT_SPEED * multiplicateur);
        player.setRotate(180);
    }

    /**
     * Arrête le déplacement du joueur.
     */
    public void stopMoving() {
        player.setVerticalSpeed(0);
        player.setHorizontalSpeed(0);
    }

    /**
     * Récupére la cellule correspondant à la position d'un objet mobile.
     * Il s'agit de la cellule sur laquelle l'objet en question occupe le plus de place.
     *
     * @param animated L'objet mobile dont la cellule doit être récupérée.
     *
     * @return La cellule occupée par l'objet mobile.
     */
    private Cell getCellOf(IAnimated animated) {
        // On commence par récupérer la position du centre de l'objet.
        int midX = animated.getX() + (animated.getWidth() / 2);
        int midY = animated.getY() + (animated.getHeight() / 2);
        return getCellAt(midX, midY);
    }

    public Pacman getPlayer() {
        return player;
    }

    /**
     * Donne la cellule à la position donnée sur la carte.
     *
     * @param x La position en x de la cellule.
     * @param y La position en y de la cellule.
     *
     * @return La cellule à la position donnée.
     */
    public Cell getCellAt(int x, int y) {
        // On traduit cette position en position dans la carte.
        int row = y / spriteStore.getSpriteSize();
        int column = x / spriteStore.getSpriteSize();

        // On récupère enfin la cellule à cette position dans la carte.
        return gameMap.getAt(row, column);
    }

    /**
     * Ajoute un objet mobile dans le jeu.
     *
     * @param object L'objet à ajouter.
     */
    public void addMoving(IAnimated object) {
        movingObjects.add(object);
        addAnimated(object);
    }

    /**
     * Ajoute un objet animé dans le jeu.
     *
     * @param object L'objet à ajouter.
     */
    public void addAnimated(IAnimated object) {
        animatedObjects.add(object);
        controller.addAnimated(object);
        object.onSpawn();
    }

    /**
     * Supprime un objet animé dans le jeu.
     *
     * @param object L'objet à supprimer.
     */
    public void removeAnimated(IAnimated object) {
        animatedObjects.remove(object);
        movingObjects.remove(object);
        object.setDestroyed(true);
        object.onDespawn();
        object.onDestruction();
    }

    /**
     * Supprime tous les objets animé dans le jeu.
     */
    private void clearAnimated() {
        for (IAnimated animated : animatedObjects) {
            animated.onDespawn();
            animated.onDestruction();
        }
        animatedObjects.clear();
        movingObjects.clear();
    }

    private void nextLevel() {
        animation.stop();
        currentLevel++;

        if (currentLevel == 2) {
            setLevelFactory(new MediumLevelFactory()); //
            startNextLevel();

        } else if (currentLevel == 3) {
            setLevelFactory(new HardLevelFactory()); //
            startNextLevel();

        } else {
            gameOver("YOU WIN!");
        }
    }

    /**
     * Relance le jeu pour le nouveau niveau en conservant le score du joueur.
     */
    private void startNextLevel() {
        prepare();
        createAnimated();
        animation.start();
    }

    /**
     * Indique que le joueur a mangé une pac-gomme.
     *
     * @param gum La pac-gomme qui a été mangée.
     */
    public void pacGumEaten(IAnimated gum) {
        if (gum.isDestroyed()) {
            return;
        }

        nbGums--;
        removeAnimated(gum);

        if(nbGums <= 0) {
            gameOver("YOU WIN!");
            nextLevel();
        }
    }


    public void bonusEaten(IAnimated gum) {
        removeAnimated(gum);
    }


    /**
     * Indique que le joueur a mangé une méga-gomme.
     *
     * @param gum La méga-gomme qui a été mangée.
     */
    public void megaGumEaten(IAnimated gum) {
        if (gum.isDestroyed()) {
            return;
        }

        nbGums--;
        removeAnimated(gum);
        this.ghostMultiplier = 0;

        for (IAnimated animated : animatedObjects) {
            if (animated instanceof Fantomes fantome) {
                fantome.setState(new VulnerableState());
            }
            animated.becomeVulnerable();
        }

        if (nbGums <= 0) {
            gameOver("YOU WIN!");
            nextLevel();
        }
    }

    /**
     * Termine la partie lorsque le joueur est tué.
     */
    public void playerIsDead() {
        gameOver("YOU HAVE BEEN KILLED!");
    }

    /**
     * Termine la partie en cours.
     *
     * @param message Le message indiquant le résultat de la partie.
     */
    private void gameOver(String message) {
        animation.stop();
        controller.gameOver(message);
    }

    /**
     * Ajoute le score pour un fantôme mangé et incrémente le multiplicateur.
     */
    public void ghostEaten() {
        int scoreToAdd = BASE_GHOST_SCORE * (1 << ghostMultiplier);

        player.getScore().set(player.getScore().get() + scoreToAdd);
        ghostMultiplier++;
    }

}

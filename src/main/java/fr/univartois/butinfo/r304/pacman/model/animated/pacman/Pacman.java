package fr.univartois.butinfo.r304.pacman.model.animated.pacman;

import fr.univartois.butinfo.r304.pacman.model.IAnimated;
import fr.univartois.butinfo.r304.pacman.model.PacmanGame;
import fr.univartois.butinfo.r304.pacman.model.animated.bonus.Apple;
import fr.univartois.butinfo.r304.pacman.model.animated.bonus.Bell;
import fr.univartois.butinfo.r304.pacman.model.animated.bonus.Cherry;
import fr.univartois.butinfo.r304.pacman.model.animated.bonus.Orange;
import fr.univartois.butinfo.r304.pacman.model.animated.ghost.Fantomes;
import fr.univartois.butinfo.r304.pacman.model.animated.gums.PacGum;
import fr.univartois.butinfo.r304.pacman.view.Sprite;

import javafx.beans.property.IntegerProperty;

import java.util.Timer;
import java.util.TimerTask;

public class Pacman extends AbstractAnimated {
    protected IntegerProperty pointDeVie;
    protected IntegerProperty score;

    public Pacman(PacmanGame game, int x, int y, Sprite sprite, IntegerProperty pointDeVie, IntegerProperty score) {
        super(game, x, y, sprite);
        this.pointDeVie = pointDeVie;
        this.score = score;
    }

    public static String getSpriteIdentifier(int frame) {
        return switch (frame) {
            case 1 -> "pacman/closed";
            case 2 -> "pacman/half-open";
            case 3 -> "pacman/open";
            default -> "pacman/closed"; // Sécurité
        };    }

    public IntegerProperty getPointDeVie(){
        return this.pointDeVie;
    }

    public IntegerProperty getScore(){
        return this.score;
    }

    // Collision avec une Pac-Gomme
    public void onCollisionWithPacGum(IAnimated other){
        // On regarde que l'objet est bien une Pac-Gomme & qu'il n'a pas déjà été consommé
        if(other instanceof PacGum pacGum && !pacGum.isDestroyed()){
            this.score.set(this.score.getValue() + 1);
            pacGum.setDestroyed(true);
            game.pacGumEaten(pacGum);
        }
    }

    // Collision avec un Fantôme
    public void takeDamage() {
        this.pointDeVie.set(this.pointDeVie.getValue() - 1);
        if (this.pointDeVie.get() == 0) {
            game.playerIsDead();
        }
    }
    // Collision avec le bonus pomme
    public void onCollisionWithApple(IAnimated other){
        if(other instanceof Apple pomme){
            this.score.set(this.score.getValue() + 100);
            game.bonusEaten(pomme);
        }
        if(other instanceof Bell bell){
            this.score.set(this.score.getValue() + 100);
        }
    }

    // Collision avec le bonus cerise
    public void onCollisionWithCherry(IAnimated other){
        if(other instanceof Cherry cerise){
            this.pointDeVie.set(this.pointDeVie.getValue() + 1);
            game.bonusEaten(cerise);
        }
        if(other instanceof Bell bell){
            this.pointDeVie.set(this.pointDeVie.getValue() + 1);
        }
    }

    // Collision avec le bonus orange
    public void onCollisionWithOrange(IAnimated other){
        if(other instanceof Orange orange){
            game.setMultiplicateur(2.3);
            Timer timer = new Timer();
            // Creer un timer qui remettra la vitesse de base (dans le run) après les 5s
            TimerTask task1 = new TimerTask() {
                public void run() {
                    game.setMultiplicateur(1);
                }
            };
            timer.schedule(task1, 5000);
            game.bonusEaten(orange);
        }
        
        if(other instanceof Bell bell){
            game.setMultiplicateur(2.3);
            Timer timer = new Timer();
            // Creer un timer qui remettra la vitesse de base (dans le run) après les 5s
            TimerTask task1 = new TimerTask() {
                public void run() {
                    game.setMultiplicateur(1);
                }
            };
            timer.schedule(task1, 5000);
            game.bonusEaten(bell);
        }
    }
}
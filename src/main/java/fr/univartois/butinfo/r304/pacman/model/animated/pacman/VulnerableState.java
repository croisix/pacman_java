package fr.univartois.butinfo.r304.pacman.model.animated.pacman;

import fr.univartois.butinfo.r304.pacman.view.Sprite;

public class VulnerableState implements PacmanStateInterface {
    
    private final PacmanDecorator pacman;
    private long startTime;
    private static final long ANIMATION_SPEED = 150;
    
    public VulnerableState(PacmanDecorator pacman) {
        this.pacman = pacman;
        this.startTime = System.currentTimeMillis();
    }
    
    @Override
    public void onDamage() {
        pacman.getPointDeVie().set(pacman.getPointDeVie().get() - 1);
        if (pacman.getPointDeVie().get() <= 0) {
            pacman.game.playerIsDead();
            return;
        }
        pacman.setX(pacman.getOriginalX());
        pacman.setY(pacman.getOriginalY());
        pacman.getGame().stopMoving();
        pacman.setState(new InvulnerableState(pacman, 3000));
    }
    
    @Override
    public void update(long delta) {
        long elapsedTime = System.currentTimeMillis() - startTime;
        int frame = (int) ((elapsedTime / ANIMATION_SPEED) % 2) + 1;

        String spriteId = Pacman.getSpriteIdentifier(frame);
        Sprite newSprite = pacman.getGame().getSpriteStore().getSprite(spriteId);

        if (newSprite != null) {
            pacman.setSprite(newSprite);
        }
    }
}
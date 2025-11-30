package fr.univartois.butinfo.r304.pacman.model.animated.pacman;

import fr.univartois.butinfo.r304.pacman.view.Sprite;

public class SuperState implements PacmanStateInterface {

    private final PacmanDecorator pacman;
    private long startTime;
    private long remainingTime;
    private static final long ANIMATION_SPEED = 150;

    public SuperState(PacmanDecorator pacman) {
        this.pacman = pacman;
        this.startTime = System.currentTimeMillis();
        this.remainingTime = 10000;
    }

    @Override
    public void onDamage() {
    }

    @Override
    public void update(long delta) {
        remainingTime -= delta;

        long elapsedTime = System.currentTimeMillis() - startTime;
        int step = (int) ((elapsedTime / ANIMATION_SPEED) % 2);

        int frame = (step == 0) ? 1 : 3;

        String spriteId = Pacman.getSpriteIdentifier(frame);
        Sprite newSprite = pacman.getGame().getSpriteStore().getSprite(spriteId);

        if (newSprite != null) {
            pacman.setSprite(newSprite);
        }

        if (remainingTime <= 0) {
            pacman.setState(new VulnerableState(pacman));
        }
    }
}
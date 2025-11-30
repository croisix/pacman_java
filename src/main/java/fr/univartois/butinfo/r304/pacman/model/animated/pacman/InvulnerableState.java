package fr.univartois.butinfo.r304.pacman.model.animated.pacman;

public class InvulnerableState implements PacmanStateInterface {
    
    private long remainingTime;
    private final PacmanDecorator pacman;
    private long startTime;
    private static final long ANIMATION_SPEED = 150;
    

    public InvulnerableState(PacmanDecorator pacman, long durationMs) {
        this.pacman = pacman;
        this.remainingTime = durationMs;
        pacman.setInvulnerableAppearance();
    }
    
    @Override
    public void onDamage() {
    }
    
    @Override
    public void update(long delta) {
        remainingTime -= delta;

        if (remainingTime <= 0) {
            pacman.setVulnerableAppearance();
            pacman.setState(new VulnerableState(pacman));
        }
    }
}
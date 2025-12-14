package fr.univartois.butinfo.r304.pacman.model.animated.pacman;

public class InvulnerableState implements PacmanStateInterface {
    
    private long remainingTime;
    private final PacmanDecorator pacman;
    

    public InvulnerableState(PacmanDecorator pacman, long durationMs) {
        this.pacman = pacman;
        this.remainingTime = durationMs;
        pacman.setInvulnerableAppearance();
    }
    

    @Override
    public void onDamage() {
        /* does nothing because pacman is invulnerable */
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
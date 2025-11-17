package fr.univartois.butinfo.r304.pacman.model.animated;

public class InvulnerableState implements PacmanStateInterface {
    
    private long remainingTime;
    private final PacmanDecorator pacman;
    
    public InvulnerableState(PacmanDecorator pacman) {
        this(pacman, 1000);
    }
    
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
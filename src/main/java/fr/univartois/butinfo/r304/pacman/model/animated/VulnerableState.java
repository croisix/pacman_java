package fr.univartois.butinfo.r304.pacman.model.animated;

public class VulnerableState implements PacmanStateInterface {
    
    private final PacmanDecorator pacman;
    
    public VulnerableState(PacmanDecorator pacman) {
        this.pacman = pacman;
    }
    
    @Override
    public void onDamage() {
        pacman.getPointDeVie().set(pacman.getPointDeVie().get() - 1);

        if (pacman.getPointDeVie().get() <= 0) {
            pacman.game.playerIsDead();
            return;
        }
        pacman.setState(new InvulnerableState(pacman, 3000));
    }
    
    @Override
    public void update(long delta) {
    }
}
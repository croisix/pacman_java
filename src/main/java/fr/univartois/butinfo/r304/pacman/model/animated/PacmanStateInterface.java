

package fr.univartois.butinfo.r304.pacman.model.animated;


import fr.univartois.butinfo.r304.pacman.model.IAnimated;
import fr.univartois.butinfo.r304.pacman.model.animated.Pacman;


public interface PacmanStateInterface {


    void onDamage();
    void update(long delta);
}



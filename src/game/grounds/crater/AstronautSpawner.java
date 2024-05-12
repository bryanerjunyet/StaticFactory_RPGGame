package game.grounds.crater;

import edu.monash.fit2099.engine.positions.Location;
import game.actors.hostiles.SuspiciousAstronaut;

/**
 * A class that represents the SuspiciousAstronaut spawner.
 * Created by:
 * @author Er Jun Yet
 */
public class AstronautSpawner implements Spawner{

    /**
     * A method to spawn SuspiciousAstronaut and add it to the map.
     * @param location Location to spawn the SuspiciousAstronaut.
     */
    @Override
    public void spawnHostiles(Location location) {
        if (Math.random() <= 0.05 && !location.containsAnActor()) {
            location.addActor(new SuspiciousAstronaut());
        }
    }
}


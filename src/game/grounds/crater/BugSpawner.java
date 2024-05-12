package game.grounds.crater;

import edu.monash.fit2099.engine.positions.Location;
import game.actors.hostiles.AlienBug;

/**
 * A class that represents the AlienBug spawner.
 * Created by:
 * @author Er Jun Yet
 */
public class BugSpawner implements Spawner {

    /**
     * A method to spawn AlienBug hostile creature.
     * @param location Location to spawn the AlienBug.
     */
    @Override
    public void spawnHostiles(Location location) {
        if (Math.random() <= 0.1 && !location.containsAnActor()) {
            location.addActor(new AlienBug());
        }
    }

}
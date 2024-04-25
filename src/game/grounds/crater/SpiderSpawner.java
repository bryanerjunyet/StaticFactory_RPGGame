package game.grounds.crater;

import edu.monash.fit2099.engine.positions.Location;
import game.actors.hostiles.HuntsmanSpider;

/**
 * A class that represents the HuntsmanSpider spawner.
 * Edited by:
 * @author Er Jun Yet
 */
public class SpiderSpawner implements Spawner{
    /**
     * A method to spawn HuntsmanSpider.
     * @param location Location to spawn the HuntsmanSpider.
     */
    @Override
    public void spawnHostiles(Location location) {
        if (Math.random() <= 0.05 && !location.containsAnActor()) {
            location.addActor(new HuntsmanSpider());
        }
    }
}



package game.grounds.crater;

import edu.monash.fit2099.engine.positions.Location;
import game.actors.hostiles.AlienBug;

public class BugSpawner implements Spawner {

    @Override
    public void spawnHostiles(Location location) {
        if (Math.random() <= 0.1 && !location.containsAnActor()) {
            location.addActor(new AlienBug());
        } //test
    }

}
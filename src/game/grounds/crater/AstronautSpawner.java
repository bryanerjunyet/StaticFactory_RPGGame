package game.grounds.crater;

import edu.monash.fit2099.engine.positions.Location;
import game.actors.hostiles.SuspiciousAstronaut;

public class AstronautSpawner implements Spawner{

    @Override
    public void spawnHostiles(Location location) {
        if (Math.random() <= 0.05 && !location.containsAnActor()) {
            location.addActor(new SuspiciousAstronaut());
        }
    }
}


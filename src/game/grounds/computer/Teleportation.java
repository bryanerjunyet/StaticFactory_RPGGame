package game.grounds.computer;

import java.util.List;
import java.util.Map.Entry;

import edu.monash.fit2099.engine.positions.Location;

public interface Teleportation {

    List<Entry<String, Location>> teleportLocation(Location currentLocation);

    String getTeleportDevice();

}

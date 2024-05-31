package game.actions;

import java.util.Map.Entry;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.MoveActorAction;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.grounds.computer.Teleportation;

public class TeleportAction extends Action {
    private String teleportDevice;
    private String teleportLocationName;
    private Location teleportLocation;

    public TeleportAction(Teleportation teleportation, Entry<String, Location> teleportLocation) {
        this.teleportDevice = teleportation.getTeleportDevice();
        this.teleportLocationName = teleportLocation.getKey();
        this.teleportLocation = teleportLocation.getValue();
    }

    @Override
    public String execute(Actor actor, GameMap map) {
        MoveActorAction teleport = new MoveActorAction(teleportLocation, "to " + teleportLocationName + " with " + teleportDevice);
        String teleported = teleport.execute(actor, map);
        return teleported;
    }

    @Override
    public String menuDescription(Actor actor) {
        return actor + " teleport to " + teleportLocationName + " with " + teleportDevice;
    }


}

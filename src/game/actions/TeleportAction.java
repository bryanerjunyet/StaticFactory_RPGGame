package game.actions;

import java.util.Map.Entry;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.MoveActorAction;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;

public class TeleportAction extends Action {
    private String terminalName;
    private Location terminalLocation;


    public TeleportAction(Entry<String, Location> newTerminalStation) {
        this.terminalName = newTerminalStation.getKey();
        this.terminalLocation = newTerminalStation.getValue();
    }

    @Override
    public String execute(Actor actor, GameMap map) {
        MoveActorAction teleport = new MoveActorAction(terminalLocation, "to " + terminalName);
        return teleport.execute(actor, map);
    }

    @Override
    public String menuDescription(Actor actor) {
        return "Teleport to " + terminalName;
    }


}

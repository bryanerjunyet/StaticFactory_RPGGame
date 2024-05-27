package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.items.scraps.Narratable;
import game.status.Status;

import java.util.List;
import java.util.Random;

public class ListenAction extends Action {
    private final Narratable narratable;

    public ListenAction(Narratable narratable) {
        this.narratable = narratable;
    }

    @Override
    public String execute(Actor actor, GameMap map) {
        if (actor.hasCapability(Status.HOSTILE_TO_ENEMY)) {
            List<String> monologues = narratable.getMonologues(actor);

            String monologue = narratable + ": " + monologues.get(new Random().nextInt(monologues.size()));
            return monologue;
        }
        return "";
    }

    @Override
    public String menuDescription(Actor actor) {
        return actor + " listens to " + narratable;
    }
}

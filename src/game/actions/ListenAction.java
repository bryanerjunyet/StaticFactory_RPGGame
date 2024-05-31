package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.items.scraps.Narratable;
import java.util.List;

public class ListenAction extends Action {
    private final Narratable narratable;

    public ListenAction(Narratable narratable) {
        this.narratable = narratable;
    }

    @Override
    public String execute(Actor actor, GameMap map) {
        List<String> monologues = narratable.getMonologues(actor);
        String monologue = narratable + ": " + monologues.get((int) (Math.random() * monologues.size()));
        return monologue;
    }

    @Override
    public String menuDescription(Actor actor) {
        return actor + " listens to " + narratable;
    }
}

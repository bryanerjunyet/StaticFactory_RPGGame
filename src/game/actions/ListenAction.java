package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.items.devices.Narratable;
import java.util.ArrayList;
import java.util.List;

import game.items.devices.Monologue;

public class ListenAction extends Action {
    private final Narratable narratable;

    public ListenAction(Narratable narratable) {
        this.narratable = narratable;
    }

    @Override
    public String execute(Actor actor, GameMap map) {
        List<Monologue> validMonologues = new ArrayList<>();
        for (Monologue monologue : narratable.getMonologues(actor)) {
            if (monologue.isValid(actor)) {
                validMonologues.add(monologue);
            }
        }

        if (!validMonologues.isEmpty()) {
            String message = validMonologues.get((int) (Math.random() * validMonologues.size())).getMessage();
            return narratable + ": " + message;
        }

        return "";
    }

    @Override
    public String menuDescription(Actor actor) {
        return actor + " listens to " + narratable;
    }
}

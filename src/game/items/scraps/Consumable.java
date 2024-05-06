package game.items.scraps;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;

public interface Consumable {
    ActionList allowableActions(Actor owner);

    int getHitPoints();
}

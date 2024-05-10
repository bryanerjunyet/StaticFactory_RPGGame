package game.items.scraps;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import game.actions.CollectAction;

public class PotOfGold extends Item {
    public PotOfGold() {
        super("Pot of Gold", '$', true);
    }

    public ActionList allowableActions(Actor owner) {
        ActionList actions = new ActionList();
        actions.add(new CollectAction(this,10));
        return actions;
    }
}
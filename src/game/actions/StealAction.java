package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.items.PickUpAction;
import edu.monash.fit2099.engine.positions.GameMap;

public class StealAction extends Action {
    private Item stoleItem;

    public StealAction(Item newStoleItem) {
        this.stoleItem = newStoleItem;
    }

    @Override
    public String execute(Actor actor, GameMap map) {
        PickUpAction steal = new PickUpAction(stoleItem);
        return steal.execute(actor, map);
        // map.locationOf(actor).removeItem(stoleItem);
        // actor.addItemToInventory(stoleItem);
        // return actor + " stole " + stoleItem + " from the ground.";
    }

    @Override
    public String menuDescription(Actor actor) {
        return actor + " stole " + stoleItem + " from the ground.";
    }

}

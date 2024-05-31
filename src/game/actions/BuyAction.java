package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import game.items.scraps.Purchasable;

/**
 * This action represents that the actor can purchase things in the game.
 * This action deducts the price of the item from the actor's balance and adds
 * the purchased item to the actor's inventory.
 * Created by:
 * @author Chew Ken Yang and Ang Qiao Xin.
 * Modified by:
 * @author Gan Ruiqi
 */
public class BuyAction extends Action {

    private final Purchasable purchasable;
    private final int price;

    /**
     * @param purchasable the item to be purchased
     * @param price the price of the item
     */
    public BuyAction(Purchasable purchasable, int price) {
        this.purchasable = purchasable;
        this.price = price;
    }
    /**
     * Executes the purchase action.
     * Deducts the price from the actor's balance and adds the purchased item
     * to the actor's inventory if the payment process is successful.
     *
     * @param actor the actor performing the action
     * @param map the game map where the action is being executed
     * @return the outcome of the purchase
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        if (actor.getBalance() >= price) {
            actor.deductBalance(price);
            if (purchasable.buyProcess()) {
                actor.addItemToInventory((Item) purchasable);
                return actor + " purchases " + purchasable + " at the price of " + price + " gold";
            } else {
                return actor + " purchases " + purchasable + " but it has disappear with " + price + " gold";
            }
        }
        return actor + " needs "+ (price-actor.getBalance()) + " gold more to purchases "+ purchasable;
    }

    /**
     * Describe the BuyAction that has performed.
     * @param actor The actor performing the purchase.
     * @return the description of the purchase is done to be displayed on the menu.
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor + " purchases " + purchasable;
    }
}


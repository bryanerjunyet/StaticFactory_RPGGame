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
 * Edited by: Ang Qiao Xin.
 */
public class BuyAction extends Action {

    private Purchasable purchasable;
    private int price;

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
        actor.deductBalance(price);
        if(purchasable.paymentProcess()) {
            actor.addItemToInventory((Item) purchasable);
            String result = actor + " purchased " + purchasable + "at the price of " + price + " gold";
            return result;
        }
        String result = actor + " purchased " + purchasable + " but it has disappear with " + price + " gold";
        return result;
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


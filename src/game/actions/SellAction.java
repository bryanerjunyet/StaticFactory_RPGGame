package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import game.items.scraps.Purchasable;
import game.items.scraps.Sellable;

/**
 * This action represents that the actor can sell things in the game.
 * This action add the price of the item to the actor's balance and remove
 * the sold item from the actor's inventory.
 * Created by:
 * @author Gan Ruiqi
 */
public class SellAction extends Action {

    private final Sellable sellable;
    private final int price;

    /**
     * @param sellable the item to be sold
     * @param price the price of the item
     */
    public SellAction(Sellable sellable, int price) {
        this.sellable = sellable;
        this.price = price;
    }
    /**
     * Executes the sell action.
     * adds the price from the actor's balance and remove the purchased item
     * from the actor's inventory if the sell process is successful.
     *
     * @param actor the actor performing the action
     * @param map the game map where the action is being executed
     * @return the outcome of the purchase
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        for (Item item : actor.getItemInventory()) {
            if (item.toString().equals(sellable.toString())) {
                if(sellable.sellProcess(actor, map)) {
                    actor.addBalance(price);
                    actor.removeItemFromInventory(item);
                    return actor + " sells " + sellable + " and earn " + price + " golds";
                }
            }
        }
        return actor + " failed to sell " + sellable;
    }

    /**
     * Describe the SellAction that has performed.
     * @param actor The actor performing the purchase.
     * @return the description of the purchase is done to be displayed on the menu.
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor + " sells " + sellable;
    }
}


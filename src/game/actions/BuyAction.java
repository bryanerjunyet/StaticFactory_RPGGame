package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import game.items.scraps.Purchasable;


public class BuyAction extends Action {

    private Purchasable purchasable;
    private int price;

    /**
     * Constructor.
     *
     * @param purchasable the Actor to purchase
     */
    public BuyAction(Purchasable purchasable, int price) {
        this.purchasable = purchasable;
        this.price = price;
    }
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
     * Describe the AttackAction that has performed.
     * @param actor The actor performing the attack.
     * @return the description of the attack is done to be displayed on the menu.
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor + " purchases " + purchasable;
    }
}


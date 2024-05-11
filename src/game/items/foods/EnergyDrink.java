package game.items.foods;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import game.actions.HealAction;
import game.items.foods.Consumable;
import game.items.scraps.Purchasable;

/**
 * A class that represents an energy drink.
 * Edited by:
 * @author Chew Ken Yang and Ang Qiao Xin
 */

public class EnergyDrink extends Item implements Consumable, Purchasable {
    private int price;
    private int hitPoints;

    /**
     * Constructor for the EnergyDrink class.
     * Initializes the energy drink with its name, symbol, and availability.
     * Sets its price and hit points.
     */

    public EnergyDrink() {
        super("EnergyDrink", '*', true);
        this.price = 10;
        this.hitPoints = 1;
    }

    /**
     * Handles the purchase of the energy drink by the specified actor.
     *
     * @param actor the actor purchasing the energy drink
     * @return a message indicating the outcome of the purchase
     */

    public String buy(Actor actor){
        return actor + "bought" + this;
    }

    /**
     * Get the hit points restored by consuming the energy drink.
     *
     * @return the hit points restored by the energy drink
     */

    public int getHitPoints(){
        return hitPoints;
    }

    /**
     * Get the price of the energy drink.
     * There is a 20% chance that the price will be doubled.
     *
     * @return the price of the energy drink
     */

    public int getPrice(){
        if (Math.random() <= 0.2){
            return price * 2;
        }
        return price;
    }

    /**
     * Processes the payment for the energy drink.
     *
     * @return true if the payment process is successful, false otherwise
     */

    public boolean paymentProcess(){
        return true;
    }

    /**
     * Determines the actions that are allowable for the owner of the energy drink.
     * Allows the owner to consume the energy drink to restore hit points.
     *
     * @param owner the actor owning the energy drink
     * @return a list of allowable actions for the owner
     */

    public ActionList allowableActions(Actor owner) {
        ActionList actions = new ActionList();
        actions.add(new HealAction(this));
        return actions;
    }
}


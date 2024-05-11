package game.items.scraps;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;

/**
 * A class that represents a Toilet Paper Roll.
 * Edited by:
 * @author Chew Ken Yang and Ang Qiao Xin
 */

public class ToiletPaperRoll extends Item implements Purchasable {
    private int price;

    /**
     * Constructor for the ToiletPaperRoll class.
     * Initializes the toilet paper roll with its name, symbol, and availability.
     * Sets its price.
     */
    public ToiletPaperRoll() {
        super("ToiletPaperRoll", 's', true);
        this.price = 5;
    }

    /**
     * Get the price of the toilet paper roll.
     * There is a 75% chance that the price will be discounted by 4 gold.
     *
     * @return the price of the toilet paper roll
     */
    public int getPrice(){
        if (Math.random() <= 0.75){
            return (price - 4);
        }
        return price;
    }

    /**
     * Handles the purchase of the toilet paper roll by the specified actor.
     *
     * @param actor the actor purchasing the toilet paper roll
     * @return a message indicating the outcome of the purchase
     */
    public String buy(Actor actor){
        return actor + "bought" + this;
    }

    /**
     * Processes the payment for the toilet paper roll.
     *
     * @return true if the payment process is successful, false otherwise
     */
    public boolean paymentProcess(){
        return true;
    }
}

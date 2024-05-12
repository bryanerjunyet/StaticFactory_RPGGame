package game.items.scraps;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;

/**
 * A class that represents a Toilet Paper Roll.
 * Created by:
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
        super("Toilet Paper Roll", 's', true);
        this.price = 5;
    }

    /**
     * Get the price of the toilet paper roll.
     * There is a 75% chance that the price will be discounted by 4 gold.
     *
     * @return the price of the toilet paper roll
     */
    @Override
    public int getPrice(){
        if (Math.random() <= 0.75){
            return (price - 4);
        }
        return price;
    }


    /**
     * Processes the payment for the toilet paper roll.
     *
     * @return true if the payment process is successful, false otherwise
     */
    @Override
    public boolean paymentProcess(){
        return true;
    }
}

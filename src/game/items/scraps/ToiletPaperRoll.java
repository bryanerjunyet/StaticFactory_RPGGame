package game.items.scraps;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;

/**
 * A class that represents a Toilet Paper Roll.
 * Created by:
 * @author Chew Ken Yang and Ang Qiao Xin
 * Modified by:
 * @author Gan Ruiqi
 */

public class ToiletPaperRoll extends Item implements Purchasable,Sellable {
    private final int price;
    private static final double dieChance = 0.5;
    private static final double buyChance = 0.75;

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
    public int getBuyPrice(){
        if (Math.random() <= buyChance){
            return (price - 4);
        }
        return price;
    }

    /**
     * Processes the payment for the ToiletPaperRoll
     *
     * @return true if the payment process is successful, false otherwise
     */
    @Override
    public boolean buyProcess() {
        return true;
    }

    /**
     * Gets the sell price of the ToiletPaperRoll
     *
     * @return the price of the ToiletPaperRoll
     */
    public int getSellPrice(){
        return (price-4);
    }

    /**
     * Process of selling the ToiletPaperRoll
     * In this case, there is 50% chance the actor will die while trying to sell the ToiletPaperRoll
     *
     * @param actor the actor who sells the item
     * @param map the current game map
     * @return true indicating the sell process is successful
     */
    public boolean sellProcess(Actor actor, GameMap map){
        if (Math.random() <= dieChance) {
            actor.unconscious(actor, map);
            return false;
        }
        return true;
    }




}

package game.items.scraps;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

/**
 * An interface representing items that can be purchased in the game.
 * Created by:
 * @author Ang Qiao Xin
 */

public interface Purchasable {

    /**
     * Gets the price of the item.
     *
     * @return the price of the item
     */
    default int getBuyPrice() {
        return 0;
    }

    default int getSellPrice() {
        return 0;
    }

    /**
     * Handles the purchase of the item by the specified actor.
     *
     * @param actor the actor purchasing the item
     * @return a message indicating the outcome of the purchase
     */
    default String purchase(Actor actor){
        return actor + " purchases " + this;
    };

    /**
     * Processes the payment for the item.
     *
     * @return true if the payment process is successful, false otherwise
     */
    default boolean buyProcess(){
        return true;
    };

    default boolean sellProcess(Actor actor, GameMap map){
        return true;
    }


}

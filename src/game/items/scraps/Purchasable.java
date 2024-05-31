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
    int getBuyPrice();

    /**
     * Processes the payment for the item.
     *
     * @return true if the payment process is successful, false otherwise
     */
    boolean buyProcess();


}

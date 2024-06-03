package game.items.scraps;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;

/**
 * A class that represents a large bolt.
 *
 * @author Edited by: Er Jun Yet
 * @author Modified by: Gan Ruiqi
 */
public class LargeBolt extends Item implements Sellable {
    /**
     * The price of the LargeBolt.
     */
    private final int PRICE;

    /**
     * Constructor of LargeBolt.
     */
    public LargeBolt() {
        super("Large bolt", '+', true);
        this.PRICE = 25;
        this.addCapability(ItemStatus.CAN_SELL);
    }

    /**
     * Gets the sell price of the LargeBolt
     *
     * @return the price of the LargeBolt
     */
    @Override
    public int getSellPrice(){
        return PRICE;
    }

    /**
     * Process of selling the LargeBolt.
     * In this case, the sell process always succeeds.
     *
     * @param actor the actor who sells the item
     * @param map the current game map
     * @return true indicating the sell process is successful
     */
    @Override
    public boolean sellProcess(Actor actor, GameMap map) {
        return true;
    }
}

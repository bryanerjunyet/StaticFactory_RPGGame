package game.items.scraps;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;

/**
 * A class that represents a large bolt.
 * Edited by:
 * @author Er Jun Yet
 * Modified by:
 * @author Gan Ruiqi
 */
public class LargeBolt extends Item implements Sellable {

    private final int price;

    /**
     * Constructor of LargeBolt.
     */
    public LargeBolt() {
        super("Large bolt", '+', true);
        this.price = 25;
    }

    /**
     * Gets the sell price of the LargeBolt
     *
     * @return the price of the LargeBolt
     */
    public int getSellPrice(){
        return price;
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

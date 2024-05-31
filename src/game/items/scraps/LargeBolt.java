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

    public int getSellPrice(){
        return price;
    }

    @Override
    public boolean sellProcess(Actor actor, GameMap map) {
        return true;
    }
}

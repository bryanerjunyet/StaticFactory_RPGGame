package game.items.foods.fruits;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.items.scraps.ItemStatus;
import game.items.scraps.Sellable;

/**
 * A class that represents a large Fruit.
 * Edited by:
 * @author Er Jun Yet
 * Modified by:
 * @author Gan Ruiqi
 *
 */
public class LargeFruit extends Fruit implements Sellable {

    private final int price;

    /**
     * Constructor of LargeFruit.
     */
    public LargeFruit() {
        super("Big fruit", 'O', 2);
        this.price = 30;
        this.addCapability(ItemStatus.CAN_SELL);
    }

    /**
     * Gets the sell price of the LargeFruit
     *
     * @return the price of the LargeFruit
     */
    @Override
    public int getSellPrice() {
        return price;
    }

    /**
     * Process of selling the LargeFruit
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


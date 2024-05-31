package game.items.foods.fruits;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.items.scraps.Purchasable;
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
    }

    @Override
    public int getSellPrice() {
        return price;
    }

    @Override
    public boolean sellProcess(Actor actor, GameMap map) {
        return true;
    }
}


package game.items.foods.fruits;

import game.items.scraps.Purchasable;

/**
 * A class that represents a large Fruit.
 * Edited by:
 * @author Er Jun Yet
 * Modified by:
 * @author Gan Ruiqi
 *
 */
public class LargeFruit extends Fruit implements Purchasable {

    private final int price;

    /**
     * Constructor of LargeFruit.
     */
    public LargeFruit() {
        super("Big fruit", 'O', 2);
        this.price = 30;
    }

    public int getSellPrice() {
        return price;
    }
}


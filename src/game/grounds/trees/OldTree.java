package game.grounds.trees;

import game.grounds.trees.treefeatures.FruitFeature;
import game.grounds.trees.treetypes.FruitTree;
import game.items.foods.fruits.Fruit;
import game.items.foods.fruits.LargeFruit;

/**
 * A class that represents a old Inheritree.
 *
 * @author Created by: Er Jun Yet
 * @author Modified by: Chew Ken Yang
 */
public class OldTree extends Inheritree implements FruitTree{
    /**
     * The fruit production of the old tree.
     */
    private final double FRUIT_PRODUCTION = 0.3;

    /**
     * Constructor of old Inheritree.
     */
    public OldTree() {
        super('T', 14);
        this.treeFeatures.add(new FruitFeature(this, FRUIT_PRODUCTION));
    }

    /**
     * A method that produces a large fruit.
     *
     * @return Fruit The large fruit produced.
     */
    @Override
    public Fruit produceFruit() {
        return new LargeFruit();
    }

}
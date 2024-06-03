package game.grounds.trees;

import game.grounds.trees.treefeatures.FruitFeature;
import game.grounds.trees.treefeatures.MatureFeature;
import game.grounds.trees.treetypes.FruitTree;
import game.grounds.trees.treetypes.ImmatureTree;
import game.items.foods.fruits.Fruit;
import game.items.foods.fruits.SmallFruit;

/**
 * A class that represents a sapling Inheritree.
 *
 * @author Created by: Er Jun Yet
 * @author Modified by: Chew Ken Yang
 */
public class Sapling extends Inheritree implements ImmatureTree, FruitTree{
    /**
     * The growth limit of the sapling.
     */
    private final int GROWTH_LIMIT;

    /**
     * The fruit production of the sapling.
     */
    private final double FRUIT_PRODUCTION = 0.3;

    /**
     * Constructor of sapling Inheritree.
     */
    public Sapling() {
        super('t', 3);
        this.GROWTH_LIMIT = 9;
        this.treeFeatures.add(new MatureFeature(this, GROWTH_LIMIT));
        this.treeFeatures.add(new FruitFeature(this, FRUIT_PRODUCTION));
    }

    /**
     * A method that returns the next mature stage of the sapling.
     *
     * @return Inheritree The next mature stage of the sapling.
     */
    @Override
    public Inheritree nextMatureStage(){
        return new YoungTree();
    }

    /**
     * A method that produces a small fruit.
     *
     * @return Fruit The small fruit produced.
     */
    @Override
    public Fruit produceFruit() {
        return new SmallFruit();
    }

}
package game.grounds.trees;

import edu.monash.fit2099.engine.positions.Location;
import game.grounds.trees.treefeatures.FruitFeature;
import game.grounds.trees.treefeatures.GrowthStage;
import game.items.foods.fruits.SmallFruit;

/**
 * A class that represents a young Inheritree.
 * Edited by:
 * @author Er Jun Yet
 */
public class Sapling extends Inheritree {
    private final int GROWTH_LIMIT;
    private final double FRUIT_PRODUCTION = 0.3;
    /**
     * Constructor of young Inheritree.
     */
    public Sapling() {
        super('t', 3);
        this.GROWTH_LIMIT = 9;
        this.treeFeatures.add(new GrowthStage(this, GROWTH_LIMIT));
        this.treeFeatures.add(new FruitFeature(new SmallFruit(), FRUIT_PRODUCTION));
    }

    @Override
    public void nextGrowthStage(Location location){
        location.setGround(new YoungTree());
    }
}

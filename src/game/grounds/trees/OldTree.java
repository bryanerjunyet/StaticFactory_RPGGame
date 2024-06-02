package game.grounds.trees;

import edu.monash.fit2099.engine.positions.Location;
import game.grounds.trees.treefeatures.FruitFeature;
import game.items.foods.fruits.LargeFruit;
import game.items.foods.fruits.SmallFruit;

/**
 * A class that represents a mature Inheritree.
 * Edited by:
 * @author Er Jun Yet
 */
public class OldTree extends Inheritree {

    private final double FRUIT_PRODUCTION = 0.3;

    /**
     * Constructor of mature Inheritree.
     */
    public OldTree() {
        super('T', 14);
        this.treeFeatures.add(new FruitFeature(new LargeFruit(), FRUIT_PRODUCTION));
    }

    @Override
    public void nextGrowthStage(Location location) {
        location.setGround(new OldTree());
    }
}


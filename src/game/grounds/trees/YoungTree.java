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
public class YoungTree extends Inheritree {
    private final int GROWTH_LIMIT;
    /**
     * Constructor of young Inheritree.
     */
    public YoungTree() {
        super('y', 9);
        this.GROWTH_LIMIT = 14;
        this.treeFeatures.add(new GrowthStage(this, GROWTH_LIMIT));
    }

    @Override
    public void nextGrowthStage(Location location){
        location.setGround(new OldTree());
    }
}

package game.grounds.trees;

import game.grounds.trees.treefeatures.MatureFeature;
import game.grounds.trees.treetypes.ImmatureTree;

/**
 * A class that represents a sprout Inheritree.
 *
 * @author Created by: Er Jun Yet
 * @author Modified by: Chew Ken Yang
 */
public class Sprout extends Inheritree implements ImmatureTree{
    /**
     * The growth limit of the sprout.
     */
    private final int GROWTH_LIMIT;

    /**
     * Constructor of sprout Inheritree.
     */
    public Sprout() {
        super(',', 0);
        this.GROWTH_LIMIT = 3;
        this.treeFeatures.add(new MatureFeature(this, GROWTH_LIMIT));
    }

    /**
     * A method that returns the next mature stage of the sprout.
     *
     * @return Inheritree The next mature stage of the sprout.
     */
    @Override
    public Inheritree nextMatureStage(){
        return new Sapling();
    }
}
package game.grounds.trees.treefeatures;

import edu.monash.fit2099.engine.positions.Location;
import game.grounds.trees.Inheritree;
import game.grounds.trees.treetypes.ImmatureTree;

/**
 * A class that represents a MatureFeature of a tree.
 *
 * @author Created by: Er Jun Yet and Chew Ken Yang
 */
public class MatureFeature implements TreeFeature{
    /**
     * The ImmatureTree object that represents the tree.
     */
    private ImmatureTree immatureTree;

    /**
     * The growth limit of the tree.
     */
    private final int GROWTH_LIMIT;

    /**
     * Constructor of MatureFeature.
     *
     * @param immatureTree The ImmatureTree object that represents the tree.
     * @param growthLimit The growth limit of the tree.
     */
    public MatureFeature(ImmatureTree immatureTree, int growthLimit){
        this.immatureTree = immatureTree;
        this.GROWTH_LIMIT = growthLimit;

    }

    /**
     * A method that exhibits the mature feature of the tree.
     *
     * @param location The location of the tree.
     */
    @Override
    public void exhibitFeature(Location location) {
        if (immatureTree.getAge() >= GROWTH_LIMIT){
            Inheritree matureTree = immatureTree.nextMatureStage();
            location.setGround(matureTree);
        }
    }
}
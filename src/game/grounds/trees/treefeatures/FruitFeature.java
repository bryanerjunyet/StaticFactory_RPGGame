package game.grounds.trees.treefeatures;

import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.Location;
import game.grounds.trees.treetypes.FruitTree;

/**
 * A class that represents a FruitFeature of a tree.
 *
 * @author Created by: Er Jun Yet and Chew Ken Yang
 */
public class FruitFeature implements TreeFeature{
    /**
     * The FruitTree object that represents the tree.
     */
    private final FruitTree fruitTree;

    /**
     * The fruit production rate of the tree.
     */
    private final double FRUIT_PRODUCTION;

    /**
     * Constructor of FruitFeature.
     *
     * @param fruitTree The FruitTree object that represents the tree.
     * @param fruitProductiion The fruit production rate of the tree.
     */
    public FruitFeature(FruitTree fruitTree, double fruitProductiion) {
        this.fruitTree = fruitTree;
        this.FRUIT_PRODUCTION = fruitProductiion;
    }

    /**
     * A method that exhibits the fruit feature of the tree.
     *
     * @param location The location of the tree.
     */
    @Override
    public void exhibitFeature(Location location) {
        if (Math.random() <= FRUIT_PRODUCTION){
            for (Exit exit : location.getExits()) {
                Location destination = exit.getDestination();
                destination.addItem(fruitTree.produceFruit());
                break;
            }
        }
    }
}
package game.grounds.trees.treetypes;

import game.grounds.trees.Inheritree;

/**
 * An interface that represents an immature tree.
 *
 * @author Created by: Er Jun Yet
 */
public interface ImmatureTree {

    /**
     * A method that returns the age of the tree.
     *
     * @return The age of the tree.
     */
    int getAge();

    /**
     * A method that returns the next mature stage of the tree.
     *
     * @return The next mature stage of the tree.
     */
    Inheritree nextMatureStage();

}

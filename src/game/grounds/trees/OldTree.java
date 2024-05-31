package game.grounds.trees;

import edu.monash.fit2099.engine.positions.Location;
import game.items.foods.fruits.LargeFruit;

/**
 * A class that represents a mature Inheritree.
 * Edited by:
 * @author Er Jun Yet
 */
public class OldTree extends Inheritree {

    /**
     * Constructor of mature Inheritree.
     */
    public OldTree() {
        super('T', 14);
    }

    /**
     * The mature Inheritree experience the passage of time by dropping large fruits occasionally.
     * @param location The location of the mature Inheritree.
     */
    @Override
    public void tick(Location location) {
        dropFruit(location, new LargeFruit(), 0.3);
        age++;
    }
}


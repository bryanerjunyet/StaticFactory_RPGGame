package game.grounds.trees;

import edu.monash.fit2099.engine.positions.Location;
import game.items.foods.fruits.SmallFruit;

/**
 * A class that represents a young Inheritree.
 * Edited by:
 * @author Er Jun Yet
 */
public class Sapling extends Inheritree {
    /**
     * Constructor of young Inheritree.
     */
    public Sapling() {
        super('t', 3);
    }

    /**
     * The young Inheritree experience the passage of time by dropping small fruits occasionally.
     * @param location The location of the young Inheritree.
     */
    @Override
    public void tick(Location location) {
        if (age == 9) {
            YoungTree youngTree = new YoungTree();
            location.setGround(youngTree);
            youngTree.tick(location);
        } else {
            dropFruit(location, new SmallFruit(), 0.3);
            age++;
        }
    }
}

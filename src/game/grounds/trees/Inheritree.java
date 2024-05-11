package game.grounds.trees;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.items.foods.fruits.Fruit;

/**
 * A class that represents a Inheritree.
 * Edited by:
 * @author Er Jun Yet
 */
public abstract class Inheritree extends Ground {
    protected int age;

    /**
     * Constructor of Inheritree.
     *
     * @param newInheritreeDisplay The representation of Inheritree type to display.
     * @param newAge The age of the Inheritree.
     */
    public Inheritree(char newInheritreeDisplay, int newAge) {
        super(newInheritreeDisplay);
        this.age = newAge;
    }

    /**
     * A method to produce the fruit surrounding the Inheritree.
     *
     * @param treeLocation The location of the tree.
     * @param fruit The fruit to be produced.
     * @param production The production rate of the fruit.
     */
    public void dropFruit(Location treeLocation, Fruit fruit, double production) {
        if (Math.random() <= production){
            for (Exit exit : treeLocation.getExits()) {
                Location destination = exit.getDestination();
                destination.addItem(fruit);
                break;
            }
        }
    }

    /**
     * A checking method to check no actor is allowed climb on tree.
     * @param actor the Actor to check
     * @return A false value for any actor that attempt to climb on tree.
     */
    @Override
    public boolean canActorEnter(Actor actor) {
        return false;
    }

}


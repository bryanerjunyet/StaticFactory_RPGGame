package game.grounds.trees;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.grounds.trees.treefeatures.GrowthFeature;
import game.grounds.trees.treefeatures.TreeFeature;
import game.items.foods.fruits.Fruit;

import java.util.ArrayList;
import java.util.List;

/**
 * A class that represents a Inheritree.
 * Edited by:
 * @author Er Jun Yet
 */
public abstract class Inheritree extends Ground {
    protected int age;
    protected List<TreeFeature> treeFeatures = new ArrayList<>();

    /**
     * Constructor of Inheritree.
     *
     * @param newInheritreeDisplay The representation of Inheritree type to display.
     * @param newAge The age of the Inheritree.
     */

    public Inheritree(char newInheritreeDisplay, int newAge) {
        super(newInheritreeDisplay);
        this.age = newAge;
        this.treeFeatures.add(new GrowthFeature(this));
    }

    public int getAge(){
        return age;
    }

    public void grow(){
        age++;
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

    @Override
    public void tick(Location location) {
        for (TreeFeature treeFeature: treeFeatures){
            treeFeature.exhibitFeature(location);
        }
    }

    public abstract void nextGrowthStage(Location location);
}


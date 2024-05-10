package game.items.fruits;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import game.actions.HealAction;
import game.items.scraps.Consumable;

/**
 * A class that represents a general Fruit.
 * Edited by:
 * @author Er Jun Yet
 */
public abstract class Fruit extends Item implements Consumable {
    private String fruit;
    private int hitPoints;

    /**
     * Constructor of Fruit.
     * @param newFruit The name of this Fruit
     * @param newFruitDisplay The representation of Inheritree type to display.
     * @param newHitPoints The hitpoints that this Fruit posses.
     */
    public Fruit(String newFruit, char newFruitDisplay, int newHitPoints) {
        super(newFruit, newFruitDisplay, true);
        this.fruit = newFruit;
        this.hitPoints = newHitPoints;
    }

    /**
     * Return the current fruit.
     * @return The current fruit.
     */
    public String getFruit() {
        return fruit;
    }

    /**
     * Return the current fruit's hitpoints possess.
     * @return The current fruit's hitpoints possess.
     */
    public int getHitPoints() {
        return hitPoints;
    }

    public String consume(Actor actor){
        return actor + " consumed " + this;
    }

    /**
     * List of allowable actions that the fruit can perform to the current actor.
     *
     * @param owner the actor that owns the fruit.
     * @return The HealAction that the actor that perform.
     */
    @Override
    public ActionList allowableActions(Actor owner) {
        ActionList actions = new ActionList();
        actions.add(new HealAction(this));
        return actions;
    }

}

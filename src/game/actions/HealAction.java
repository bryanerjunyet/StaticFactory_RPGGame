package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.items.fruits.Fruit;

/**
 * Class representing the HealAction to an Actor
 * Edited by:
 * @author Er Jun Yet
 */
public class HealAction extends Action {
    private Fruit fruit;
    private int hitPoints;

    /**
     * Constructor.
     *
     * @param fruit The fruit that puts on the healing power.
     */
    public HealAction(Fruit fruit) {
        this.fruit = fruit;
        this.hitPoints = fruit.getHitPoints();
    }

    /**
     * Perform the HealAction.
     *
     * @param actor The actor obtaining the healing.
     * @param map The map the actor is on.
     * @return a description of the healing is done.
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        actor.heal(hitPoints);
        actor.removeItemFromInventory(fruit);
        return actor + " consumed " + fruit.getFruit() + " to heal " + hitPoints + " points.";
    }

    /**
     * Describe the HealAction that has performed.
     * @param actor The actor obtaining the healing.
     * @return the description of the healing is done to be displayed on the menu.
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor + " consumes " + fruit.getFruit() + " to heal " + hitPoints + " points.";
    }
}

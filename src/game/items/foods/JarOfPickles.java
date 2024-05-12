package game.items.foods;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import game.actions.HealAction;
import game.actions.HurtAction;

import java.util.Random;

/**
 * A class that represents the jar of pickles.
 * Created by:
 * @author Gan Ruiqi
 */
public class JarOfPickles extends Item implements Consumable {
    private int hitPoints;

    /**
     * Constructor.
     */
    public JarOfPickles() {
        super("Jar Of Pickles", 'n', true);
        this.hitPoints = 1;
    }

    /**
     * Getter for the hit points of the JarOfPickles.
     *
     * @return The hit points of the JarOfPickles.
     */
    @Override
    public int getHitPoints() {
        return hitPoints;
    }

    /**
     * Returns a list of allowable actions for the owner of the JarOfPickles.
     *
     * @param owner The actor owning the JarOfPickles.
     * @return An ActionList containing the allowable actions, including HealAction or HurtAction.
     */
    @Override
    public ActionList allowableActions(Actor owner) {
        ActionList actions = new ActionList();
        if (Math.random() <= 0.5) {
            actions.add(new HealAction(this));
        }
        else  {
            actions.add(new HurtAction(this));
        }
        return actions;
    }
}

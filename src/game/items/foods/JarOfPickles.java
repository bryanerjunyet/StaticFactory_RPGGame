package game.items.foods;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import game.actions.HealAction;
import game.actions.HurtAction;
import game.items.scraps.Sellable;


/**
 * A class that represents the jar of pickles.
 * Created by:
 * @author Gan Ruiqi
 */
public class JarOfPickles extends Item implements Consumable, Sellable {
    private final int hitPoints;
    private final int price;
    private static final double expireChance = 0.5;
    private static final double sellChance = 0.5;

    /**
     * Constructor.
     */
    public JarOfPickles() {
        super("Jar Of Pickles", 'n', true);
        this.hitPoints = 1;
        this.price = 25;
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
        if (Math.random() <= expireChance) {
            actions.add(new HurtAction(this));
        }
        else  {
            actions.add(new HealAction(this));
        }
        return actions;
    }

    /**
     * Gets the sell price of the JarOfPickles
     * In this case, there will be a 25% chance that JarOfPickles is 50 golds
     *
     * @return the price of the JarOfPickles
     */
    @Override
    public int getSellPrice() {
        if (Math.random() <= sellChance) {
            return price * 2;
        }
        return price;
    }

    /**
     * Process of selling the JarOfPickles
     * In this case, the sell process always succeeds.
     *
     * @param actor the actor who sells the item
     * @param map the current game map
     * @return true indicating the sell process is successful
     */
    @Override
    public boolean sellProcess(Actor actor, GameMap map) {
        return true;
    }

}

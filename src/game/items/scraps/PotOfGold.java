package game.items.scraps;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import game.actions.CollectAction;

/**
 * A class that represents the pot of gold that has gold inside.
 * Created by:
 * @author Gan Ruiqi
 */
public class PotOfGold extends Item implements Sellable {

    private final int price;
    private static final double sellChance = 0.25 ;
    /**
     * Constructor.
     */
    public PotOfGold() {
        super("Pot of Gold", '$', true);
        this.price = 500;
    }

    /**
     * Returns a list of allowable actions for the owner of the PotOfGold.
     *
     * @param owner The actor owning the PotOfGold.
     * @return An ActionList containing the allowable actions, including CollectAction.
     */
    @Override
    public ActionList allowableActions(Actor owner) {
        ActionList actions = new ActionList();
        actions.add(new CollectAction(this,10));
        return actions;
    }

    @Override
    public int getSellPrice() {
        if (Math.random() <= sellChance) {
            return 0;
        }
        return price;
    }

    @Override
    public boolean sellProcess(Actor actor, GameMap map) {
        return true;
    }

}
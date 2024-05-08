package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.weapons.Weapon;

public class BuyAction extends Action {

    private Actor purchase;

    /**
     * Constructor.
     *
     * @param purchase the Actor to purchase
     */
    public BuyAction(Actor purchase) {
        this.purchase = purchase;
    }
    @Override
    public String execute(Actor actor, GameMap map) {

        String result = actor + " " + purchase;
        return result;
    }

    /**
     * Describe the AttackAction that has performed.
     * @param actor The actor performing the attack.
     * @return the description of the attack is done to be displayed on the menu.
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor + " purchases " + purchase;
    }
}

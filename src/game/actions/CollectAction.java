package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.items.scraps.PotOfGold;

public class CollectAction extends Action {
    private PotOfGold potOfGold;
    private int gold;

    public CollectAction(PotOfGold potOfGold,int gold) {
        this.potOfGold= potOfGold;
        this.gold = gold;
    }

    @Override
    public String execute(Actor actor, GameMap map) {
        actor.addBalance(gold);
        actor.removeItemFromInventory(potOfGold);
        return actor + " takes "+ gold + " golds out from " + potOfGold;
    }

    @Override
    public String menuDescription(Actor actor) {
        return actor + " takes gold out from " + potOfGold;
    }
}

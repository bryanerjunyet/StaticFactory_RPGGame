package game.grounds;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
//import game.actions.IncreaseMaxHealthAction;
import game.actions.HealAction;
import game.items.scraps.Consumable;

/**
 * A class that represents a puddle.
 * Checked by:
 * @author Er Jun Yet
 */
public class Puddle extends Ground implements Consumable {
    /**
     * A constructor of puddle.
     */
    private int hitPoints;
    public Puddle() {
        super('~');
        this.hitPoints = 1;
    }

//    public ActionList allowableActions(Actor actor, Location location, String direction) {
//        ActionList actions = new ActionList();
//        if (location.containsAnActor()) {
//            actions.add(new IncreaseMaxHealthAction(this,getHitPoints()));
//            return actions;
//        }
//        return actions;
//    }
        public ActionList allowableActions(Actor actor, Location location, String direction) {
        ActionList actions = new ActionList();
        if (location.containsAnActor()) {
            actions.add(new HealAction(this));
            return actions;
        }
        return actions;
    }

    public String consume(Actor actor){
        actor.modifyAttributeMaximum(BaseActorAttributes.HEALTH, ActorAttributeOperations.INCREASE,getHitPoints());
        return actor + " drinks from " + this ;
    }

    public String toString() {
        return "a random puddle of water";
    }


    public int getHitPoints() {
        return hitPoints;
    }
}

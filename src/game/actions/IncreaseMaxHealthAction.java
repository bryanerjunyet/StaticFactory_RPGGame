package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.GameMap;
import game.grounds.Puddle;

public class IncreaseMaxHealthAction extends Action {
    private Puddle puddle;
    private int hitPoint;

    public IncreaseMaxHealthAction(Puddle puddle,int hitPoint) {
        this.puddle = puddle;
        this.hitPoint = hitPoint;
    }
    @Override
    public String execute(Actor actor, GameMap map) {
        actor.modifyAttributeMaximum(BaseActorAttributes.HEALTH, ActorAttributeOperations.INCREASE,hitPoint);
        return actor + " drinks from a " + puddle.toString() ;
    }

    @Override
    public String menuDescription(Actor actor) {
        return actor + " drinks from a " + puddle.toString()  + " and the increase max health by 1" ;
    }
}

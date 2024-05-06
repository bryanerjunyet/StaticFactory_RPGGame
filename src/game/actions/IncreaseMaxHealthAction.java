package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.GameMap;
import game.grounds.Puddle;

public class IncreaseMaxHealthAction extends Action {
    private Puddle puddle;

    public IncreaseMaxHealthAction(Puddle puddle) {
        this.puddle = puddle;
    }
    @Override
    public String execute(Actor actor, GameMap map) {
        actor.modifyAttributeMaximum(BaseActorAttributes.HEALTH, ActorAttributeOperations.INCREASE,1);
        return actor + " drinks from a " + puddle.getClass() ;
    }

    @Override
    public String menuDescription(Actor actor) {
        return actor + " drinks from a " + puddle.getClass()  + " and the increase max health by 1" ;
    }
}

package game.items.weapons;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Location;
import edu.monash.fit2099.engine.weapons.WeaponItem;
import game.status.Status;
import game.actions.AttackAction;

/**
 * A class that represents a metal pipe.
 * Edited by:
 * @author Er Jun Yet
 */
public class MetalPipe extends WeaponItem {
    /**
     * Constructor of MetalPipe.
     *
     */
    public MetalPipe() {
        super("Metal pipe", '!', 1, "hits", 20);
    }

    /**
     * List of allowable actions that MetalPipe allows its owner do to other actor.
     * @param otherActor the other actor
     * @param location the location of the other actor
     * @return The AttackAction that the actor can perform on other actor.
     */
    @Override
    public ActionList allowableActions(Actor otherActor, Location location) {
        ActionList actions = new ActionList();
        if (otherActor.hasCapability(Status.HOSTILE_TO_PLAYER))
            actions.add(new AttackAction(otherActor, String.format("(%d,%d)", location.x(), location.y()), this));
        return actions;
    }

}

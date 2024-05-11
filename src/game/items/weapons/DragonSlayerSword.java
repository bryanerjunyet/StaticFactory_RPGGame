package game.items.weapons;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Location;
import edu.monash.fit2099.engine.weapons.WeaponItem;
import game.actions.AttackAction;
import game.items.scraps.Purchasable;
import game.status.Status;

/**
 * A class that represents a Dragon Slayer Sword.
 * Edited by:
 * @author Chew Ken Yang
 */

public class DragonSlayerSword extends WeaponItem implements Purchasable {

    private int price;
    private int hitPoints;

    public DragonSlayerSword() {
        super("Dragon Slayer Sword" , 'x' ,50 , "slashes",75);
        //super("Dragon Slayer Sword", 'x', 50);
        this.price = 100;
        this.hitPoints = 1;
    }


    public String buy(Actor actor){
        return actor + "bought" + this;
    }

    public int getHitPoints(){
        return hitPoints;
    }

    public int getPrice(){
        return price;
    }

    public boolean paymentProcess(){
        if (Math.random() <= 0.5){
            return false;
        }
        return true;
    }
    @Override
    public ActionList allowableActions(Actor otherActor, Location location) {
        ActionList actions = new ActionList();
        if (otherActor.hasCapability(Status.HOSTILE_TO_PLAYER))
            actions.add(new AttackAction(otherActor, String.format("(%d,%d)", location.x(), location.y()), this));
        return actions;
    }
}

package game.items.scraps;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import game.actions.HealAction;

/**
 * A class that represents an energy drink.
 * Edited by:
 * @author Chew Ken Yang
 */

public class EnergyDrink extends Item implements Consumable, Purchasable {
    private int price;
    private int hitPoints;
    public EnergyDrink() {
        super("EnergyDrink", '*', true);
        this.price = 10;
        this.hitPoints = 1;
    }

    public String consume(Actor actor){
        return actor + " consumed " + this;
    }

    public String buy(Actor actor){
        return actor + "bought" + this;
    }

    public int getHitPoints(){
        return hitPoints;
    }

    public int getPrice(){
        if (Math.random() <= 0.2){
            return price * 2;
        }
        return price;
    }

    public boolean paymentProcess(){
        return true;
    }
    public ActionList allowableActions(Actor owner) {
        ActionList actions = new ActionList();
        actions.add(new HealAction(this));
        return actions;
    }
}


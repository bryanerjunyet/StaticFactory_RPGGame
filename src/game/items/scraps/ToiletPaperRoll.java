package game.items.scraps;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;

/**
 * A class that represents a Toilet Paper Roll.
 * Edited by:
 * @author Chew Ken Yang
 */

public class ToiletPaperRoll extends Item implements Purchasable {
    private int price;
    public ToiletPaperRoll() {
        super("ToiletPaperRoll", 's', true);
        this.price = 5;
    }

    public int getPrice(){
        if (Math.random() <= 0.75){
            return (price - 4);
        }
        return price;
    }

    public String buy(Actor actor){
        return actor + "bought" + this;
    }

    public boolean paymentProcess(){
        return true;
    }
}

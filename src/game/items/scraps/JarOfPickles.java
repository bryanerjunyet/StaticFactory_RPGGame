package game.items.scraps;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import game.actions.HealAction;
import game.actions.HurtAction;
import java.util.Random;

public class JarOfPickles extends Item implements Consumable{
    private final Random rand = new Random();
    private int hitPoints;


    public JarOfPickles() {
        super("Jar Of Pickles", 'n', true);
        this.hitPoints = 1;
    }

    public int getHitPoints() {
        return hitPoints;
    }

    @Override
    public ActionList allowableActions(Actor owner) {
        ActionList actions = new ActionList();
        int percentage = rand.nextInt(100);
        if (percentage <= this.chanceToHit()) {
            actions.add(new HealAction(this));
        }
        else  {
            actions.add(new HurtAction(this));
        }
        return actions;
    }

    public String consume(Actor actor){
        return actor + " consumed " + this;
    }

    private int chanceToHit() {
        return 50;
    }
}

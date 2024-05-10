package game.items.scraps;

import edu.monash.fit2099.engine.actors.Actor;

public interface Purchasable {
    int getPrice();
    String buy(Actor actor);

    boolean paymentProcess();
}

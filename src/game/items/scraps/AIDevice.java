package game.items.scraps;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Location;
import game.status.Status;


public class AIDevice extends Item implements Purchasable {
    private static final int SUBSCRIPTION_FEE_INTERVAL = 5;
    private final int price;
    private int ticksSinceLastFee = 0;
    private boolean activeSubscription = true;

    public AIDevice() {
        super("Astley, an AI device", 'z', true);
        this.price = 50;
    }

    @Override
    public void tick(Location currentLocation, Actor actor) {
        if (actor.hasCapability(Status.HOSTILE_TO_ENEMY)) {
            ticksSinceLastFee++;
            System.out.println("Ticks since last fee: " + ticksSinceLastFee);
            if (ticksSinceLastFee % SUBSCRIPTION_FEE_INTERVAL == 0) {
                if (actor.getBalance() >= 1){
                    activeSubscription = true;
                    actor.deductBalance(1);
                    System.out.println("Subscription payment received!");
                }
                else{
                    activeSubscription = false;
                    System.out.println("Subscription paused due to insufficient funds!");
                }
            }
        }
    }

    @Override
    public int getPrice() {
        return price;
    }

    @Override
    public boolean paymentProcess() {
        return true;
    }

    public boolean isActiveSubscription() {
        return activeSubscription;
    }

}

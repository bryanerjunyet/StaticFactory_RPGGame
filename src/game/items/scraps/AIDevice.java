package game.items.scraps;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.ListenToAIDeviceAction;
import game.status.Status;

import java.util.ArrayList;
import java.util.List;


public class AIDevice extends Item implements Purchasable, Narratable{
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
    public List<String> getMonologues(Actor actor) {
        List<String> monologues = new ArrayList<>();
        monologues.add("The factory will never gonna give you up, valuable intern!");
        monologues.add("We promise we never gonna let you down with a range of staff benefits.");
        monologues.add("We never gonna run around and desert you, dear intern!");

        if (actor.getItemInventory().size() > 10) {
            monologues.add("We never gonna make you cry with unfair compensation.");
        }
        if (actor.getBalance() > 50) {
            monologues.add("Trust is essential in this business. We promise we never gonna say goodbye to a valuable intern like you.");
        }
        if (actor.getAttribute(BaseActorAttributes.HEALTH) < 2) {
            monologues.add("Don't worry, we never gonna tell a lie and hurt you, unlike those hostile creatures.");
        }

        return monologues;
    }
    @Override
    public int getPrice() {
        return price;
    }

    @Override
    public boolean paymentProcess() {
        return true;
    }

    public ActionList allowableActions(Actor owner) {
        ActionList actions = new ActionList();
        if (isActiveSubscription()) {
            actions.add(new ListenToAIDeviceAction(this));
        }
        return actions;
    }

    public boolean isActiveSubscription() {
        return activeSubscription;
    }

}

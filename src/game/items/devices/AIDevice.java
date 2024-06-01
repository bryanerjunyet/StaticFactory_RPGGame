package game.items.devices;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.ListenAction;
import game.items.scraps.Purchasable;
import game.status.Status;

import java.util.ArrayList;
import java.util.List;


public class AIDevice extends Item implements Purchasable, Narratable{
    private static final int SUBSCRIPTION_FEE_INTERVAL = 5;
    private static final int MIN_ITEMS_FOR_MONOLOGUE = 10;
    private static final int MIN_BALANCE_FOR_MONOLOGUE = 50;
    private static final int LOW_HEALTH_THRESHOLD = 2;
    private final int price;
    private int ticksSinceLastFee = 0;
    private boolean activeSubscription = true;

    private List<Monologue> monologues;

    public AIDevice() {
        super("Astley, an AI device", 'z', true);
        this.price = 50;
        this.monologues = initializeMonologues();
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

    private List<Monologue> initializeMonologues() {
        List<Monologue> initialMonologues = new ArrayList<>();
        initialMonologues.add(new Monologue("The factory will never gonna give you up, valuable intern!", Monologue.CONDITION_NONE, 0));
        initialMonologues.add(new Monologue("We promise we never gonna let you down with a range of staff benefits.", Monologue.CONDITION_NONE, 0));
        initialMonologues.add(new Monologue("We never gonna run around and desert you, dear intern!", Monologue.CONDITION_NONE, 0));
        initialMonologues.add(new Monologue("We never gonna make you cry with unfair compensation.", Monologue.CONDITION_MIN_ITEMS, MIN_ITEMS_FOR_MONOLOGUE));
        initialMonologues.add(new Monologue("Trust is essential in this business. We promise we never gonna say goodbye to a valuable intern like you.", Monologue.CONDITION_MIN_BALANCE, MIN_BALANCE_FOR_MONOLOGUE));
        initialMonologues.add(new Monologue("Don't worry, we never gonna tell a lie and hurt you, unlike those hostile creatures.", Monologue.CONDITION_LOW_HEALTH, LOW_HEALTH_THRESHOLD));
        return initialMonologues;
    }


    @Override
    public List<Monologue> getMonologues(Actor actor) {
        return new ArrayList<>(monologues);
    }

    public void setMonologues(List<Monologue> newMonologues) {
        this.monologues = new ArrayList<>(newMonologues);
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
            actions.add(new ListenAction(this));
        }
        return actions;
    }

    public boolean isActiveSubscription() {
        return activeSubscription;
    }

}

package game.items.devices;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;

public class Monologue {
    public static final int CONDITION_NONE = 0;
    public static final int CONDITION_MIN_ITEMS = 1;
    public static final int CONDITION_MIN_BALANCE = 2;
    public static final int CONDITION_LOW_HEALTH = 3;

    private final String message;
    private final int condition;
    private final int threshold;

    public Monologue(String message, int condition, int threshold) {
        this.message = message;
        this.condition = condition;
        this.threshold = threshold;
    }

    public String getMessage() {
        return message;
    }

    public boolean isValid(Actor actor) {
        switch (condition) {
            case CONDITION_MIN_ITEMS:
                return actor.getItemInventory().size() > threshold;
            case CONDITION_MIN_BALANCE:
                return actor.getBalance() > threshold;
            case CONDITION_LOW_HEALTH:
                return actor.getAttribute(BaseActorAttributes.HEALTH) < threshold;
            case CONDITION_NONE:
            default:
                return true;
        }
    }
}
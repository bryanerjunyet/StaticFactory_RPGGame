package game.items.devices;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;

/**
 * A class that represents a monologue that can be spoken and check for validity based on a condition.
 * @author Created by: Ang Qiao Xin
 */
public class Monologue {
    /**
     * Unique identifier for this specific condition none.
     */
    public static final int CONDITION_NONE = 0;
    /**
     * Unique identifier for this specific condition min items.
     */
    public static final int CONDITION_MIN_ITEMS = 1;
    /**
     * Unique identifier for this specific condition min balance.
     */
    public static final int CONDITION_MIN_BALANCE = 2;
    /**
     * Unique identifier for this specific condition low health.
     */
    public static final int CONDITION_LOW_HEALTH = 3;

    private final String message;
    private final int condition;
    private final int threshold;

    /**
     * Constructor for Monologue.
     * @param message The message of the monologue.
     * @param condition The condition of the monologue.
     * @param threshold The threshold of the monologue.
     */
    public Monologue(String message, int condition, int threshold) {
        this.message = message;
        this.condition = condition;
        this.threshold = threshold;
    }

    /**
     * Method to get the message of the monologue.
     * @return The message of the monologue.
     */
    public String getMessage() {
        return message;
    }

    /**
     * Method to check if the monologue is valid based on the condition.
     * @param actor The actor that is listening to the monologue.
     * @return True if the monologue is valid, false otherwise.
     */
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
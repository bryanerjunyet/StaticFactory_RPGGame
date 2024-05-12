package game.actors.hostiles;

import edu.monash.fit2099.engine.weapons.IntrinsicWeapon;
import game.behaviours.AttackBehaviour;
import game.status.Status;

/**
 * A class that represents the SuspiciousAstronaut hostile creature.
 * Created by:
 * @author Er Jun Yet
 */
public class SuspiciousAstronaut extends Hostile {

    /**
     * Constructor of SuspiciousAstronaut to create a new instance of SuspiciousAstronaut.
     * Add AttackBehaviour to the behaviours of SuspiciousAstronaut.
     */
    public SuspiciousAstronaut() {
        super("Suspicious Astronaut", '\u0D9E', 99);
        this.behaviours.put(0, new AttackBehaviour());
        this.addCapability(Status.DANGER_TO_PLAYER);
    }

    /**
     * Creates and returns the intrinsic weapon for HuntsmanSpider.
     * @return a freshly-instantiated IntrinsicWeapon of long legs.
     */
    @Override
    public IntrinsicWeapon getIntrinsicWeapon() {
        return new IntrinsicWeapon(100, "kills", 100);
    }
}
package game.actors.hostiles;

import edu.monash.fit2099.engine.weapons.IntrinsicWeapon;
import game.behaviours.AttackBehaviour;
import game.status.Status;

public class SuspiciousAstronaut extends Hostile {

    public SuspiciousAstronaut() {
        super("Suspicious Astronaut", 'ඞ', 99);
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
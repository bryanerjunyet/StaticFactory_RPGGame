package game.actors.hostiles;

import edu.monash.fit2099.engine.weapons.IntrinsicWeapon;

/**
 * Class representing the HuntsmanSpider hostile character.
 * Edited by:
 * @author Er Jun Yet
 */
public class HuntsmanSpider extends Hostile {
    /**
     * Constructor.
     *
     */
    public HuntsmanSpider() {
        super("Huntsman Spider", '8', 1);
    }

    /**
     * Creates and returns the intrinsic weapon for HuntsmanSpider.
     * @return a freshly-instantiated IntrinsicWeapon of long legs.
     */
    @Override
    public IntrinsicWeapon getIntrinsicWeapon() {
        return new IntrinsicWeapon(1, "long legs kick", 25);
    }


}

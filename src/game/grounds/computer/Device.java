package game.grounds.computer;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Ground;


/**
 * A class that represents a Device.
 * Edited by:
 * @author Er Jun Yet
 */
public abstract class Device extends Ground {
    /**
     * Constructor of Electronic Device.
     *
     * @param newDeviceDisplay The representation of Device type to display.
     */
    public Device(char newDeviceDisplay) {
        super(newDeviceDisplay);
    }

    /**
     * A checking method to check no actor is allowed to pass through the device.
     * @param actor the Actor to check
     * @return A false value for any actor that attempt to pass through the device.
     */
    @Override
    public boolean canActorEnter(Actor actor) {
        return false;
    }

}


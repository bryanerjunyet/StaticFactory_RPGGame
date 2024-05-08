package game.actors.hostiles;


import game.behaviours.StealBehaviour;

import java.util.Random;

public class AlienBug extends Hostile{

    public AlienBug() {
        super(getName(), 'a', 2);
        this.behaviours.put(0, new StealBehaviour());
//        this.addCapability(Status.HOSTILE_TO_PLAYER);
    }

    private static String getName() {
        Random random = new Random();
        int codeNumber = random.nextInt(1000);
        return "Feature-" + String.format("%03d", codeNumber);
    }


}

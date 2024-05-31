package game.items;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Random;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.TeleportAction;
import game.grounds.computer.Teleportation;
import game.items.scraps.Purchasable;

public class Theseus extends Item implements Purchasable, Teleportation{
    private final int PRICE;

    public Theseus() {
        super("Theseus", '^', true);
        this.PRICE = 100;
    }

    @Override
    public List<Entry<String, Location>> teleportLocation(Location currentLocation) {
        List<Entry<String, Location>> teleportLocations = new ArrayList<>();

        while (teleportLocations.size() < 1){
            Random random = new Random();
            int randomX = random.nextInt(currentLocation.map().getXRange().max() + 1);
            int randomY = random.nextInt(currentLocation.map().getYRange().max() + 1);
            String newCoordinate = "(" + randomX + ", " + randomY + ")";

            Location newLocation = currentLocation.map().at(randomX, randomY);
            if (!newLocation.containsAnActor()){
                Entry<String, Location> teleportLocation = Map.entry(newCoordinate, newLocation);
                teleportLocations.add(teleportLocation);
            }
        }

        return teleportLocations;
    }

    @Override
    public String getTeleportDevice() {
        return this.toString();
    }

    @Override
    public int getPrice() {
        return PRICE;
    }

    @Override
    public boolean paymentProcess() {
        return true;
    }

    @Override
    public ActionList allowableActions(Location location) {
        ActionList actions = new ActionList();

        List<Entry<String, Location>> teleportLocations = teleportLocation(location);
        for (Entry<String, Location> teleportLocation : teleportLocations){
            actions.add(new TeleportAction(this, teleportLocation));
        }

        return actions;
    }

}

package game.grounds.computer;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.BuyAction;
import game.items.scraps.Purchasable;
import game.items.scraps.DragonSlayerSword;
import game.items.scraps.EnergyDrink;
import game.items.scraps.ToiletPaperRoll;


import java.util.ArrayList;
import java.util.List;

/**
 * A class that represents Terminal that allow player to purchase items .
 * Edited by:
 * @author Er Jun Yet
 */
public class Terminal extends Ground {
    private List<Purchasable> purchasableItems;
    /**
     * Constructor of Computer Terminal.
     */
    public Terminal() {
        super('=');
        this.purchasableItems = setUpPurchasableItems();
    }

    public List<Purchasable> setUpPurchasableItems() {
        List<Purchasable> purchasableItems = new ArrayList<>();
        purchasableItems.add(new EnergyDrink());
        purchasableItems.add(new DragonSlayerSword());
        purchasableItems.add(new ToiletPaperRoll());
        return purchasableItems;
    }

    @Override
    public ActionList allowableActions(Actor actor, Location location, String direction) {
        ActionList actions = new ActionList();
        for (Exit exit : location.getExits()){
            Location destination= exit.getDestination();
            if (destination.containsAnActor()) {
                for (Purchasable purchasableItem : purchasableItems){
                    actions.add(new BuyAction(purchasableItem, purchasableItem.getPrice()));
                }
                return actions;
            }
        }
        return null;
    }

    @Override
    public boolean canActorEnter(Actor actor) {
        return false;
    }

}



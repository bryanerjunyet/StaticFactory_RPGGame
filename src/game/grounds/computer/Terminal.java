package game.grounds.computer;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.BuyAction;
import game.items.devices.AIDevice;
import game.items.scraps.Purchasable;
import game.items.weapons.DragonSlayerSword;
import game.items.foods.EnergyDrink;
import game.items.scraps.ToiletPaperRoll;


import java.util.ArrayList;
import java.util.List;

/**
 * A class that represents Terminal that allow player to purchase items .
 * Created by:
 * @author Chew Ken Yang and Ang Qiao Xin
 */
public class Terminal extends Ground {
    private List<Purchasable> purchasableItems;
    /**
     * Constructor for the Terminal.
     * Initializes the terminal with purchasable items.
     */
    public Terminal() {
        super('=');
        this.purchasableItems = setUpPurchasableItems();
    }

    /**
     * Sets up the list of purchasable items available at the terminal.
     *
     * @return a list of purchasable items
     */

    public List<Purchasable> setUpPurchasableItems() {
        List<Purchasable> purchasableItems = new ArrayList<>();
        purchasableItems.add(new EnergyDrink());
        purchasableItems.add(new DragonSlayerSword());
        purchasableItems.add(new ToiletPaperRoll());
        purchasableItems.add(new AIDevice());
        return purchasableItems;
    }

    /**
     * Determines the actions that are allowable for an actor at the terminal location.
     *
     * @param actor the actor performing the actions
     * @param location the location of the terminal
     * @param direction the direction of the actor relative to the terminal
     * @return a list of allowable actions for the actor at the terminal
     */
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

    /**
     * Determines whether an actor can enter the terminal location.
     *
     * @param actor the actor trying to enter
     * @return true if the actor can enter, false otherwise
     */
    @Override
    public boolean canActorEnter(Actor actor) {
        return false;
    }
}



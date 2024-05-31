package game.actors;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actions.DoNothingAction;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import game.actions.SellAction;
import game.items.foods.JarOfPickles;
import game.items.foods.fruits.LargeFruit;
import game.items.scraps.*;
import game.items.weapons.MetalPipe;
import game.status.Status;

import java.util.ArrayList;
import java.util.List;

/**
 * Class
 * Created by:
 * @author Gan Ruiqi
 */
public class HumanoidFigure extends Actor {
    private final List<Sellable> sellableItems;

    public HumanoidFigure() {
        super("Humanoid Figure", 'H', 0);
        this.sellableItems = setUpSellableItems();
    }

    public List<Sellable> setUpSellableItems() {
        List<Sellable> purchasableItems = new ArrayList<>();
        purchasableItems.add(new LargeBolt());
        purchasableItems.add(new MetalSheet());
        purchasableItems.add(new LargeFruit());
        purchasableItems.add(new JarOfPickles());
        purchasableItems.add(new MetalPipe());
        purchasableItems.add(new PotOfGold());
        purchasableItems.add(new ToiletPaperRoll());
        return purchasableItems;
    }

    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {
        return new DoNothingAction();
    }

    /**
     * Returns a new collection of the Actions that the otherActor can do to the current Actor.
     * @param otherActor the Actor that might be performing attack
     * @param direction  String representing the direction of the other Actor
     * @param map        current GameMap
     * @return A collection of Actions.
     */
    public ActionList allowableActions(Actor otherActor, String direction, GameMap map) {
        ActionList actions = new ActionList();
        if (otherActor.hasCapability(Status.HOSTILE_TO_ENEMY)) {
            for (Item item : otherActor.getItemInventory()) {
                for (Sellable sellableItem : sellableItems) {
                    if (sellableItem.toString().equals(item.toString())) {
                        actions.add(new SellAction(sellableItem, sellableItem.getSellPrice()));
                    }
                }
            }
        }
        return actions;
    }
}
package game.items.scraps;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;

/**
 * A class that represents a metal sheet.
 * Edited by:
 * @author Er Jun Yet
 * Modified by:
 * @author Gan Ruiqi
 */
public class MetalSheet extends Item implements Sellable {
    private final int price;
    private static final double sellChance = 0.6;
    /**
     * Constructor of MetalSheet.
     */
    public MetalSheet() {
        super("Metal sheet", '%', true);
        this.price = 20;
    }


    @Override
    public int getSellPrice() {
        if (Math.random() <= sellChance) {
            return (price/2);
        }
        return price;
    }

    @Override
    public boolean sellProcess(Actor actor, GameMap map) {
        return true;
    }

}
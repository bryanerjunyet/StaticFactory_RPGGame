package game.grounds.trees.treefeatures;

import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.Location;
import game.items.foods.fruits.Fruit;

public class FruitFeature implements TreeFeature{
    private final Fruit fruit;
    private final double FRUIT_PRODUCTION;

    public FruitFeature(Fruit fruit, double fruitProductiion) {
        this.fruit = fruit;
        this.FRUIT_PRODUCTION = fruitProductiion;
    }

    @Override
    public void exhibitFeature(Location location) {
        if (Math.random() <= FRUIT_PRODUCTION){
            for (Exit exit : location.getExits()) {
                Location destination = exit.getDestination();
                destination.addItem(fruit);
                break;
            }
        }
    }
}

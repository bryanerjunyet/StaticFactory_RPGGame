package game.grounds.trees.treefeatures;

import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.Location;
import game.grounds.trees.Inheritree;

public class GrowthStage implements TreeFeature{
    private Inheritree inheritree;
    private final int GROWTH_LIMIT;


    public GrowthStage(Inheritree inheritree, int growthLimit){
        this.inheritree = inheritree;
        this.GROWTH_LIMIT = growthLimit;

    }

    @Override
    public void exhibitFeature(Location location) {
        if (inheritree.getAge() >= GROWTH_LIMIT){
            inheritree.nextGrowthStage(location);
        }
    }
}
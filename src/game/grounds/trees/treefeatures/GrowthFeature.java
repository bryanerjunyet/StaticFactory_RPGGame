package game.grounds.trees.treefeatures;

import edu.monash.fit2099.engine.positions.Location;
import game.grounds.trees.Inheritree;

public class GrowthFeature implements TreeFeature{
    private Inheritree inheritree;

    public GrowthFeature(Inheritree inheritree) {
        this.inheritree = inheritree;
    }

    @Override
    public void exhibitFeature(Location location) {
        inheritree.grow();
    }
}

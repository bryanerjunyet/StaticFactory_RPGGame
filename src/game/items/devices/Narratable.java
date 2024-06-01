package game.items.devices;

import edu.monash.fit2099.engine.actors.Actor;

import java.util.List;

public interface Narratable {
    List<Monologue> getMonologues(Actor actor);
}

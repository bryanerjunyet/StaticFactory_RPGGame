package game.systeminterface;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.FancyGroundFactory;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import edu.monash.fit2099.engine.positions.World;
import game.actors.HumanoidFigure;
import game.actors.player.Player;
import game.grounds.*;
import game.grounds.computer.Terminal;
import game.grounds.crater.AstronautSpawner;
import game.grounds.crater.BugSpawner;
import game.grounds.crater.Crater;
import game.grounds.crater.SpiderSpawner;
import game.grounds.trees.YoungTree;
import game.items.foods.fruits.LargeFruit;
import game.items.foods.JarOfPickles;
import game.items.scraps.LargeBolt;
import game.items.scraps.PotOfGold;
import game.items.weapons.MetalPipe;
import game.items.scraps.MetalSheet;

/**
 * The main class to start the game.
 * Created by:
 * @author Adrian Kristanto
 * Modified by:
 * @author Er Jun Yet
 * @author Gan Ruiqi
 */
public class Application {
    private static Map<String, Location> terminalStations = new HashMap<>();

    /**
     * The main entry point of the game system and application.
     * @param args Command-line arguments (not used).
     */
    public static void main(String[] args) {

        World world = new World(new Display());

        FancyGroundFactory groundFactory = new FancyGroundFactory(new Dirt(),
                new Wall(), new Floor(), new Puddle(), new YoungTree());

        GameMap polymorphiaMoon = createGameMap(groundFactory, Arrays.asList(
                "...~~~~.........~~~...........",
                "...~~~~.......................",
                "...~~~..............t.........",
                "..............................",
                ".............#####............",
                ".............#___#...........~",
                "......t......#___#......t...~~",
                ".............##_##.........~~~",
                ".................~~........~~~",
                "................~~~~.......~~~",
                ".............~~~~~~~........~~",
                "......~.....~~~~~~~~.........~",
                ".....~~~...~~~~~~~~~..........",
                ".....~~~~~~~~~~~~~~~~........~",
                ".....~~~~~~~~~~~~~~~~~~~....~~"));
        world.addGameMap(polymorphiaMoon);

        GameMap staticFactory = createGameMap(groundFactory, Arrays.asList(
                ".......",
                ".#####.",
                ".#___#.",
                ".#___#.",
                ".##_##.",
                ".......",
                ".......",
                ".......",
                ".......",
                "......."));
        world.addGameMap(staticFactory);

        GameMap refactorioMoon = createGameMap(groundFactory, Arrays.asList(
                "..........................~~~~",
                "..........................~~~~",
                "..........................~~~~",
                "~..........................~..",
                "~~...........#####............",
                "~~~..........#___#............",
                "~~~..........#___#.......t....",
                "~~~..........##_##............",
                "~~~..................~~.......",
                "~~~~.........t......~~~~......",
                "~~~~...............~~~~~......",
                "..~................~~~~.......",
                "......t.............~~........",
                ".............~~...............",
                "............~~~~.............."));
        world.addGameMap(refactorioMoon);

        setUpTerminalStations("Polymorphia Moon", polymorphiaMoon, 15, 5);
        setUpTerminalStations("Static Factory", staticFactory, 3, 2);
        setUpTerminalStations("Refactorio Moon", refactorioMoon, 15, 5);

        displayFancyMessage(FancyMessage.TITLE);

        setUpGameMap1(polymorphiaMoon);
        setUpGameMap2(staticFactory);
        setUpGameMap3(refactorioMoon);
        setUpPlayerOnMap(world, polymorphiaMoon);

        world.run();
        displayFancyMessage(FancyMessage.YOU_ARE_FIRED);
    }

    /**
     * Display fancy message.
     * @param message The fancy message to be displayed.
     */
    public static void displayFancyMessage(String message) {
        for (String line : message.split("\n")) {
            new Display().println(line);
            try {
                Thread.sleep(200);
            } catch (Exception exception) {
                exception.printStackTrace();
            }
        }
    }

    /**
     * Create a game map with the given ground factory and map.
     * @param groundFactory The ground factory to be used.
     * @param map The map to be used.
     * @return The game map created.
     */
    public static GameMap createGameMap(FancyGroundFactory groundFactory, List<String> map) {
        return new GameMap(groundFactory, map);
    }

    public static void setUpPlayerOnMap(World world, GameMap defaultMap) {
        Player player = new Player("Player", '@', 4);
        world.addPlayer(player, defaultMap.at(15, 6));
        player.addBalance(10000);
    }

    public static void setUpGameMap1(GameMap polymorphiaMoon) {
        polymorphiaMoon.at(6, 12).setGround(new Crater(new AstronautSpawner()));
        polymorphiaMoon.at(15, 12).setGround(new Crater(new BugSpawner()));
        polymorphiaMoon.at(22, 12).setGround(new Crater(new SpiderSpawner()));

        polymorphiaMoon.at(4, 9).addItem(new MetalSheet());
        polymorphiaMoon.at(4, 9).addItem(new MetalSheet());
        polymorphiaMoon.at(4, 9).addItem(new MetalSheet());
        polymorphiaMoon.at(4, 9).addItem(new MetalSheet());
        polymorphiaMoon.at(4, 9).addItem(new LargeBolt());
        polymorphiaMoon.at(4, 9).addItem(new LargeBolt());
        polymorphiaMoon.at(4, 9).addItem(new LargeBolt());
        polymorphiaMoon.at(4, 9).addItem(new LargeFruit());

        polymorphiaMoon.at(4, 4).addItem(new MetalSheet());
        polymorphiaMoon.at(8, 4).addItem(new LargeBolt());
        polymorphiaMoon.at(14, 8).addItem(new MetalPipe());
        polymorphiaMoon.at(5,5).addItem(new JarOfPickles());
        polymorphiaMoon.at(14,9).addItem(new PotOfGold());

    }

    public static void setUpGameMap2(GameMap staticFactory) {
        staticFactory.at(5, 6).addItem(new PotOfGold());
        staticFactory.at(5, 6).addItem(new PotOfGold());
        staticFactory.at(5, 6).addItem(new PotOfGold());
        staticFactory.at(5, 6).addItem(new PotOfGold());
        staticFactory.at(5, 6).addItem(new PotOfGold());
        staticFactory.at(5, 6).addItem(new PotOfGold());
        staticFactory.at(5, 6).addItem(new PotOfGold());
        staticFactory.at(5, 6).addItem(new PotOfGold());
        staticFactory.at(5, 6).addItem(new PotOfGold());
        staticFactory.at(5, 6).addItem(new PotOfGold());
        staticFactory.at(3, 9).addActor(new HumanoidFigure());


    }

    public static void setUpGameMap3(GameMap refactorioMoon) {
        refactorioMoon.at(6, 2).setGround(new Crater(new AstronautSpawner()));
        refactorioMoon.at(15, 2).setGround(new Crater(new BugSpawner()));
        refactorioMoon.at(22, 2).setGround(new Crater(new SpiderSpawner()));

        refactorioMoon.at(4, 10).addItem(new MetalSheet());
        refactorioMoon.at(9, 12).addItem(new MetalPipe());

    }

    private static void setUpTerminalStations(String terminalName, GameMap terminalStationGround, int x, int y) {
        terminalStations.put(terminalName, terminalStationGround.at(x, y+1));
        terminalStationGround.at(x, y).setGround(new Terminal(terminalStations));
    }


}

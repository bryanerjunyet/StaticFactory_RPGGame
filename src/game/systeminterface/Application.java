package game.systeminterface;

import java.util.Arrays;
import java.util.List;

import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.FancyGroundFactory;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.World;
import game.actors.hostiles.AlienBug;
import game.actors.hostiles.SuspiciousAstronaut;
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
 */
public class Application {
    /**
     * The main entry point of the game system and application.
     * @param args Command-line arguments (not used).
     */
    public static void main(String[] args) {

        World world = new World(new Display());

        FancyGroundFactory groundFactory = new FancyGroundFactory(new Dirt(),
                new Wall(), new Floor(), new Puddle(), new YoungTree());

        List<String> map = Arrays.asList(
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
                ".....~~~~~~~~~~~~~~~~~~~....~~");


        GameMap gameMap = new GameMap(groundFactory, map);
        world.addGameMap(gameMap);

        displayFancyMessage(FancyMessage.TITLE);

        gameMap.at(6, 12).setGround(new Crater(new AstronautSpawner()));
        gameMap.at(15, 12).setGround(new Crater(new BugSpawner()));
        gameMap.at(22, 12).setGround(new Crater(new SpiderSpawner()));
        gameMap.at(16,9).addActor(new HumanoidFigure());

        gameMap.at(4,9).addActor(new AlienBug());
        gameMap.at(4, 9).addItem(new MetalSheet());
        gameMap.at(4, 9).addItem(new MetalSheet());
        gameMap.at(4, 9).addItem(new MetalSheet());
        gameMap.at(4, 9).addItem(new MetalSheet());
        gameMap.at(4, 9).addItem(new LargeBolt());
        gameMap.at(4, 9).addItem(new LargeBolt());
        gameMap.at(4, 9).addItem(new LargeBolt());
        gameMap.at(4, 9).addItem(new LargeFruit());

        gameMap.at(4, 4).addItem(new MetalSheet());
        gameMap.at(8, 4).addItem(new LargeBolt());
        gameMap.at(14, 8).addItem(new MetalPipe());
        gameMap.at(5,5).addItem(new JarOfPickles());
        gameMap.at(14,9).addItem(new PotOfGold());


        Player player = new Player("Intern", '@', 4);
        world.addPlayer(player, gameMap.at(15, 6));
        player.addBalance(1000000);

        gameMap.at(15,5).setGround(new Terminal());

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

}
package seng201.team0;

import seng201.team0.gui.MainWindow;

/**
 * Default entry point class
 * @author seng201 teaching team
 */
public class App {

    /**
     * Entry point which runs the javaFX application
     * Due to how JavaFX works we must call MainWindow.launchWrapper() from here,
     * trying to run MainWindow itself will cause an error
     * @param args program arguments from command line
     */
    public static void main(String[] args) {
        MainWindow.launchWrapper(args);
    }
}
/** Path to follow 'screen generation':
 * Mainwindow launchWrapper method
 * - interior java
 * Mainwindow start method
 */

/** Need to implement:
 * Screen navigator
 * Some way of managing state - if we need to pass characters/weapons between screens, do we have the classes {
 * A: extend some sort of 'storage'
 * B: actually I think A is pretty sound (Other ideas are good however) }
 * Characters - stats (could even go beyond and have meta traits beyond stamina like intelligence/strength)
 *      In terms of characters being visualized, we don't have to go overboard, stickmen or publicly available art
 *      that we can just tack on armour or weapons to
 * Weapons - individual stats (perhaps abilties):
 *      For weapons, was thinking we can just make a bunch of pre-existing weapons and just have a loot-pool
 *      Perhaps between 'adventures' we can have players create their own, with stats/abilites scaling cost
 * In terms of Gameplay, I think a static sidescroller, think Darkest Dungeon / Slay the Spire (I hope you're a geek)
 * */
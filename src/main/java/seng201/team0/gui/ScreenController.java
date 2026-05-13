package seng201.team0.gui;

import seng201.team0.models.GameState;

/**
 * Abstract parent class for all UI controller classes.
 * @author seng201 teaching team - initially
 * @author jonat and ahq 13/04/26 onwards
 */
public abstract class ScreenController {

    /** Handles navigation between screens */
    protected final ScreenNavigator navigator;
    /** The current game state shared across all controllers */
    protected final GameState gameState;

    /**
     * Constructor of screen controller
     * @param navigator used to switch between screens
     * @param gameState representing the current state of the game
     */
    public ScreenController(ScreenNavigator navigator, GameState gameState) {
        this.navigator = navigator;
        this.gameState = gameState;
    }



    /**
     * Gets the FXML file that will be loaded for this controller.
     *
     * @return The full path to the FXML file for this controller
     */
    protected abstract String getFxmlFile();

    /**
     * Gets the screen title for this controller.
     *
     * @return The title to be displayed for this screen
     */
    protected abstract String getTitle();

}

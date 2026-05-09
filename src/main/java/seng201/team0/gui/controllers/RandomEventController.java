package seng201.team0.gui.controllers;

import javafx.fxml.FXML;
import seng201.team0.gui.ScreenController;
import seng201.team0.gui.ScreenNavigator;
import seng201.team0.models.GameState;
import seng201.team0.services.RandomEventService;
import javafx.scene.control.Label;

/**
 * Random event controller which has a chance of occurring after an expedition is completed.
 * There is 3 events which is either a stat boost to a random adventurer, get an item, or an adventurer retires.
 */
public class RandomEventController extends ScreenController {

    /** Labels used for the screen */
    @FXML private Label status;
    @FXML private Label itemName;
    @FXML private Label itemDesc;

    /** Random event service which handles logic for the controller */
    private final RandomEventService randomEventService;

    /**
     * Constructor for random event controller
     * Initializes random event service.
     * @param navigator is the (one instance) screen navigator used to transition between pages
     * @param gameState is the (one instance) current game state we get info required from every page
     *
     */
    public RandomEventController(ScreenNavigator navigator, GameState gameState) {
        super(navigator, gameState);
        randomEventService = new RandomEventService(gameState);
    }

    /**
     * Initial setup of random event screen
     * Roll what random event to use and then set the text label.
     */
    public void initialize() {
        randomEventService.rollEvent();
        status.setText(randomEventService.getStatusMessage());
        itemName.setText(randomEventService.getItemName());
        itemDesc.setText(randomEventService.getItemDescription());
    }

    /**
     * Go back to the hall menu
     */
    @FXML
    public void onContinueClicked() {
        navigator.launchScreen(new HallController(navigator, gameState));
    }

    /**
     * The fxml file for the screen
     * @return the random event fxml file
     */
    @Override
    protected String getFxmlFile() {
        return "/fxml/randomEvent.fxml";
    }

    /**
     * Title for screen
     * @return the title for the screen
     */
    @Override
    protected String getTitle() {
        return "Random Event!!";
    }
}

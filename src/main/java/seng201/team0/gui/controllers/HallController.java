package seng201.team0.gui.controllers;


import seng201.team0.gui.ScreenController;
import seng201.team0.gui.ScreenNavigator;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import seng201.team0.models.GameState;
import seng201.team0.models.expeditionModels.ExpeditionType;
import seng201.team0.services.ImageLoader;

import java.util.Collections;
import java.util.List;

import static java.util.Arrays.asList;

/**
 * Controller for the hall screen
 * Handles displaying current and total expeditions, gold amount, selecting expedition types,
 * going to shop or manage characters and going on an expedition.
 */
public class HallController extends ScreenController {
    /** Enum of the chosen expedition type */
    private ExpeditionType chosenExpeditionType = null;
    /** A list of our current expeditionType options */
    private List<ExpeditionType> expeditionTypes = gameState.getExpeditionTypes();
    /** A list of buttons for choosing expedition type */
    private List<Button> buttonList;

    @FXML private Label expedition1Name;
    @FXML private Label expedition2Name;
    @FXML private Label expedition3Name;
    @FXML private Button expedition1Button;
    @FXML private Button expedition2Button;
    @FXML private Button expedition3Button;

    @FXML private Button toShopButton;
    @FXML private Button toCharacterManagement;
    @FXML private Button toNextExpedition;

    @FXML private Label expeditionsFinished;
    @FXML private Label totalExpeditions;
    @FXML private Label goldAmount;
    @FXML private Label explanationLabel;

    /**
     * Constructor for the hall controller
     * @param navigator screen navigator passed through every controller
     * @param gameState game state passed through every controller
     */

    public HallController(ScreenNavigator navigator, GameState gameState){
        super(navigator, gameState);
    }


    /**
     * Loads all nescessary values to start the page anew,
     * sets functionality and design for expedition options
     * */
    public void initialize() {
        if (gameState.getCompletedExpeditions() == 0){
            explanationLabel.setVisible(false);
        }
        List<Label> labelList = asList(expedition1Name,expedition2Name,expedition3Name);
        this.buttonList = asList(expedition1Button,expedition2Button,expedition3Button); //reuse so defining totally

        toNextExpedition.setDisable(true);
        //loads all images
        ImageLoader imageLoader = new ImageLoader();
        for (int i = 0; i<3; i++){
            ExpeditionType randomType = expeditionTypes.get(i);
            labelList.get(i).setText(randomType.getName());
            buttonList.get(i).setBackground(imageLoader.getExpediitonTypeBackground(randomType));
        }
        expeditionsFinished.setText(gameState.getCompletedExpeditions() + "");
        totalExpeditions.setText(gameState.getExpeditionsAmount() + "");
        goldAmount.setText("Gold: " + gameState.getGold());
    }
    /** Handles expedition type one being clicked */
    @FXML
    private void onExpedition1ButtonClicked(){handleExpeditionButtonClicked(0);}
    /** Handles expedition type two being clicked */
    @FXML
    private void onExpedition2ButtonClicked(){handleExpeditionButtonClicked(1);}
    /** Handles expedition type three being clicked */
    @FXML
    private void onExpedition3ButtonClicked(){handleExpeditionButtonClicked(2);}

    private void handleExpeditionButtonClicked(int index){
        if (chosenExpeditionType == null){
            toNextExpedition.setDisable(false);
        }
        for (int i = 0; i<3; i++){
            buttonList.get(i).setStyle("");}
        this.chosenExpeditionType = expeditionTypes.get(index);
        buttonList.get(index).setStyle("-fx-border-color: #4DB5B8; -fx-border-width: 4;");
    }

    @FXML
    private void onToCharacterManagementClicked(){navigator.launchScreen(new CharacterManagementController(navigator, gameState));}

    /**
     * Reloads shop, gets new Expeditions for next iteration, launches Expedition
     */
    @FXML
    private void onNextExpeditionClicked() {
        gameState.resetGuildHall();
        gameState.generateExpeditionTypes();
        navigator.launchScreen(new ExpeditionController(navigator,gameState,this.chosenExpeditionType));
    }
    @FXML
    private void onToShopButtonClicked(){
        navigator.launchScreen(new GuildHallController(navigator, gameState));
    }

    @Override
    protected String getFxmlFile() {
        return "/fxml/HallMenu.fxml";
    }

    @Override
    protected String getTitle() {
        return gameState.getGuildName() + " Guild Menu";
    }
}

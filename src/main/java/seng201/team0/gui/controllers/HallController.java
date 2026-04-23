package seng201.team0.gui.controllers;


import seng201.team0.gui.ScreenController;
import seng201.team0.gui.ScreenNavigator;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import seng201.team0.models.GameState;

import java.awt.event.ActionEvent;
public class HallController extends ScreenController {
    public HallController(ScreenNavigator navigator, GameState gameState){
        super(navigator, gameState);
    }
    @FXML private Label expedition1Name;
    @FXML private Label expedition2Name;
    @FXML private Label expedition3Name;

    @FXML private Button expedition1Button;
    @FXML private Button expedition2Button;
    @FXML private Button expedition3Button;

    @FXML private Button toShopButton;
    @FXML private Button toCharacterManagement;
    @FXML private Button toNextExpedition;
    @FXML private Button backButton;

    @FXML private Label expeditionsFinished;
    @FXML private Label totalExpeditions;
    @FXML private Label goldAmount;

    public void initialize() {
        expeditionsFinished.setText(gameState.getCompletedExpeditions() + "");
        totalExpeditions.setText(gameState.getExpeditionsAmount() + "");
        goldAmount.setText("Gold: " + gameState.getGold());
    }

    @FXML
    private void onToCharacterManagementClicked(){
        navigator.launchScreen(new CharacterManagementController(navigator, gameState));
    }

    @FXML
    private void onNextExpeditionClicked() {
        //need to
        navigator.launchScreen(new ExpeditionController(navigator,gameState));
    }
    @FXML
    private void onToShopButtonClicked(){
        navigator.launchScreen(new GuildHallController(navigator, gameState));
    }
    @FXML
    private void onBackButtonClicked(){
        navigator.launchScreen(new SetupController(navigator, gameState));
    }

    @Override
    protected String getFxmlFile() {
        return "/fxml/hallmenu.fxml";
    }

    @Override
    protected String getTitle() {
        return gameState.getGuildName() + " Guild Menu";
    }
}

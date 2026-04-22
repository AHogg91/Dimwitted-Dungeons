package seng201.team0.gui.controllers;


import seng201.team0.gui.ScreenController;
import seng201.team0.gui.ScreenNavigator;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

import java.awt.event.ActionEvent;

public class HallController extends ScreenController {
    public HallController(ScreenNavigator navigator){
        super(navigator);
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

    @FXML
    private void onToCharacterManagementClicked(){
        navigator.launchScreen(new CharacterManagementController(navigator));
    }

    @FXML
    private void onNextExpeditionClicked() {
        //need to implement
    }
    @FXML
    private void onToShopButtonClicked(){
        navigator.launchScreen(new GuildHallController(navigator));
    }
    @FXML
    private void onBackButtonClicked(){
        navigator.launchScreen(new SetupController(navigator));
    }

    @Override
    protected String getFxmlFile() {
        return "/fxml/hallmenu.fxml";
    }

    @Override
    protected String getTitle() {
        return "Where to next?";
    }
}

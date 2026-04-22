package seng201.team0.gui.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import seng201.team0.gui.ScreenController;
import seng201.team0.gui.ScreenNavigator;
import seng201.team0.models.GameState;

public class CharacterManagementController extends ScreenController {
    private GameState gameState;
    public CharacterManagementController(ScreenNavigator navigator, GameState gameState){
        super(navigator);
        this.gameState = gameState;
        //Every 'Controller' will extend the ScreenController (to implement 'generic' methods)
    }
    @FXML private Button mainCharacter1;
    @FXML private Button mainCharacter2;
    @FXML private Button mainCharacter3;
    @FXML private Button mainCharacter4;
    @FXML private Button mainCharacter5;

    @FXML private Button ReserveCharacter1;
    @FXML private Button ReserveCharacter2;
    @FXML private Button ReserveCharacter3;
    @FXML private Button ReserveCharacter4;
    @FXML private Button ReserveCharacter5;

    @FXML private Label currentReserveAmount;
    @FXML private Label goldAmount;

    //Current Character Section:
    @FXML private Button currentCharacter;

    @FXML private Label currentCharacterName;
    @FXML private Label currentCharacterStamina;
    @FXML private Label currentCharacterPerception;
    @FXML private Label currentCharacterPay;

    @FXML private Button equipButton;
    @FXML private Button swapCharacterButton;
    @FXML private Button retireCharacterButton;

    //Item Section:
    @FXML private Label chosenItemName;
    @FXML private Label chosenItemValue;
    @FXML private Label chosenItemEffect;

    @FXML
    private void onBackButtonClicked(){
        navigator.launchScreen(new HallController(navigator, gameState));
        //will need to implement some 'unloading' of all given variables
    }
    @Override
    protected String getFxmlFile() {
        return "/fxml/characterManagement2.fxml";
    }

    @Override
    protected String getTitle() {
        return "Characters";
    }
    @FXML
    private void initialize() {
    }
}
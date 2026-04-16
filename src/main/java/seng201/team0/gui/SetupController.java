package seng201.team0.gui;

import javafx.fxml.FXML;

import java.awt.*; //I don't think this does anything (it got loaded automatically)
import javafx.scene.control.Button;

public class SetupController extends ScreenController{
    public SetupController(ScreenNavigator navigator){
        super(navigator); //Every 'Controller' will extend the ScreenController (to implement 'generic' methods)
    }                     //And construct super-wise with a navigator, allowing each Controller to load the next scene
    @FXML
    private Button startGameButton; //just the bare minimum to 'change' pages

    /**
     * Loads the CharacterManagementScreen, will probably need to 'Lock' this, waiting for Characters, name, difficulty.
     */
    @FXML
    private void onStartGameButtonClicked(){
        navigator.launchScreen(new CharacterManagementController(navigator));
        // creates a new controller using the current navigator, so we only use one instance

    }
    @FXML
    private void handleBuyAdv() { //implementing this early so setupscreen doesn't freak out

    }
    @Override
    protected String getFxmlFile() {
        return "/fxml/setup.fxml";
    }

    @Override
    protected String getTitle() {
        return "Setup Screen";
    }


}

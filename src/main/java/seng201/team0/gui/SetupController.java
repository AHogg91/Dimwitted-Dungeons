package seng201.team0.gui;

import javafx.fxml.FXML;

import java.awt.*;

public class SetupController extends ScreenController{
    public SetupController(ScreenNavigator navigator){
        super(navigator); //Every 'Controller' will extend the ScreenController (to implement 'generic' methods)
    }                     //And construct super-wise with a navigator, allowing each Controller to load the next scene
    @FXML
    private Button startGameButton; //just the bare minimum to 'change' pages

    @FXML
    private void onStartGameButtonClicked(){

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

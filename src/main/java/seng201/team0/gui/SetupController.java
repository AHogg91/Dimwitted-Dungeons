package seng201.team0.gui;

import javafx.fxml.FXML;

import java.awt.*;

public class SetupController extends ScreenController{
    @FXML
    private Button startGameButton; //just the bare minimum to 'change' pages

    @Override
    protected String getFxmlFile() {
        return "/fxml/setup.fxml";
    }

    @Override
    protected String getTitle() {
        return "Setup Screen";
    }

    @FXML
    private void onStartGameButtonClicked(){

    }
}

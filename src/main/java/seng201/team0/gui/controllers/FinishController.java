package seng201.team0.gui.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import seng201.team0.gui.ScreenController;
import seng201.team0.gui.ScreenNavigator;
import seng201.team0.models.GameState;

public class FinishController extends ScreenController {
    private boolean hasWon;
    private String finishMessage;
    public FinishController(ScreenNavigator navigator, GameState gameState, boolean hasWon, String finishMessage){
        super(navigator, gameState);
        this.hasWon=hasWon;
        this.finishMessage=finishMessage;
    }
    @FXML
    private Label finishLabel;
    public void initialize(){
        finishLabel.setText(this.finishMessage);
    }
    /**
     * @return the filePath that we associate with this controller, used by ScreenNavigator
     */
    @Override
    protected String getFxmlFile() {
        return "/fxml/finishScreen.fxml";
    }
    /**
     * @return the title that we display at the top of the screen
     */
    @Override
    protected String getTitle() {
        return "Wow...";
    }
}

package seng201.team0.gui.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import seng201.team0.gui.MainWindow;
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
    @FXML private Label finishState;
    @FXML private Label guildNameLabel;
    @FXML private Label expeditionsFinished;
    @FXML private Label expeditionsRemaining;
    @FXML private Label goldAmount;
    @FXML private Label pointTotal;
    @FXML private Button tryAgainButton;

    public void initialize(){
        finishLabel.setText(this.finishMessage);
        guildNameLabel.setText(gameState.getGuildName()+"'s Fame:");
        expeditionsFinished.setText(gameState.getCompletedExpeditions()+"");
        expeditionsRemaining.setText(gameState.getExpeditionsAmount()-gameState.getCompletedExpeditions()+"");
        goldAmount.setText(gameState.getGold()+"");

    }
    @FXML
    public void onTryAgainClicked(){
        navigator.launchScreen(new SetupController(navigator,new GameState()));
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

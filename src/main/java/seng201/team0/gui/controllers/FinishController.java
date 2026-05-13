package seng201.team0.gui.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import seng201.team0.gui.MainWindow;
import seng201.team0.gui.ScreenController;
import seng201.team0.gui.ScreenNavigator;
import seng201.team0.models.GameState;

/**
 * Controller that defines the "FINISH" page, not many nescessary functionality requirements,
 * so is more so just a 'display' page, finalizing.
 */
public class FinishController extends ScreenController {
    private boolean hasWon;
    private String finishMessage;

    /**
     * Constructor for the finish controller
     * @param navigator Screen navigator passed through every controller
     * @param gameState Current game state passed through every controller
     * @param hasWon Boolean which is if the player won or not
     * @param finishMessage String which is the finish message
     */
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
    @FXML private Button closeButton;

    /**
     * Runs initially, sets labels, pretty simplistic.
     * If the game has been won (winning standards defined in controller)
     * sets main text to "YOU WIN!!" otherwise, "YOU LOSE!!".
     */
    public void initialize(){
        if (hasWon){
            finishState.setText("YOU WIN!!");}
        else {
            finishState.setText("YOU LOSE!!");}
        finishLabel.setText(this.finishMessage);
        guildNameLabel.setText(gameState.getGuildName()+"'s Fame:");
        expeditionsFinished.setText(gameState.getCompletedExpeditions()+"");
        expeditionsRemaining.setText(gameState.getExpeditionsAmount()-gameState.getCompletedExpeditions()+"");
        goldAmount.setText(gameState.getGold()+"");
        pointTotal.setText(gameState.getCompletedExpeditions() + gameState.getExpeditionsAmount() + gameState.getGold() +"");
    }

    /**
     * Closes the application, as apposed to trying again, which actually has invited a swathe of bugs.
     */
    @FXML
    public void onCloseButtonClicked(){
        Stage stage = (Stage) closeButton.getScene().getWindow();
        stage.close();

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
     * Changes depending on state of game, having won or lost.
     */
    @Override
    protected String getTitle() {
        if (hasWon){
            return "Good game! I'm proud of you";
        } else {
            return "Wow... you suck...";
        }

    }
}

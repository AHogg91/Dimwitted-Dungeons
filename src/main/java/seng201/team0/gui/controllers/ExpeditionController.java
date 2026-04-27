package seng201.team0.gui.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label; //Errors when I used the alternative versions for buttons/Labels
import javafx.scene.layout.VBox;
import seng201.team0.gui.ScreenController;
import seng201.team0.gui.ScreenNavigator;
import seng201.team0.models.expeditionModels.Expedition;
import seng201.team0.models.expeditionModels.ExpeditionOption;
import seng201.team0.models.GameState;


import java.util.Arrays;
import java.util.List;

public class ExpeditionController extends ScreenController{
    private Expedition testExpedition; //in future will have expedition be randomly picked from list
    private List<ExpeditionOption> options;
    private ExpeditionOption chosenOption;
    private List <javafx.scene.control.Button> buttons;
    private Boolean confirmedOption = false;
    public ExpeditionController(ScreenNavigator navigator, GameState gameState){
        super(navigator, gameState);
        this.chosenOption = null;
        this.testExpedition=new Expedition(gameState);
        this.options = testExpedition.getExpeditionOptions();
        System.out.println(this.options);


        //System.out.println(this.buttons.get(0).getText());
        //Cannot set buttonlist in constructor
    }

    @FXML private Label expeditionsFinished;
    @FXML private Label totalExpeditions;
    @FXML private Label expeditionDescription;
    @FXML private Label goldAmount;

    @FXML private VBox optionsContainer; //For dynamic systems, I'm thinking we just get length of expedition options, and
    @FXML private Button expeditionOption1;
    @FXML private Button expeditionOption2;
    @FXML private Button expeditionOption3;
    @FXML private Button expeditionOption4;
    @FXML private Label chosenOptionMessage;
    @FXML private Button makeExpeditionChoice;

    public void initialize() {
        this.buttons = Arrays.asList(expeditionOption1,expeditionOption2,expeditionOption3,expeditionOption4);
        expeditionsFinished.setText(gameState.getCompletedExpeditions()+"");
        totalExpeditions.setText(gameState.getExpeditionsAmount()+"");
        expeditionDescription.setText(testExpedition.getExpeditionMessage());
        for (int i = 0;i<options.size();i++){
            buttons.get(i).setText(options.get(i).getName());
        } //I understand how to limit the amount of buttons appearing, but not how to stop their 'actions' from being implemented
    }
    @FXML
    public void onOption1Clicked(){
        handleOptionClick(0);
    }
    @FXML
    public void onOption2Clicked(){
        handleOptionClick(1);
    }
    @FXML
    public void onOption3Clicked(){
        handleOptionClick(2);
    }
    @FXML
    public void onOption4Clicked(){
        handleOptionClick(3);
    }
    private void handleOptionClick(int index) {
        this.chosenOption = options.get(index);
        handleSelectedButton(index);
    }
    /**
     * Sets the style of each of our buttons to none,
     * then takes the chosenOption and emboldens to make
     * clear which button is to be selected
     * */
    private void handleSelectedButton(int index){
        for (int i = 0;i<options.size();i++){
            this.buttons.get(i).setStyle("");
        }
        this.buttons.get(index).setStyle("-fx-background-color: #dfdfd5; -fx-border-color: #bfbfab");
        //buttons.get(index).setStyle("-fx-border-color: #bfbfab");
    }
    private void lockButtons(){
        for (int i = 0;i<options.size();i++){
            this.buttons.get(i).setStyle("-fx-background-color: #dfdfd5");
            this.buttons.get(i).setDisable(true);
        }
    }
    @FXML
    public void onMakeExpeditionChoiceClicked(){
        if (!this.confirmedOption){
            if (this.chosenOption == null){
                return;
            } else {
                this.chosenOption.attemptOption(gameState);
                gameState.completeExpedition(); //Will need to update page
                //System.out.println(this.chosenOption.getName());
                lockButtons();
                chosenOptionMessage.setText(this.chosenOption.getCompletionMessage());
                makeExpeditionChoice.setText("Move Forth!");
                makeExpeditionChoice.setStyle("-fx-background-color: gold; -fx-border-color: #bfbfab");
                this.confirmedOption = true;
            }
        } else {
            navigator.launchScreen(new HallController(navigator,gameState));
        }

    }

    @Override
    protected String getFxmlFile() {
        return "/fxml/expeditionScreen.fxml";
    }
    @Override
    protected String getTitle() {
        return "Expedition-ing it!";
    }
}

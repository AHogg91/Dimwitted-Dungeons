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
import seng201.team0.models.expeditionModels.ExpeditionSequence;
import seng201.team0.models.expeditionModels.ExpeditionType;
import seng201.team0.services.PartyService;
import seng201.team0.services.expeditionServices.ExpeditionService;


import java.util.Arrays;
import java.util.List;

public class ExpeditionController extends ScreenController{
    private ExpeditionService expeditionService;

    private ExpeditionSequence expeditionSequence;
    private int expeditionNo = 0;
    private int completedInSequence = 0; //need to keep seperate since expeditionNo is an index we reset
    private Expedition currentExpedition;
    private List<ExpeditionOption> options;
    ExpeditionType expeditionType;

    private ExpeditionOption chosenOption = null;
    private List <javafx.scene.control.Button> buttons;
    private Boolean confirmedOption = false;
    private Boolean passedExpeditionOption;

    public ExpeditionController(ScreenNavigator navigator, GameState gameState, ExpeditionType expeditionType){
        super(navigator, gameState);
        this.expeditionService=new ExpeditionService(gameState);
        this.expeditionType = expeditionType;
        this.expeditionSequence = expeditionService.getSequenceFromType(expeditionType);
        this.currentExpedition = expeditionSequence.getExpeditions().get(expeditionNo); //using it here as an idea
        this.options = currentExpedition.getExpeditionOptions();

        //this.currentExpedition=expeditionService.getExpeditionFromType(expeditionType); //pass expeditionType here
        //this.options = currentExpedition.getExpeditionOptions();
    }

    @FXML private Label expeditionsFinished;
    @FXML private Label totalExpeditions;
    @FXML private Label expeditionDescription;
    @FXML private Label goldAmount;

    @FXML private Button expeditionOption1;
    @FXML private Button expeditionOption2;
    @FXML private Button expeditionOption3;
    @FXML private Button expeditionOption4;
    @FXML private Button expeditionOption5;
    @FXML private Label chosenOptionMessage;
    @FXML private Button makeExpeditionChoice;

    //gonna have to replace ALL of this D:
    public void initialize() {
        this.buttons = Arrays.asList(expeditionOption1,expeditionOption2,expeditionOption3,expeditionOption4,expeditionOption5);
        updatePage();
        expeditionUpdate();

    }
    public void updatePage(){
        expeditionsFinished.setText(gameState.getCompletedExpeditions()+""); //might change these two with differing values
        totalExpeditions.setText(gameState.getExpeditionsAmount()+"");  // I'm thinking 'progress' through sequence, but idk hwo to do thgis
        goldAmount.setText("Gold: " + gameState.getGold());
    }
    public void expeditionUpdate(){
        expeditionDescription.setText(currentExpedition.getExpeditionMessage());
        for (Button button:buttons){
            button.setDisable(true);
            button.setStyle("-fx-background-color: #9d9d97; -fx-border-color: #84847d");
            button.setText("");
        }
        for (int i = 0;i<options.size();i++){
            buttons.get(i).setStyle("");
            buttons.get(i).setDisable(false);
            buttons.get(i).setText(options.get(i).getName());
        }
        chosenOptionMessage.setText("Make your choice..");
        makeExpeditionChoice.setText("CHOOSE!");
        makeExpeditionChoice.setStyle("");
        this.confirmedOption = false;
        this.chosenOption = null;
        this.passedExpeditionOption = false;
    }

    public void nextExpedition(){
        this.currentExpedition=expeditionSequence.getExpeditions().get(expeditionNo);
        this.options = currentExpedition.getExpeditionOptions();
        expeditionUpdate();



    }

    @FXML
    public void onOption1Clicked(){handleOptionClick(0);}
    @FXML
    public void onOption2Clicked(){handleOptionClick(1);}
    @FXML
    public void onOption3Clicked(){handleOptionClick(2);}
    @FXML
    public void onOption4Clicked(){handleOptionClick(3);}
    @FXML
    public void onOption5Clicked(){handleOptionClick(4);}

    /**
     * Defines our chosenOption;
     * Sets the style of each of our buttons to none,
     * then takes the chosenOption (via param index) and emboldens to make
     * clear which button is to be selected;
     * */
    private void handleOptionClick(int index) {
        this.chosenOption = options.get(index);
        for (int i = 0;i<options.size();i++){
            this.buttons.get(i).setStyle("");
        }
        this.buttons.get(index).setStyle("-fx-background-color: #dfdfd5; -fx-border-color: #bfbfab");
    }

    /**
     * After we've selected and confirmed our option choice, locks and disables all buttons
     * makes clear our choice by emboldening, color dependent on success/failure of option
     * for extra clarity.
     */
    private void lockButtons(){
        for (int i = 0;i<options.size();i++){
            this.buttons.get(i).setStyle("-fx-background-color: #dfdfd5");
            this.buttons.get(i).setDisable(true);
        }
        String passColour; //had to define here, freaked out otherwise
        if (passedExpeditionOption){passColour = "Green";
        } else{passColour = "Red";}
        int chosenIndex = this.options.indexOf(this.chosenOption);
        this.buttons.get(chosenIndex).setStyle("-fx-background-color: #dfdfd5; -fx-border-color: "+passColour);
    }

    @FXML
    public void onMakeExpeditionChoiceClicked(){
        if (!this.confirmedOption){
            if (this.chosenOption == null){
                return;
            } else {
                this.chosenOption.attemptOption(); //Still need to update page
                this.passedExpeditionOption = chosenOption.getPassedAttempt();
                //gameState.completeExpedition(); I think we'll leave this for now.
                updatePage();
                lockButtons();
                chosenOptionMessage.setText(this.chosenOption.getCompletionMessage());
                makeExpeditionChoice.setText("Move Forth!");
                makeExpeditionChoice.setStyle("-fx-background-color: gold; -fx-border-color: #bfbfab");
                this.confirmedOption = true;
            }
        } else {
            this.expeditionNo++;
            this.completedInSequence++;
            if (this.expeditionNo>=expeditionSequence.getExpeditions().size()){
                if (this.completedInSequence>=4){
                    navigator.launchScreen(new HallController(navigator,gameState));
                } else {
                    this.expeditionNo = 0;
                    this.expeditionSequence = this.expeditionService.getSequenceFromType(this.expeditionType);
                    this.currentExpedition = expeditionSequence.getExpeditions().get(expeditionNo); //using it here as an idea
                    this.options = currentExpedition.getExpeditionOptions();
                    expeditionUpdate();
                }
            } else {
                nextExpedition();
                gameState.completeExpedition();
                PartyService partyService = new PartyService(gameState.getActiveParty());
                gameState.spendGold(partyService.partyTotalPay()); //I don't think this works??
            }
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

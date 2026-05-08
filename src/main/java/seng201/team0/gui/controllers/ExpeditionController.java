package seng201.team0.gui.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import seng201.team0.gui.ScreenController;
import seng201.team0.gui.ScreenNavigator;
import seng201.team0.models.Adventurer;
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
    private final ExpeditionService expeditionService;

    private ExpeditionSequence expeditionSequence;
    private int expeditionNo = 0;
    private int completedInSequence = 0; //need to keep seperate since expeditionNo is an index we reset
    private Expedition currentExpedition;
    private List<ExpeditionOption> options;
    private final ExpeditionType expeditionType;

    private ExpeditionOption chosenOption = null;
    private List <javafx.scene.control.Button> buttons;
    private Boolean confirmedOption = false;
    private Boolean passedExpeditionOption;

    /**
     * Creates an ExpeditionController (The controller for all functionality on the page)
     * initialising the expedition service we use to get ExepditionSequences from JSON,
     * @param expeditionType defines the type for which we get our Sequence from, and the controller
     * iterates through each expedition in Sequence.
     * @param navigator is the (one instance) screen navigator used to transition between pages
     * @param gameState is the (one instance) current game state we get info required from every page
     *
     */
    public ExpeditionController(ScreenNavigator navigator, GameState gameState, ExpeditionType expeditionType){
        super(navigator, gameState);
        this.expeditionService=new ExpeditionService(gameState);
        this.expeditionType = expeditionType;
        this.expeditionSequence = expeditionService.getSequenceFromType(expeditionType);
        this.currentExpedition = expeditionSequence.getExpeditions().get(expeditionNo); //using it here as an idea
        this.options = currentExpedition.getExpeditionOptions();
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

    /**
     * Initial set up when screen loaded
     * Set gold and selected labels
     * Set expeditionOptions so we can consistently iterate over
     */
    public void initialize() {
        this.buttons = Arrays.asList(expeditionOption1,expeditionOption2,expeditionOption3,expeditionOption4,expeditionOption5);
        updatePage();
        expeditionUpdate();

    }

    /**
     * This is the intermediary function that currently just updates the text-label for gold;
     */
    public void updatePage(){
        expeditionsFinished.setText(gameState.getCompletedExpeditions()+""); //might change these two with differing values
        totalExpeditions.setText(gameState.getExpeditionsAmount()+"");  // I'm thinking 'progress' through sequence, but idk hwo to do thgis
        goldAmount.setText("Gold: " + gameState.getGold());
    }

    /**
     * "Resets" the page to what it looks like before user-interaction, when used in conjunction with our
     *  nextExpedition method, loads up the options and text for the next expedition in Sequence
     *  The first for loop disables and blacks out all buttons, the second for loop enables all buttons
     *  that we need to use, up to the amount of options we have.
     */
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

    /**
     * Just loads the next Expedition from the ExpeditionSequence to our class variables
     * then updates the page buttons/labels to show this change.
     */
    public void nextExpedition(){
        this.currentExpedition=expeditionSequence.getExpeditions().get(expeditionNo);
        this.options = currentExpedition.getExpeditionOptions();
        expeditionUpdate();

    }
    private void removeDeadAdventurers() {
        PartyService partyService = new PartyService(gameState.getActiveParty());
        for (Adventurer adventurer : partyService.getDeadMembers()) {
            gameState.removeFromParty(adventurer);
        }
    }

    /**
     * Each button is static, each method a tag for each button's onAction,
     * NOTE, option4/option5 may not be used 100% of the time, are disabled in
     * expeditionUpdate
     */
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
     * After we've selected and confirmed our option choice, locks and disables all buttons,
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

    /**
     * Handles the "choose" action button click.
     * If the player has selected but not yet chosen an option, then on first click, the option is attempted,
     * buttons are locked, optionText is displayed (depending on success) along with party changes
     * and the button changes to "Move Forth!" On the second click, the sequence advances to the next expedition.
     * If the current sequence is over and 4 or more expeditions have been completed, the party gets paid
     * loses some stamina, expeditionCount increments, and loads back to hallScreen. If less than 4 expeditions
     * have been finished, chooses another ExpeditionSequence of the same type, and iterates through similarly.
     * Does nothing if no option has been selected yet.
     */
    @FXML
    public void onMakeExpeditionChoiceClicked(){
        if (!this.confirmedOption){ //has option been run?
            if (this.chosenOption == null){ // if nothing selected
                return;
            } else { //confirmed option, run
                this.chosenOption.attemptOption(); //Still need to update page
                this.passedExpeditionOption = chosenOption.getPassedAttempt();
                //gameState.completeExpedition(); I think we'll leave this for now.
                updatePage();
                lockButtons();
                removeDeadAdventurers();
                if (gameState.getActiveParty().isEmpty()){ //will move this to the 'intermediary' part
                    System.out.println("EVERYONE DIED BRUHHHHHHHHHHHHHHHHHHH");
                    navigator.launchScreen(new FinishController(navigator,gameState,
                            false,"EVERYONE DIED BRUHHHHHHHHHHHHHHHHHHH"));
                }
                chosenOptionMessage.setText(this.chosenOption.getCompletionMessage());
                makeExpeditionChoice.setText("Move Forth!");
                makeExpeditionChoice.setStyle("-fx-background-color: gold; -fx-border-color: #bfbfab");
                this.confirmedOption = true;
            }
        } else { //this block attempts to change to the next expedition
            advanceSequence(); //going to try and seperate this mega-function into a few smaller ones, so I can
            //more feasibly make
        }
    }

    //==========================[Expedition Sequencing]==========================//
    public void advanceSequence(){
        this.expeditionNo++;
        this.completedInSequence++;
        if (this.expeditionNo>=expeditionSequence.getExpeditions().size()){ //if the current sequence is finished
            if (this.completedInSequence>=4){ //if we've completed 4 events
                finished();
            } else { //if we havent completed 4 events, run a new sequence
                this.expeditionNo = 0;
                this.expeditionSequence = this.expeditionService.getSequenceFromType(this.expeditionType);
                this.currentExpedition = expeditionSequence.getExpeditions().get(expeditionNo); //using it here as an idea
                this.options = currentExpedition.getExpeditionOptions();
                expeditionUpdate();
            }
        } else {
            nextExpedition();
        }
    }
    public void finished(){
        gameState.completeExpedition();
        if (gameState.getCompletedExpeditions() == gameState.getExpeditionsAmount()){
            System.out.println("YOU FINSIHDE! YES...!!!! IM FREEEEEEEEEE");
            navigator.launchScreen(new FinishController(navigator,gameState,
                    true,"YOU FINSIHDE! YES...!!!! IM FREEEEEEEEEE"));
            return;
        }
        PartyService partyService = new PartyService(gameState.getActiveParty());
        try {
            gameState.spendGold(partyService.partyTotalPay());
        } catch(Exception e){
            System.out.println("YOU ARE BROKE! CANT PAY YO WAGES!");
            navigator.launchScreen(new FinishController(navigator,gameState,
                    false,"YOU ARE BROKE! CANT PAY YO WAGES!"));
            return;
        }
        partyService.changePartyStamina(-5); //static stamina loss
        removeDeadAdventurers();
        if (gameState.getActiveParty().isEmpty()){ //will move this to the 'intermediary' part
            System.out.println("EVERYONE DIED BRUHHHHHHHHHHHHHHHHHHH");
            navigator.launchScreen(new FinishController(navigator,gameState,
                    false,"EVERYONE DIED BRUHHHHHHHHHHHHHHHHHHH"));
            return;
        }
        navigator.launchScreen(new HallController(navigator,gameState));
    }

    /**
     * @return the filePath that we associate with this controller, used by ScreenNavigator
     */
    @Override
    protected String getFxmlFile() {
        return "/fxml/expeditionScreen.fxml";
    }
    /**
     * @return the title that we display at the top of the screen
     */
    @Override
    protected String getTitle() {
        return "Expedition-ing it!";
    }
}

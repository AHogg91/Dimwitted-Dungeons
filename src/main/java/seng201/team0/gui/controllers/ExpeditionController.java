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

/**
 * Controller for the expedition screen, manages expedition flow from expedition sequences.
 * Handles all UI elements such as user selecting expedition options and displaying adventurers.
 * Refreshes UI to handle updates to your active party and to the next expedition sequence.
 */
public class ExpeditionController extends ScreenController{
    /** The service class for the controller */
    private final ExpeditionService expeditionService;
    /** The current sequence of expeditions being iterated through */
    private ExpeditionSequence expeditionSequence;
    /** Integer index of the current expedition event within the sequence */
    private int expeditionNo = 0;
    /** Total amount of expedition events completed within the current expedition */
    private int completedInSequence = 0; //need to keep seperate since expeditionNo is an index we reset
    /** The expedition currently in play */
    private Expedition currentExpedition;
    /** List of available options the user can choose from  */
    private List<ExpeditionOption> options;
    /** The type of expedition */
    private final ExpeditionType expeditionType;

    /** Option the player has highlighted but not yet confirmed. null if not selected any */
    private ExpeditionOption chosenOption = null;
    /** Option buttons */
    private List <javafx.scene.control.Button> buttons;
    /** Whether the user has confirmed their chosen option in the expedition */
    private Boolean confirmedOption = false;
    /** Whether the users chosen option passes its check */
    private Boolean passedExpeditionOption;
    /** List of labels to display adventurers */
    private List<Label> nameLabels, stamLabels, percLabels;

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

    @FXML private Label advName0, advName1, advName2, advName3, advName4;
    @FXML private Label advStam0, advStam1, advStam2, advStam3, advStam4;
    @FXML private Label advPerc0, advPerc1, advPerc2, advPerc3, advPerc4;

    /**
     * Initial set up when screen loaded
     * Set gold and selected labels
     * Set expeditionOptions as buttons so we can consistently iterate over
     */
    public void initialize() {
        expeditionsFinished.setText(gameState.getCompletedExpeditions()+"");
        totalExpeditions.setText(gameState.getExpeditionsAmount()+"");
        nameLabels = List.of(advName0, advName1, advName2, advName3, advName4);
        stamLabels = List.of(advStam0, advStam1, advStam2, advStam3, advStam4);
        percLabels = List.of(advPerc0, advPerc1, advPerc2, advPerc3, advPerc4);
        this.buttons = Arrays.asList(expeditionOption1,expeditionOption2,expeditionOption3,expeditionOption4,expeditionOption5);
        updatePage();
        expeditionUpdate();

    }

    /**
     * This is the intermediary function that currently just updates the text-label for gold and adventurers
     */
    public void updatePage(){
        goldAmount.setText("Gold: " + gameState.getGold());
        displayAdventurers();
    }

    /**
     * Displays your active party on the expedition screen that refreshes after each event.
     */
    public void displayAdventurers() {
        for (int i = 0; i < nameLabels.size(); i++) {
            nameLabels.get(i).setText("");
            stamLabels.get(i).setText("");
            percLabels.get(i).setText("");
        }
        for (int i = 0; i < gameState.getActiveParty().size(); i++) {
            Adventurer adventurer = gameState.getActiveParty().get(i);
            nameLabels.get(i).setText(adventurer.getName());
            stamLabels.get(i).setText("Stamina: " + adventurer.getStamina());
            percLabels.get(i).setText("Perception: " + adventurer.getPerception());
        }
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
            options.get(i).iterateTargetText();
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

    /**
     * Uses {@link PartyService} to iterate through all dead (stamina <= 0) members in active party,
     * and remove them. Defined here as PartyService is merely a bunch of getter/setter methods,
     * does not have access to GameState.
     */
    private void removeDeadAdventurers() {
        PartyService partyService = new PartyService(gameState.getActiveParty());
        for (Adventurer adventurer : partyService.getDeadMembers()) {
            gameState.removeFromParty(adventurer);
        }
    }

     //Each button is static, each method a tag for each button's onAction,
     //NOTE, option4/option5 may not be used 100% of the time, are disabled in expeditionUpdate

    /** Handles expedition option one being clicked */
    @FXML
    public void onOption1Clicked(){handleOptionClick(0);}
    /** Handles expedition option two being clicked */
    @FXML
    public void onOption2Clicked(){handleOptionClick(1);}
    /** Handles expedition option three being clicked */
    @FXML
    public void onOption3Clicked(){handleOptionClick(2);}
    /** Handles expedition option four being clicked, may be disabled depending on the expedition */
    @FXML
    public void onOption4Clicked(){handleOptionClick(3);}
    /** Handles expedition option five being clicked, may be disabled depending on the expedition */
    @FXML
    public void onOption5Clicked(){handleOptionClick(4);}

    /**
     * Defines our chosenOption;
     * Sets the style of each of our buttons to none,
     * @param index is the index of the expeditionOption
     * we intend to make chosenOption, and emboldens to make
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
     */
    @FXML
    public void onMakeExpeditionChoiceClicked(){
        if (!this.confirmedOption){ //has option been run?
            if (this.chosenOption == null){ // if nothing selected
                return;
            } else { //confirmed option, run
                this.chosenOption.attemptOption(); //Still need to update page
                this.passedExpeditionOption = chosenOption.getPassedAttempt();
                removeDeadAdventurers();
                updatePage();
                lockButtons();

                if (gameState.getActiveParty().isEmpty()){
                    navigator.launchScreen(new FinishController(navigator,gameState,
                            false,"EVERYONE DIED!"));
                }
                chosenOptionMessage.setText(this.chosenOption.getCompletionMessage());
                makeExpeditionChoice.setText("Move Forth!");
                makeExpeditionChoice.setStyle("-fx-background-color: gold; -fx-border-color: #bfbfab");
                this.confirmedOption = true;
            }
        } else { //this block attempts to change to the next expedition
            advanceSequence();
        }
    }

    //==========================[Expedition Sequencing]==========================//

    /**
     * Advances the sequence of expedition events.
     * If its >=4 we finished the events, otherwise run a new sequence
     */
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
            nextExpedition(); //run next expedition in sequence
        }
    }

    /**
     * Determines what to do when expeditionSequence is finished, and we've completed the mandatory no of events.
     * If the completed expeditions is the same as expedition amount the user wins
     * If the user cannot pay their adventurers they lose.
     * If every adventurer has no stamina they lose
     * Else, random 50% chance for a random event or go straight to hall menu.
     * Note that at the end of every expedition, each party member loses 5 stamina, and the party gains 50 gold (gold is to help balancing and is supposedly in the project dictation)
     */
    public void finished(){
        gameState.completeExpedition();
        if (gameState.getCompletedExpeditions() == gameState.getExpeditionsAmount()){

            navigator.launchScreen(new FinishController(navigator,gameState,
                    true,"YOU WON!"));
            return;
        }
        gameState.addGold(50); //Dunno if adding this is a good idea, but got told to.
        PartyService partyService = new PartyService(gameState.getActiveParty());
        try {
            gameState.spendGold(partyService.partyTotalPay());
        } catch(Exception e){ //spendGold throws exception if total < 0, this way we can still display gold had on finishScreen
            navigator.launchScreen(new FinishController(navigator,gameState,
                    false,"YOU ARE BROKE! CANT PAY YOUR WAGES!"));
            return;
        }
        partyService.changePartyStamina(-5); //static stamina loss
        removeDeadAdventurers();
        if (gameState.getActiveParty().isEmpty()){
            navigator.launchScreen(new FinishController(navigator,gameState,
                    false,"The party collapses in exhaustion, no stamina to make it back home..."));
            return;
        }
        if (Math.random() <= 1.0 / 2) {
            navigator.launchScreen(new RandomEventController(navigator, gameState));
        } else {
            navigator.launchScreen(new HallController(navigator, gameState));
        }
    }

    /**
     * @return the filePath that we associate with this controller, used by ScreenNavigator
     */
    @Override
    protected String getFxmlFile() {
        return "/fxml/ExpeditionScreen.fxml";
    }
    /**
     * @return the title that we display at the top of the screen
     */
    @Override
    protected String getTitle() {
        return "Expedition-ing it!";
    }
}

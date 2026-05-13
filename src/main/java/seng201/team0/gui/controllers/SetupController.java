package seng201.team0.gui.controllers;

import javafx.fxml.FXML;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.control.TextField;
import seng201.team0.gui.ScreenController;
import seng201.team0.gui.ScreenNavigator;
import seng201.team0.models.Adventurer;
import seng201.team0.models.GameState;
import seng201.team0.services.SetUpService;

import java.util.List;

import static javafx.scene.paint.Color.BLACK;
import static javafx.scene.paint.Color.RED;

/**
 * Controller for setup screen
 * handles guild name, expeditions selected, difficulty, starting adventurers
 * communicates with {@link SetUpService} for logic and setting GameState
 */
public class SetupController extends ScreenController {
    @FXML private TextField chooseGuildName;
    @FXML private Label errorGuildName;

    @FXML private Button easyButton, normalButton, hardButton;

    @FXML private Slider expeditionsSlider;

    @FXML private Label advName0, advName1, advName2, advName3, advName4;
    @FXML private Label advStam0, advStam1, advStam2, advStam3, advStam4;
    @FXML private Label advPerc0, advPerc1, advPerc2, advPerc3, advPerc4;
    @FXML private Label advHire0, advHire1, advHire2, advHire3, advHire4;
    @FXML private Label advPay0, advPay1, advPay2, advPay3, advPay4;
    @FXML private Button advBuy0, advBuy1, advBuy2, advBuy3, advBuy4;
    @FXML private Label adventurersSelected;
    @FXML private Label goldAmount;

    @FXML
    private Button startGameButton;

    /** service handling setup controller logic */
    private final SetUpService setUpService;

    /** labels for adventurer statistics */
    private List<Label> nameLabels, stamLabels, percLabels, hireLabels, payLabels;

    /** List of buy buttons for adventurers */
    private List<Button> buyButtons;

    /** List of available adventurers to buy */
    private List<Adventurer> availableAdventurers;

    /** Integer for amount of selected adventurers */
    private int numAdventurersSelected = 0;

    /**
     * Constructor for setup controller
     * @param navigator screen navigator instance passed through every controller
     * @param gameState game state instance passed through every controller
     * constructs setupservice for functionality of ui
     */
    public SetupController(ScreenNavigator navigator, GameState gameState){
        super(navigator, gameState);
        setUpService = new SetUpService(gameState);
    }

    /**
     * Initial set up when screen loaded
     * Set gold and selected labels
     * Set all adventurer labels
     * Set adventurer buy buttons
     */
    public void initialize() {
        refresh();
        onNormalClicked(); // can not avoid duplicate code from shop and setup, required to use the list.of to set labels properly for both classes (even with helper)
        nameLabels = List.of(advName0, advName1, advName2, advName3, advName4);
        stamLabels = List.of(advStam0, advStam1, advStam2, advStam3, advStam4);
        percLabels = List.of(advPerc0, advPerc1, advPerc2, advPerc3, advPerc4);
        hireLabels = List.of(advHire0, advHire1, advHire2, advHire3, advHire4);
        payLabels = List.of(advPay0, advPay1, advPay2, advPay3, advPay4);
        buyButtons = List.of(advBuy0, advBuy1, advBuy2, advBuy3, advBuy4);

        availableAdventurers = setUpService.getAvailableAdventurers();
        for (int i = 0; i < availableAdventurers.size(); i++) { // same here tried with helper class but IntelliJ still said duplicated code, just boilerplate
            Adventurer adventurer = availableAdventurers.get(i);
            nameLabels.get(i).setText(adventurer.getName());
            stamLabels.get(i).setText("Stamina: " + adventurer.getStamina());
            percLabels.get(i).setText("Perception: " + adventurer.getPerception());
            hireLabels.get(i).setText("Hiring Cost: " + adventurer.getHireCost());
            payLabels.get(i).setText("Pay: " + adventurer.getPay());
        }

        for (int i = 0; i < buyButtons.size(); i++) {
            final int index = i;
            buyButtons.get(i).setOnAction(event -> handleBuyAdv(index));
        }
    }

    /**
     * Checks if you can buy and no more than 3 adventurers selected
     * Sets button to sold and disables it
     * Increases selected count and refresh labels
     * If failure, set text colour to red to highlight it
     * @param index integer index of adventurer in availableAdventurers
     */
    private void handleBuyAdv(int index) {
        if (setUpService.isBuySuccess(availableAdventurers.get(index), numAdventurersSelected)) {
            buyButtons.get(index).setText("Sold");
            buyButtons.get(index).setDisable(true);
            numAdventurersSelected++;
            refresh();
        } else {
            adventurersSelected.setTextFill(RED);
        }
    }

    /**
     * refreshes gold and adventurers selected labels
     */
    private void refresh() {
        goldAmount.setText("Gold: " + gameState.getGold());
        adventurersSelected.setText("Selected: " + numAdventurersSelected + "/3");
    }

    /**
     * set difficulty multiplier to 1.5 (easy)
     */
    @FXML
    private void onEasyClicked() {
        setUpService.setDifficulty(1.5);
        easyButton.setStyle("-fx-background-color: #8FB341; -fx-text-fill: white");
        normalButton.setStyle("");
        hardButton.setStyle("");
    }

    /**
     * set difficulty multiplier to 1 (normal)
     */
    @FXML
    private void onNormalClicked() {
        setUpService.setDifficulty(1);
        easyButton.setStyle("");
        normalButton.setStyle("-fx-background-color: #4DB5B8; -fx-text-fill: white");
        hardButton.setStyle("");
    }

    /**
     * set difficulty multiplier to 0.5 (hard)
     */
    @FXML
    private void onHardClicked() {
        setUpService.setDifficulty(0.5);
        easyButton.setStyle("");
        normalButton.setStyle("");
        hardButton.setStyle("-fx-background-color: #B34040; -fx-text-fill: white");
    }

    /**
     * Checks if guild name not valid and/or adventure selected valid sets text to red to emphasize
     * If valid, set guild name, expedition amount and launches hall menu
     */
    @FXML
    private void onStartGameButtonClicked(){
        boolean validName = setUpService.isValidGuildName(chooseGuildName.getText());
        boolean validParty = setUpService.isInitialPartyFull(numAdventurersSelected);

        if (!validName) {errorGuildName.setTextFill(RED);}
        else {errorGuildName.setTextFill(BLACK);}

        if (!validParty) {adventurersSelected.setTextFill(RED);}
        else {adventurersSelected.setTextFill(BLACK);}

        if (!validName || !validParty) return;

        gameState.setGuildName(chooseGuildName.getText());
        gameState.setExpeditionsAmount((int) expeditionsSlider.getValue());
        navigator.launchScreen(new HallController(navigator, gameState));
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

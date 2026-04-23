package seng201.team0.gui.controllers;

import javafx.fxml.FXML;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.control.TextField;
import seng201.team0.gui.ScreenController;
import seng201.team0.gui.ScreenNavigator;
import seng201.team0.models.GameState;
import seng201.team0.services.SetUpService;

import static javafx.scene.paint.Color.RED;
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

    private SetUpService setUpService;

    public SetupController(ScreenNavigator navigator, GameState gameState){
        super(navigator, gameState); //Every 'Controller' will extend the ScreenController (to implement 'generic' methods)
        setUpService = new SetUpService(gameState);
    }//And construct super-wise with a navigator, allowing each Controller to load the next scene

    public void initialize() {
        goldAmount.setText("Gold: " + gameState.getGold());
    }

    @FXML
    private void onEasyClicked() {
        setUpService.setDifficulty(1.5);
    }

    @FXML
    private void onNormalClicked() {
        setUpService.setDifficulty(1);
    }

    @FXML
    private void onHardClicked() {
        setUpService.setDifficulty(0.5);
    }

    /**
     * Loads the CharacterManagementScreen, will probably need to 'Lock' this, waiting for Characters, name, difficulty.
     */
    @FXML
    private void onStartGameButtonClicked(){
        if (!setUpService.isValidGuildName(chooseGuildName.getText())) {
            errorGuildName.setTextFill(RED);
            return;
        }
        gameState.setGuildName(chooseGuildName.getText());
        gameState.setExpeditionsAmount((int) expeditionsSlider.getValue());
        navigator.launchScreen(new HallController(navigator, gameState));
        // creates a new controller using the current navigator, so we only use one instance

    }
    @FXML
    private void handleBuyAdv() { //implementing this early so setupscreen doesn't freak out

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

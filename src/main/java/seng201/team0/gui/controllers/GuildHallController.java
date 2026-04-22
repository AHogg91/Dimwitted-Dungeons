package seng201.team0.gui.controllers;

import seng201.team0.gui.ScreenController;
import seng201.team0.gui.ScreenNavigator;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import seng201.team0.models.GameState;

public class GuildHallController extends ScreenController {
    private GameState gameState;
    public GuildHallController(ScreenNavigator navigator, GameState gameState){
        super(navigator);
        this.gameState = gameState;
    }

    //adventurer shop
    @FXML private Label advName0, advName1, advName2, advName3, advName4;
    @FXML private Label advStam0, advStam1, advStam2, advStam3, advStam4;
    @FXML private Label advPerc0, advPerc1, advPerc2, advPerc3, advPerc4;
    @FXML private Label advHire0, advHire1, advHire2, advHire3, advHire4;
    @FXML private Label advPay0, advPay1, advPay2, advPay3, advPay4;
    @FXML private Button advBuy0, advBuy1, advBuy2, advBuy3, advBuy4;

    //item shop
    @FXML private Label itemName0, itemName1, itemName2, itemName3, itemName4;
    @FXML private Label itemCost0, itemCost1, itemCost2, itemCost3, itemCost4;
    @FXML private Label itemDesc0, itemDesc1, itemDesc2, itemDesc3, itemDesc4;
    @FXML private Button itemBuy0, itemBuy1, itemBuy2, itemBuy3, itemBuy4;

    //misc
    @FXML private Label goldLabel;
    @FXML private Button backButton;

    @FXML
    private void onBackButtonClicked() {
        navigator.launchScreen(new HallController(navigator, gameState));
        //unloading stuff later
    }

    @FXML
    private void handleBuyAdv() { //to implement

    }

    @FXML
    private void handleBuyItem() { //to implement

    }

    @Override
    protected String getFxmlFile() {
        return "/fxml/guild_hall.fxml";
    }

    @Override
    protected String getTitle() {
        return "What'll get ya through the next one?";
    }
}

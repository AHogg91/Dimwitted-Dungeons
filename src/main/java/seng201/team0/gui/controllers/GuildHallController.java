package seng201.team0.gui.controllers;

import seng201.team0.gui.ScreenController;
import seng201.team0.gui.ScreenNavigator;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import seng201.team0.models.Adventurer;
import seng201.team0.models.GameState;
import seng201.team0.services.BuyResult;
import seng201.team0.services.GuildHallService;

import java.util.List;

import static javafx.scene.paint.Color.BLACK;
import static javafx.scene.paint.Color.RED;

public class GuildHallController extends ScreenController {
    public GuildHallController(ScreenNavigator navigator, GameState gameState){
        super(navigator, gameState);
        guildHallService = new GuildHallService(gameState);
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
    @FXML private Label status;

    /** labels for adventurer statistics */
    private List<Label> nameLabels, stamLabels, percLabels, hireLabels, payLabels;

    /** List of buy buttons for adventurers */
    private List<Button> buyButtons;

    /** List of available adventurers to buy */
    private List<Adventurer> availableAdventurers;

    private final GuildHallService guildHallService;

    @FXML
    private void onBackButtonClicked() {
        navigator.launchScreen(new HallController(navigator, gameState));
        //unloading stuff later
    }

    public void initialize() {
        refresh();
        nameLabels = List.of(advName0, advName1, advName2, advName3, advName4);
        stamLabels = List.of(advStam0, advStam1, advStam2, advStam3, advStam4);
        percLabels = List.of(advPerc0, advPerc1, advPerc2, advPerc3, advPerc4);
        hireLabels = List.of(advHire0, advHire1, advHire2, advHire3, advHire4);
        payLabels = List.of(advPay0, advPay1, advPay2, advPay3, advPay4);
        buyButtons = List.of(advBuy0, advBuy1, advBuy2, advBuy3, advBuy4);

        availableAdventurers = guildHallService.getAvailableAdventurers();
        for (int i = 0; i < availableAdventurers.size(); i++) {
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

    private void handleBuyAdv(int index) {
        BuyResult result = guildHallService.isBuySuccess(availableAdventurers.get(index));

        switch (result) {
            case SUCCESS_PARTY:
                buyButtons.get(index).setText("Sold");
                buyButtons.get(index).setDisable(true);
                refresh();
                status.setText("Adventurer added to party!");
                break;
            case SUCCESS_RESERVE:
                buyButtons.get(index).setText("Sold");
                buyButtons.get(index).setDisable(true);
                refresh();
                status.setText("Adventurer added to reserve party!");
                break;
            case FULL:
                status.setText("Both parties are full!");
                status.setTextFill(RED);
                break;
            case NO_GOLD:
                status.setText("Not Enough Gold!");
                status.setTextFill(RED);
                break;
        }

    }

    @FXML
    private void handleBuyItem() { //to implement

    }


    private void refresh() {
        goldLabel.setText("Gold: " + gameState.getGold());
        status.setText("");
        status.setTextFill(BLACK);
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

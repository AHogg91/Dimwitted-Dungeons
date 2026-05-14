package seng201.team0.gui.controllers;

import javafx.scene.paint.Color;
import seng201.team0.gui.ScreenController;
import seng201.team0.gui.ScreenNavigator;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import seng201.team0.models.Adventurer;
import seng201.team0.models.GameState;
import seng201.team0.models.items.Item;
import seng201.team0.services.BuyResult;
import seng201.team0.services.GuildHallService;

import java.util.List;

import static javafx.scene.paint.Color.BLACK;
import static javafx.scene.paint.Color.RED;

/**
 * Controller for guild hall screen (shop screen)
 * Handles displaying adventurers and items to be bought.
 * Handles buying adventurers and items.
 * Communicates with {@link GuildHallService} for logic
 */
public class GuildHallController extends ScreenController {

    /**
     * Constructor for guild hall controller.
     * Unlike other controllers, guild hall service is stored in gameState
     * This is so we can save shop screen between hall management screen and refresh it when expedition started.
     * @param navigator screen navigator shared through every controller.
     * @param gameState current game state shared through every controller.
     */
    public GuildHallController(ScreenNavigator navigator, GameState gameState){
        super(navigator, gameState);
        guildHallService = gameState.getGuildHallService();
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

    /** labels for adventurer/item statistics */
    private List<Label> nameLabels, stamLabels, percLabels, hireLabels, payLabels, itemNames, itemCosts, itemDescs;
    /** List of buy buttons for adventurers */
    private List<Button> buyButtons, itemBuyButtons;
    /** List of available adventurers to buy */
    private List<Adventurer> availableAdventurers;
    /** List of available items to buy */
    private List<Item> availableItems;
    /** Service handling guild hall logic */
    private final GuildHallService guildHallService;

    /**
     * initialization of guild hall screen.
     * Gets lists of names, stamina, perception, hirecost, pay, buy buttons for adventurers.
     * Also gets lists of names, costs, descriptions, buy buttons for items.
     * Calls set adventurers and items and refresh ui.
     */
    public void initialize() { // can not avoid duplicate code from shop and setup, required to use the list.of to set labels properly for both classes (even with helper class)
        nameLabels = List.of(advName0, advName1, advName2, advName3, advName4);
        stamLabels = List.of(advStam0, advStam1, advStam2, advStam3, advStam4);
        percLabels = List.of(advPerc0, advPerc1, advPerc2, advPerc3, advPerc4);
        hireLabels = List.of(advHire0, advHire1, advHire2, advHire3, advHire4);
        payLabels = List.of(advPay0, advPay1, advPay2, advPay3, advPay4);
        buyButtons = List.of(advBuy0, advBuy1, advBuy2, advBuy3, advBuy4);
        itemNames = List.of(itemName0, itemName1, itemName2, itemName3, itemName4);
        itemCosts = List.of(itemCost0, itemCost1, itemCost2, itemCost3, itemCost4);
        itemDescs = List.of(itemDesc0, itemDesc1, itemDesc2, itemDesc3, itemDesc4);
        itemBuyButtons = List.of(itemBuy0, itemBuy1, itemBuy2, itemBuy3, itemBuy4);

        setAdventurers();
        setItems();
        refresh();
    }

    /**
     * Set adventurer stats labels.
     * Also set adventurer buy button action depending on if adventurer been bought or not.
     */
    private void setAdventurers() { // same here tried with helper class but IntelliJ still said duplicated code, just boilerplate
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
            if (guildHallService.isAdventurerPurchases(i)) {
                buyButtons.get(index).setText("Sold");
                buyButtons.get(index).setDisable(true);
            }
        }
    }

    /**
     * Set item stats labels.
     * Also set item buy button action depending on if item been bought or not.
     */
    private void setItems() {
        availableItems = guildHallService.getCurrentItems();
        for (int i = 0; i < availableItems.size(); i++) {
            Item item = availableItems.get(i);
            itemNames.get(i).setText(item.getName());
            itemDescs.get(i).setText(item.getDescription());
            itemCosts.get(i).setText("Cost: " + item.getCost());
        }

        for (int i = 0; i < itemBuyButtons.size(); i++) {
            final int index = i;
            itemBuyButtons.get(i).setOnAction(event -> handleBuyItem(index));
            if (guildHallService.isItemPurchases(i)) {
                itemBuyButtons.get(index).setText("Sold");
                itemBuyButtons.get(index).setDisable(true);
            }
        }
    }

    /**
     * Buys selected item depending on result enum from service class.
     * If success, set it as sold and refresh UI, inform user by changing status label.
     * If item storage is full or not enough gold, inform user by changing status label.
     * @param index Integer for current item index.
     */
    private void handleBuyItem(int index) {
        BuyResult result = guildHallService.isItemBuySuccess(availableItems.get(index));

        switch (result) {
            case SUCCESSITEMAPPLIED:
                itemBuyButtons.get(index).setText("Sold");
                itemBuyButtons.get(index).setDisable(true);
                refresh();
                setStatus("Item successfully used!", BLACK);
                break;
            case SUCCESSITEMSTORAGE:
                setSold(itemBuyButtons.get(index));
                refresh();
                setStatus("Item send to storage!", BLACK);
                break;
            case FULL:
                setStatus("Item storage full!", RED);
                break;
            case NOGOLD:
                setStatus("Not Enough Gold!", RED);
                break;
        }
    }

    /**
     * Buys selected adventurer depending on result enum from service class.
     * If success, set it as sold and refresh UI, inform user by changing status label.
     * If parties are full or not enough gold, inform user by changing status label.
     * @param index Integer for current adventurer index.
     */
    private void handleBuyAdv(int index) {
        BuyResult result = guildHallService.isBuySuccess(availableAdventurers.get(index));

        switch (result) {
            case SUCCESSPARTY:
                setSold(buyButtons.get(index));
                refresh();
                setStatus("Adventurer added to party!", BLACK);
                break;
            case SUCCESSRESERVE:
                setSold(buyButtons.get(index));
                refresh();
                setStatus("Adventurer added to reserve party!", BLACK);
                break;
            case FULL:
                setStatus("Both parties are full!", RED);
                break;
            case NOGOLD:
                setStatus("Not Enough Gold!", RED);
                break;
        }
    }

    /**
     * Sets button to be sold by changing text to empty and disabling it.
     * @param button Button to be changed to sold
     */
    private void setSold(Button button) {
        button.setText("Sold");
        button.setDisable(true);
    }

    /**
     * Sets status label text and colour.
     * @param message String of message to display.
     * @param colour colour to set text to.
     */
    private void setStatus(String message, Color colour) {
        status.setText(message);
        status.setTextFill(colour);
    }

    /**
     * Refreshes gold and status label.
     */
    private void refresh() {
        goldLabel.setText("Gold: " + gameState.getGold());
        setStatus("", BLACK);
    }

    /**
     * Sets screen back to hall controller.
     */
    @FXML
    private void onBackButtonClicked() {
        navigator.launchScreen(new HallController(navigator, gameState));
    }
    @Override
    protected String getFxmlFile() {
        return "/fxml/GuildHall.fxml";
    }

    @Override
    protected String getTitle() {
        return "What'll get ya through the next one?";
    }
}

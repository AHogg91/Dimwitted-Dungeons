package seng201.team0.gui.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.paint.Color;
import seng201.team0.gui.ScreenController;
import seng201.team0.gui.ScreenNavigator;
import seng201.team0.models.Adventurer;
import seng201.team0.models.GameState;
import seng201.team0.models.items.Item;
import seng201.team0.services.CharacterManagementService;

import java.util.List;

import static javafx.scene.paint.Color.BLACK;
import static javafx.scene.paint.Color.RED;

/**
 * Controller for CharacterManagement screen.
 * Handles displaying main adventurers, reserve adventurers and items.
 * Handles retiring and swapping adventurers, equipping and selling items.
 * Communicates with {@link CharacterManagementService} for logic
 */
public class CharacterManagementController extends ScreenController {
    /**
     * Constructor for character management, initializes character management service for functionality of UI.
     * @param navigator screen navigator shared through every controller.
     * @param gameState current game state shared through every controller.
     */
    public CharacterManagementController(ScreenNavigator navigator, GameState gameState){
        super(navigator, gameState);
        characterManagementService = new CharacterManagementService(gameState);
    }
    //buttons for main and reserve adventurers and items
    @FXML private Button mainAdventurer1, mainAdventurer2, mainAdventurer3, mainAdventurer4, mainAdventurer5;
    @FXML private Button reserveAdventurer1, reserveAdventurer2, reserveAdventurer3, reserveAdventurer4, reserveAdventurer5;
    @FXML private Button item1, item2, item3, item4, item5;

    //labels for gold and status
    @FXML private Label goldAmount;
    @FXML private Label status;

    //Current Adventurer Section:
    @FXML private Button currentAdventurerName;
    @FXML private Label currentAdventurerStamina;
    @FXML private Label currentAdventurerPerception;
    @FXML private Label currentAdventurerPay;

    @FXML private Button equipButton;
    @FXML private Button swapAdventurerButton;
    @FXML private Button retireAdventurerButton;

    //items FXIDS
    @FXML private Label chosenItemName;
    @FXML private Label chosenItemValue;
    @FXML private Label chosenItemEffect;
    @FXML private Button sellItemButton;

    /** Fields that are lists of main and reserve adventurer and item buttons */
    private List<Button> adventurerMainNames, adventurerReserveNames, itemNames;
    /** Indexes for adventurer and items, set to -1 initially to signal no selected adventurer */
    private int adventurerIndex = -1;
    private int itemIndex = -1;
    /** Boolean to determine if adventurer from main party or not */
    private boolean isMainPartySelected = false;
    /** Boolean to determine if swap mode is enabled/disabled */
    private boolean swapMode = false;
    /** Service handling character management logic */
    private final CharacterManagementService characterManagementService;

    /**
     * Initialization of Character management screen.
     * Get list of main and reserve adventurers and items.
     * Calls refresh and set button actions methods.
     */
    public void initialize() {
        adventurerMainNames = List.of(mainAdventurer1, mainAdventurer2, mainAdventurer3, mainAdventurer4, mainAdventurer5);
        adventurerReserveNames = List.of(reserveAdventurer1, reserveAdventurer2, reserveAdventurer3, reserveAdventurer4, reserveAdventurer5);
        itemNames = List.of(item1, item2, item3, item4, item5);
        refresh();
        setButtonActions();
    }

    /**
     * Refreshes UI
     * Set gold amount and reset buttons.
     * Set text and enable buttons if they contain a main or reserve adventurer or item.
     */
    private void refresh() {
        goldAmount.setText(" " + gameState.getGold());
        resetButtons(adventurerMainNames);
        resetButtons(adventurerReserveNames);
        resetButtons(itemNames);

        for (int i = 0; i < gameState.getActiveParty().size(); i++) {
            adventurerMainNames.get(i).setText(gameState.getActiveParty().get(i).getName());
            adventurerMainNames.get(i).setDisable(false);
        }
        for (int i = 0; i < gameState.getReserveParty().size(); i++) {
            adventurerReserveNames.get(i).setText(gameState.getReserveParty().get(i).getName());
            adventurerReserveNames.get(i).setDisable(false);
        }
        for (int i = 0; i < gameState.getItemStorage().size(); i++) {
            itemNames.get(i).setText(gameState.getItemStorage().get(i).getName());
            itemNames.get(i).setDisable(false);
        }
    }

    /**
     * Resets buttons by setting text to empty and disabling them.
     * @param buttons List of buttons
     */
    private void resetButtons(List<Button> buttons) {
        buttons.forEach(button -> {
            button.setText("Empty");
            button.setDisable(true);
        });
    }

    /**
     * Sets button actions of main and reserve adventurers and items.
     * For main and reserve adventurers buttons, either set action to perform swap if swap mode enabled or display adventurer.
     * For item buttons, set it to displayItem.
     */
    private void setButtonActions() {
        for (int i = 0; i < adventurerMainNames.size(); i++) {
            final int index = i;
            adventurerMainNames.get(i).setOnAction(event -> {
                if (swapMode) {
                    performSwap(index);
                } else {
                    displayMainAdventurer(index);
                }
            });
        }

        for (int i = 0; i < adventurerReserveNames.size(); i++) {
            final int index = i;
            adventurerReserveNames.get(i).setOnAction(event -> {
                if (swapMode) {
                    performSwap(index);
                } else {
                    displayReserveAdventurer(index);
                }
            });
        }

        for (int i = 0; i < itemNames.size(); i++) {
            final int index = i;
            itemNames.get(i).setOnAction(event -> displayItem(index));
        }
    }

    /**
     * Displays main adventurer.
     * Update adventurer index and isMainPartySelected.
     * Call display adventurer.
     * @param index Integer of currently selected main adventurer index.
     */
    private void displayMainAdventurer(int index) {
        adventurerIndex = index;
        isMainPartySelected = true;
        Adventurer adventurer = gameState.getActiveParty().get(index);
        displayAdventurer(adventurer);
    }

    /**
     * Displays reserve adventurer.
     * Update adventurer index and isMainPartySelected.
     * Call display adventurer.
     * @param index Integer of currently selected reserve adventurer index.
     */
    private void displayReserveAdventurer(int index) {
        adventurerIndex = index;
        isMainPartySelected = false;
        Adventurer adventurer = gameState.getReserveParty().get(index);
        displayAdventurer(adventurer);
    }

    /**
     * Displays current selected adventurer by changing adventurer stat labels.
     * Enables retire, swap and equip buttons.
     * @param adventurer Adventurer type, current selected adventurer
     */
    private void displayAdventurer(Adventurer adventurer) {
        currentAdventurerName.setText(adventurer.getName());
        currentAdventurerStamina.setText(adventurer.getStamina() + "");
        currentAdventurerPerception.setText(adventurer.getPerception() + "");
        currentAdventurerPay.setText(adventurer.getPay() + "");
        retireAdventurerButton.setDisable(false);
        swapAdventurerButton.setDisable(false);
        equipButton.setDisable(false);
    }

    /**
     * Displays currently selected item by setting item stat labels.
     * Enables sell button and sets on action.
     * @param index Integer of current item index selectec
     */
    private void displayItem(int index) {
        itemIndex = index;
        Item item = gameState.getItemStorage().get(index);
        chosenItemName.setText(item.getName());
        chosenItemValue.setText(item.getCost() + "");
        chosenItemEffect.setText(item.getDescription());
        sellItemButton.setDisable(false);
        sellItemButton.setOnAction(event -> sellItem(item));
    }

    /**
     * Sells item selected by calling service class.
     * Clear item display and refresh
     * Notify user by changing status label
     * @param item Item type, current item selected
     */
    private void sellItem(Item item) {
        characterManagementService.sellItem(item);
        clearItemDisplay();
        refresh();
        setStatus("Item sold!", BLACK);
    }

    /**
     * Swaps adventurer with target adventurer.
     * Disables swap mode and swap adventurer from service class.
     * Resets selected adventurer and clears display and refresh
     * Notify user by changing status label
     * @param targetIndex integer of adventurer index user wants to swap with
     */
    private void performSwap(int targetIndex) {
        swapMode = false;
        characterManagementService.swapAdventurer(adventurerIndex, isMainPartySelected, targetIndex);
        adventurerIndex = -1;
        isMainPartySelected = false;
        clearAdventurerDisplay();
        refresh();
        setStatus("Adventurer swapped!", BLACK);
    }

    /**
     * Clears adventurer display by setting adventurer stats labels to blank and disabling retire, swap and equip buttons
     */
    private void clearAdventurerDisplay() {
        currentAdventurerName.setText("Select Adventurer");
        currentAdventurerStamina.setText("");
        currentAdventurerPerception.setText("");
        currentAdventurerPay.setText("");
        retireAdventurerButton.setDisable(true);
        swapAdventurerButton.setDisable(true);
        equipButton.setDisable(true);
    }

    /**
     * Clears item display by setting item stats label texts to blank and disabling sell button
     */
    private void clearItemDisplay() {
        chosenItemName.setText("");
        chosenItemValue.setText("");
        chosenItemEffect.setText("");
        sellItemButton.setDisable(true);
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
     * Return to hall manager screen if active party is not empty.
     */
    @FXML
    private void onBackButtonClicked(){
        if (!characterManagementService.isActivePartyEmpty()) {
            navigator.launchScreen(new HallController(navigator, gameState));
        } else {
            setStatus("You must have one active party member!", RED);
        }
    }

    /**
     * Retires an adventurer when clicked
     * If you can not retire, inform user through status label
     * Clears adventurer display and refreshes display if success.
     * Inform user of success through status label
     */
    @FXML
    private void onRetireClicked() {
        if (!characterManagementService.ifRetire(isMainPartySelected)) {
            setStatus("You must have one active party member!", RED);
            return;
        }
        characterManagementService.retireAdventurer(adventurerIndex, isMainPartySelected);
        retireAdventurerButton.setDisable(true);
        clearAdventurerDisplay();
        refresh();
        setStatus("Adventurer Retired!", BLACK);
    }

    /**
     * Enables swapping of adventurers.
     * Disable equip and retire buttons to avoid confusion
     * Enables/disables buttons depending on if user selected a main party adventurer or not
     */
    @FXML
    private void onSwapClicked() {
        swapMode = true;
        equipButton.setDisable(true);
        retireAdventurerButton.setDisable(true);
        if (isMainPartySelected) {
            adventurerReserveNames.forEach(button -> button.setDisable(false));
            adventurerMainNames.forEach(button -> button.setDisable(true));
        } else {
            adventurerMainNames.forEach(button -> button.setDisable(false));
            adventurerReserveNames.forEach(button -> button.setDisable(true));
        }
    }

    /**
     * Checks if item selected and equips an item.
     * Resets selected item and adventurer index, refreshes display and informs user of success
     * If no item selected, inform user through status label
     */
    @FXML
    private void onEquipClicked() {
        if (itemIndex != -1) {
            characterManagementService.equipItem(adventurerIndex, itemIndex, isMainPartySelected);
            itemIndex = -1;
            adventurerIndex = -1;
            clearItemDisplay();
            clearAdventurerDisplay();
            refresh();
            setStatus("Item equipped!", BLACK);
        } else {
            setStatus("No item selected!", RED);
        }
    }

    @Override
    protected String getFxmlFile() {
        return "/fxml/characterManagement2.fxml";
    }

    @Override
    protected String getTitle() {
        return gameState.getGuildName() + " Adventurers";
    }
}
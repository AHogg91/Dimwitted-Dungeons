package seng201.team0.gui.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import seng201.team0.gui.ScreenController;
import seng201.team0.gui.ScreenNavigator;
import seng201.team0.models.Adventurer;
import seng201.team0.models.GameState;
import seng201.team0.models.items.Item;
import seng201.team0.services.CharacterManagementService;

import java.util.List;

import static javafx.scene.paint.Color.BLACK;
import static javafx.scene.paint.Color.RED;

public class CharacterManagementController extends ScreenController {
    public CharacterManagementController(ScreenNavigator navigator, GameState gameState){
        super(navigator, gameState);
        characterManagementService = new CharacterManagementService(gameState);

    }
    @FXML private Button mainAdventurer1, mainAdventurer2, mainAdventurer3, mainAdventurer4, mainAdventurer5;

    @FXML private Button reserveAdventurer1, reserveAdventurer2, reserveAdventurer3, reserveAdventurer4, reserveAdventurer5;

    @FXML private Button item1, item2, item3, item4, item5;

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

    //Item Section:
    @FXML private Label chosenItemName;
    @FXML private Label chosenItemValue;
    @FXML private Label chosenItemEffect;
    @FXML private Button sellItemButton;

    private List<Button> adventurerMainNames, adventurerReserveNames, itemNames;
    private int adventurerIndex = -1;
    private int itemIndex = -1;
    private boolean isMainPartySelected = false;
    private boolean swapMode = false;

    private final CharacterManagementService characterManagementService;


    public void initialize() {
        goldAmount.setText(" " + gameState.getGold());
        adventurerMainNames = List.of(mainAdventurer1, mainAdventurer2, mainAdventurer3, mainAdventurer4, mainAdventurer5);
        adventurerReserveNames = List.of(reserveAdventurer1, reserveAdventurer2, reserveAdventurer3, reserveAdventurer4, reserveAdventurer5);
        itemNames = List.of(item1, item2, item3, item4, item5);

        //pretty lazy way of doing it, probably better ways, slight delay when opening menu due to all the loops
        adventurerMainNames.forEach(button -> {
            button.setText("Empty");
            button.setDisable(true);
        });
        adventurerReserveNames.forEach(button -> {
            button.setText("Empty");
            button.setDisable(true);
        });
        itemNames.forEach(button -> {
            button.setText("Empty");
            button.setDisable(true);
        });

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

    private void displayMainAdventurer(int index) {
        adventurerIndex = index;
        isMainPartySelected = true;
        Adventurer adventurer = gameState.getActiveParty().get(index);
        displayAdventurer(adventurer);
    }

    private void displayReserveAdventurer(int index) {
        adventurerIndex = index;
        isMainPartySelected = false;
        Adventurer adventurer = gameState.getReserveParty().get(index);
        displayAdventurer(adventurer);
    }

    private void displayAdventurer(Adventurer adventurer) {
        currentAdventurerName.setText(adventurer.getName());
        currentAdventurerStamina.setText(adventurer.getStamina() + "");
        currentAdventurerPerception.setText(adventurer.getPerception() + "");
        currentAdventurerPay.setText(adventurer.getPay() + "");
        retireAdventurerButton.setDisable(false);
        swapAdventurerButton.setDisable(false);
        equipButton.setDisable(false);
    }

    private void displayItem(int index) {
        itemIndex = index;
        Item item = gameState.getItemStorage().get(index);
        chosenItemName.setText(item.getName());
        chosenItemValue.setText(item.getCost() + "");
        chosenItemEffect.setText(item.getDescription());
        sellItemButton.setDisable(false);
        sellItemButton.setOnAction(event -> sellItem(item));
    }

    private void sellItem(Item item) {
        characterManagementService.sellItem(item);
        clearItemDisplay();
        initialize();
        status.setText("Item sold!");
        status.setTextFill(BLACK);
    }

    private void performSwap(int targetIndex) {
        swapMode = false;
        characterManagementService.swapAdventurer(adventurerIndex, isMainPartySelected, targetIndex);
        adventurerIndex = -1;
        isMainPartySelected = false;
        clearAdventurerDisplay();
        initialize();
        status.setText("Adventurer swapped!");
        status.setTextFill(BLACK);
    }

    private void clearAdventurerDisplay() {
        currentAdventurerName.setText("Select Adventurer");
        currentAdventurerStamina.setText("");
        currentAdventurerPerception.setText("");
        currentAdventurerPay.setText("");
        retireAdventurerButton.setDisable(true);
        swapAdventurerButton.setDisable(true);
        equipButton.setDisable(true);
    }

    private void clearItemDisplay() {
        chosenItemName.setText("");
        chosenItemValue.setText("");
        chosenItemEffect.setText("");
        sellItemButton.setDisable(true);
    }


    @FXML
    private void onBackButtonClicked(){
        if (!characterManagementService.isActivePartyEmpty()) {
            navigator.launchScreen(new HallController(navigator, gameState));
        } else {
            status.setText("You must have an active party member!");
            status.setTextFill(RED);
        }
    }

    @FXML
    private void onRetireClicked() {
        if (isMainPartySelected && characterManagementService.isActivePartyLessThanEqualOne()) {
            status.setText("You must have one active party member!");
            status.setTextFill(RED);
            return;
        }
        characterManagementService.retireAdventurer(adventurerIndex, isMainPartySelected);
        retireAdventurerButton.setDisable(true);
        clearAdventurerDisplay();
        initialize();
        status.setText("Adventurer Retired!");
        status.setTextFill(BLACK);
    }

    @FXML
    private void onSwapClicked() {
        swapMode = true;
        if (isMainPartySelected) {
            adventurerReserveNames.forEach(button -> button.setDisable(false));
            adventurerMainNames.forEach(button -> button.setDisable(true));
        } else {
            adventurerMainNames.forEach(button -> button.setDisable(false));
            adventurerReserveNames.forEach(button -> button.setDisable(true));
        }
    }

    @FXML
    private void onEquipClicked() {
        if (itemIndex != -1) {
            characterManagementService.equipItem(adventurerIndex, itemIndex, isMainPartySelected);
            itemIndex = -1;
            adventurerIndex = -1;
            clearItemDisplay();
            clearAdventurerDisplay();
            initialize();
            status.setText("Item equipped!");
            status.setTextFill(BLACK);
        } else {
            status.setText("No item selected!");
            status.setTextFill(RED);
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
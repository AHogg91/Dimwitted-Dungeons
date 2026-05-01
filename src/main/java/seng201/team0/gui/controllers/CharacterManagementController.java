package seng201.team0.gui.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import seng201.team0.gui.ScreenController;
import seng201.team0.gui.ScreenNavigator;
import seng201.team0.models.Adventurer;
import seng201.team0.models.GameState;
import seng201.team0.services.CharacterManagementService;

import java.util.List;

public class CharacterManagementController extends ScreenController {
    public CharacterManagementController(ScreenNavigator navigator, GameState gameState){
        super(navigator, gameState);
        characterManagementService = new CharacterManagementService(gameState);

    }
    @FXML private Button mainAdventurer1, mainAdventurer2, mainAdventurer3, mainAdventurer4, mainAdventurer5;

    @FXML private Button reserveAdventurer1, reserveAdventurer2, reserveAdventurer3, reserveAdventurer4, reserveAdventurer5;

    @FXML private Label currentReserveAmount;
    @FXML private Label goldAmount;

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

    private List<Button> adventurerMainNames, adventurerReserveNames;
    private int adventurerIndex = -1;
    private boolean isMainPartySelected = false;
    private boolean swapMode = false;

    private final CharacterManagementService characterManagementService;


    public void initialize() {
        goldAmount.setText(" " + gameState.getGold());
        adventurerMainNames = List.of(mainAdventurer1, mainAdventurer2, mainAdventurer3, mainAdventurer4, mainAdventurer5);
        adventurerReserveNames = List.of(reserveAdventurer1, reserveAdventurer2, reserveAdventurer3, reserveAdventurer4, reserveAdventurer5);

        //pretty lazy way of doing it, probably better ways, slight delay when opening menu due to all the loops
        adventurerMainNames.forEach(button -> {
            button.setText("Empty");
            button.setDisable(true);
        });
        adventurerReserveNames.forEach(button -> {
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
    }

    private void displayMainAdventurer(int index) {
        adventurerIndex = index;
        isMainPartySelected = true;
        Adventurer adventurer = gameState.getActiveParty().get(index);
        currentAdventurerName.setText(adventurer.getName());
        currentAdventurerStamina.setText(adventurer.getStamina() + "");
        currentAdventurerPerception.setText(adventurer.getPerception() + "");
        currentAdventurerPay.setText(adventurer.getPay() + "");
        retireAdventurerButton.setDisable(false);
        swapAdventurerButton.setDisable(false);
    }

    private void displayReserveAdventurer(int index) {
        adventurerIndex = index;
        isMainPartySelected = false;
        Adventurer adventurer = gameState.getReserveParty().get(index);
        currentAdventurerName.setText(adventurer.getName());
        currentAdventurerStamina.setText(adventurer.getStamina() + "");
        currentAdventurerPerception.setText(adventurer.getPerception() + "");
        currentAdventurerPay.setText(adventurer.getPay() + "");
        retireAdventurerButton.setDisable(false);
        swapAdventurerButton.setDisable(false);
    }

    private void performSwap(int targetIndex) {
        swapMode = false;
        characterManagementService.swapAdventurer(adventurerIndex, isMainPartySelected, targetIndex);
        adventurerIndex = -1;
        isMainPartySelected = false;
        clearAdventurerDisplay();
        initialize();
    }

    private void clearAdventurerDisplay() {
        currentAdventurerName.setText("Select Adventurer");
        currentAdventurerStamina.setText("");
        currentAdventurerPerception.setText("");
        currentAdventurerPay.setText("");
        retireAdventurerButton.setDisable(true);
        swapAdventurerButton.setDisable(true);
    }


    @FXML
    private void onBackButtonClicked(){
        navigator.launchScreen(new HallController(navigator, gameState));
        //will need to implement some 'unloading' of all given variables
    }

    @FXML
    private void onRetireClicked() {
        characterManagementService.retireAdventurer(adventurerIndex, isMainPartySelected);
        retireAdventurerButton.setDisable(true);
        clearAdventurerDisplay();
        initialize();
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

    @Override
    protected String getFxmlFile() {
        return "/fxml/characterManagement2.fxml";
    }

    @Override
    protected String getTitle() {
        return gameState.getGuildName() + " Adventurers";
    }
}
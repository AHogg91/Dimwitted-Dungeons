package seng201.team0.gui.controllers;


import javafx.scene.image.Image;
import javafx.scene.layout.*;
import seng201.team0.gui.ScreenController;
import seng201.team0.gui.ScreenNavigator;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import seng201.team0.models.GameState;
import seng201.team0.models.expeditionModels.ExpeditionType;

import java.awt.event.ActionEvent;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static java.util.Arrays.asList;

public class HallController extends ScreenController {
    public HallController(ScreenNavigator navigator, GameState gameState){
        super(navigator, gameState);
    }
    @FXML private Label expedition1Name;
    @FXML private Label expedition2Name;
    @FXML private Label expedition3Name;
    @FXML private Button expedition1Button;
    @FXML private Button expedition2Button;
    @FXML private Button expedition3Button;

    @FXML private Button toShopButton;
    @FXML private Button toCharacterManagement;
    @FXML private Button toNextExpedition;
    @FXML private Button backButton;

    @FXML private Label expeditionsFinished;
    @FXML private Label totalExpeditions;
    @FXML private Label goldAmount;

    /**
     * Loads all nescessary values to start the page anew,
     * sets functionality and design for expedition options
     * <a href="https://stackoverflow.com/questions/2269803/how-to-get-all-enum-values-in-java">...</a>
     * we use collections.shuffle() as a method to avoid generating multiple random numbers, when that could give duplicates
     * */
    public void initialize() {
        List<Label> labelList = asList(expedition1Name,expedition2Name,expedition3Name);
        List<Button> buttonList = asList(expedition1Button,expedition2Button,expedition3Button);
        List<ExpeditionType> typeEnums = asList(ExpeditionType.class.getEnumConstants());
        Collections.shuffle(typeEnums);
        //List<ExpeditionType> expeditionTypes = asList(ExpeditionType.class.getEnumConstants());
        // typeEnums = Collections.shuffle(expeditionTypes);
        for (int i = 0; i<3; i++){
            ExpeditionType randomType = typeEnums.get(i);
            labelList.get(i).setText(randomType.getName());
            InputStream stream = getClass().getResourceAsStream("/images/"+randomType.getPath());
            if (stream == null) {  //I intended to use inputStream later so it would work as jar, couldn't figure it out without it lol ;(
                throw new RuntimeException("Couldn't find image at " + randomType.getPath());
            }
            Image img = new Image(stream); //this is a really bad and messy way to do it, I'm aware.
            BackgroundImage bImg = new BackgroundImage(img, BackgroundRepeat.NO_REPEAT, //litterally just mumbling around here
                    BackgroundRepeat.NO_REPEAT, BackgroundPosition.CENTER, new BackgroundSize(100,100,true,true,true,true));
            Background bg = new Background(bImg);    //docs for background size https://docs.oracle.com/javase//9/docs/api/javafx/scene/layout/BackgroundSize.html
            buttonList.get(i).setBackground(bg);
        }
        expeditionsFinished.setText(gameState.getCompletedExpeditions() + "");
        totalExpeditions.setText(gameState.getExpeditionsAmount() + "");
        goldAmount.setText("Gold: " + gameState.getGold());
    }

    @FXML
    private void onToCharacterManagementClicked(){
        navigator.launchScreen(new CharacterManagementController(navigator, gameState));
    }

    @FXML
    private void onNextExpeditionClicked() {
        //need to
        gameState.resetGuildHall();
        navigator.launchScreen(new ExpeditionController(navigator,gameState));
    }
    @FXML
    private void onToShopButtonClicked(){
        navigator.launchScreen(new GuildHallController(navigator, gameState));
    }
    @FXML
    private void onBackButtonClicked(){
        navigator.launchScreen(new SetupController(navigator, gameState));
    }

    @Override
    protected String getFxmlFile() {
        return "/fxml/hallmenu.fxml";
    }

    @Override
    protected String getTitle() {
        return gameState.getGuildName() + " Guild Menu";
    }
}

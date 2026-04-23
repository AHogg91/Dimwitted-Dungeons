package seng201.team0.gui.controllers;

import javafx.fxml.FXML;
import javafx.scene.layout.VBox;
import seng201.team0.gui.ScreenController;
import seng201.team0.gui.ScreenNavigator;
import seng201.team0.models.Expedition;
import seng201.team0.models.GameState;

import java.awt.*;
import java.lang.classfile.Label;

public class ExpeditionController extends ScreenController{
    private Expedition testExpedition; //in future will have expedition be randomly picked from list
    public ExpeditionController(ScreenNavigator navigator, GameState gameState){
        super(navigator, gameState);

    }

    @FXML private Label expeditionsFinished;
    @FXML private Label totalExpeditions;
    @FXML private Label expeditionDescription;
    @FXML private Label goldAmount;

    @FXML private VBox optionsContainer; //I'm not sure how we're going to do "dynamic" buttons (2-4)
    @FXML private Button expeditionOption1;
    @FXML private Button expeditionOption2;
    @FXML private Button expeditionOption3;
    @FXML private Button expeditionOption4;

    @FXML private Button makeExpeditionChoice;

    @Override
    protected String getFxmlFile() {
        return "expeditionScreen.fxml";
    }
    @Override
    protected String getTitle() {
        return "Expedition-ing it!";
    }
}

package seng201.team0.gui.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label; //Errors when I used the alternative versions for buttons/Labels
import javafx.scene.layout.VBox;
import seng201.team0.gui.ScreenController;
import seng201.team0.gui.ScreenNavigator;
import seng201.team0.models.Expedition;
import seng201.team0.models.ExpeditionOption;
import seng201.team0.models.GameState;




import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ExpeditionController extends ScreenController{
    private Expedition testExpedition; //in future will have expedition be randomly picked from list
    private List<ExpeditionOption> options;
    private ExpeditionOption chosenOption;
    public ExpeditionController(ScreenNavigator navigator, GameState gameState){
        super(navigator, gameState);
        this.chosenOption = null;
        this.testExpedition=new Expedition("You walk into ENGCore, where do you go?",
                Arrays.asList(
                        new ExpeditionOption("Mechanical", gameState, true, "Stamina",
                                "You accurately differentiate a ball bearing to a fidget spinner",
                                "You fall down a flight of stairs", 50),

                        new ExpeditionOption("Electrical", gameState, true, "Stamina",
                                "You successfully rewire the system and gain respect",
                                "You short-circuit everything and look like an idiot", 50),

                        new ExpeditionOption("Civil", gameState, true, "Stamina",
                                "Your structure holds perfectly under pressure",
                                "Your structure collapses embarrassingly", 50),

                        new ExpeditionOption("Software", gameState, true, "Stamina",
                                "Your code runs flawlessly on the first try",
                                "Your code crashes immediately in front of everyone", 50)
                ));
        this.options = testExpedition.getExpeditionOptions();
        System.out.println(options);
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

    public void initialize() {
        List <javafx.scene.control.Button> buttons = Arrays.asList(expeditionOption1,expeditionOption2,expeditionOption3,expeditionOption4);
        expeditionDescription.setText(testExpedition.getExpeditionMessage());
        for (int i = 0;i<options.size();i++){
            buttons.get(i).setText(options.get(i).getName());
        } //I understand how to limit the amount of buttons appearing, but not how to stop their 'actions' from being implemented

    }
    @FXML
    public void onOption1Clicked(){
        this.chosenOption=options.get(0);
    }
    @FXML
    public void onOption2Clicked(){
        this.chosenOption=options.get(1);
    }
    @FXML
    public void onOption3Clicked(){
        this.chosenOption=options.get(2);
    }
    @FXML
    public void onOption4Clicked(){
        this.chosenOption=options.get(3);
    }
    @FXML
    public void onMakeExpeditionChoiceClicked(){
        //this.chosenOption.attemptOption(gameState);
        System.out.println(this.chosenOption.getName());
    }

    @Override
    protected String getFxmlFile() {
        return "/fxml/expeditionScreen.fxml";
    }
    @Override
    protected String getTitle() {
        return "Expedition-ing it!";
    }
}

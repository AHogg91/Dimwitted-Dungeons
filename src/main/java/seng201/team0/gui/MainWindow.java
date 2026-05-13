package seng201.team0.gui;

import javafx.application.Application;
import javafx.stage.Stage;
import seng201.team0.gui.controllers.SetupController;
import seng201.team0.models.GameState;

import java.io.IOException;

/**
 * Class starts the javaFX application window and gameState/Screen navigator
 * @author seng201 teaching team
 */
public class MainWindow extends Application {

    /**
     * Opens the gui with the fxml content specified in resources/fxml/SetUp.fxml
     * Also creates new gameState and Screen navigator for use across the whole application.
     * @param primaryStage The current fxml stage, handled by javaFX Application class
     * @throws IOException if there is an issue loading fxml file
     */
    @Override
    public void start(Stage primaryStage) throws IOException {
        GameState gameState = new GameState();
        ScreenNavigator navigator = new ScreenNavigator(primaryStage);
        navigator.launchScreen(new SetupController(navigator, gameState));
    }
    /**
     * Launches the FXML application, this must be called from another class (in this cass App.java) otherwise JavaFX
     * errors out and does not run
     * @param args command line arguments
     */
    public static void launchWrapper(String [] args) {
        launch(args);
    }

}

package seng201.team0.gui;

import javafx.application.Application;
import javafx.stage.Stage;
import seng201.team0.gui.controllers.SetupController;
import seng201.team0.models.GameState;

import java.io.IOException;

/**
 * Class starts the javaFX application window
 * @author seng201 teaching team
 */
public class MainWindow extends Application {

    /**
     * Opens the gui with the fxml content specified in resources/fxml/main.fxml
     * @param primaryStage The current fxml stage, handled by javaFX Application class
     * @throws IOException if there is an issue loading fxml file
     */
    // Cause we want ScreenNavigator to take over as the manager, we can define this as the start point,
    // CHATGPT has reccomended using one singular screenNavigator instance to prevent the stage from being 'rebooted'
    // ScreenNavigator intiially defines a new stage (base on which we load our fxml panes), so this is fair
    @Override
    public void start(Stage primaryStage) throws IOException {
        GameState gameState = new GameState();
        ScreenNavigator navigator = new ScreenNavigator(primaryStage);
        navigator.launchScreen(new SetupController(navigator, gameState));
        //To initally launch a different start stage, must change file and controller
        /*                                                //We cannot JUST change this to load another page
        FXMLLoader baseLoader = new FXMLLoader(getClass().getResource("/fxml/setup.fxml"));
        Parent root = baseLoader.load();

        SetupController baseController = baseLoader.getController(); //Controller here
        //baseController.init(primaryStage);                         //Currently Setup doesn't have init (no fxml funct)

        primaryStage.setTitle("SENG201 Example App");
        Scene scene = new Scene(root, 600, 400);
        primaryStage.setScene(scene);
        primaryStage.show();
    }*/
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

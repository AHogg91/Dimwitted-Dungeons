package seng201.team0.gui;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import java.io.IOException;

/**
 * Class that handles navigation between various {@link ScreenController}s. This navigator
 * uses a {@link BorderPane} layout for the root pane. A launched screen is placed in the
 * center area of the border pane, replacing the previous screen if any.
 *
 * initial @author seng201 teaching team
 * Work continued on 13/04/26 by jonat and ahq
 */
public class ScreenNavigator {
    //ScreenNavigator defines a new Instance of a stage, ergo, all controllers should be using the same instance
    //to prevent 'rebooting'
    private final Stage stage;

    private final BorderPane rootPane;

    /**
     * Creates a ScreenNavigator with the given stage.
     *
     * @param stage The JavaFX stage
     */
    public ScreenNavigator(Stage stage) {
        this.stage = stage;

        // Use a border pane as the root component to allow children to be resizable.
        // If we DON'T want it to be resizeable, using an AnchorPane should kill it
        rootPane = new BorderPane();
        rootPane.setPrefHeight(400);
        rootPane.setPrefWidth(600);
        stage.setScene(new Scene(rootPane));
        stage.show();
    }
    /**
        PREVIOUS FUNCTIONS FROM TUTORIAL TWO, we can definitely create a generic 'loadScene' 
         * Launches the setup screen.
         *
         * @param rocketManager The rocket manager used by the setup screen controller

        public void launchSetupScreen(RocketManager rocketManager) {
            ScreenController controller = new SetupScreenController(rocketManager);
            launchScreen(controller);
        }


         * Launches the main screen.
         *
         * @param rocketManager The rocket manager used by the main screen controller

        public void launchMainScreen(RocketManager rocketManager) {
            ScreenController controller = new MainScreenController(rocketManager);
            launchScreen(controller);
        }
    */
    /**
     * Replaces the root border pane's center component with the screen defined by the given
     * {@link ScreenController}.
     *
     * @param controller The JavaFX screen controller for the screen to be launched
     */
    public void launchScreen(ScreenController controller) { //Has to be public to be accessed by Controllers
        try {
            FXMLLoader setupLoader = new FXMLLoader(getClass().getResource(controller.getFxmlFile()));
            //System.out.println(controller.getFxmlFile());
            // Set a controller factory that returns the given ScreenController.
            // This allows us to have screen controllers that take argument(s) in their constructor.
            // - Will need to discuss in further depth what this means, as having 'unknown' code is probably not great

            //setupLoader.setControllerFactory(param -> controller);
            setupLoader.setController(controller);
            Parent setupParent  = setupLoader.load();
            rootPane.setCenter(setupParent);
            stage.setTitle(controller.getTitle());
            stage.setResizable(false); //Locks Screen Size
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}


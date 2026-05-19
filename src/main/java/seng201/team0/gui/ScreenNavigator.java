package seng201.team0.gui;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Objects;

/**
 * Class that handles navigation between various {@link ScreenController}s. This navigator
 * uses a {@link BorderPane} layout for the root pane. A launched screen is placed in the
 * center area of the border pane, replacing the previous screen if any.
 *
 * initial @author seng201 teaching team, danita sun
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

        rootPane = new BorderPane();
        rootPane.setPrefHeight(400);
        rootPane.setPrefWidth(600);
        stage.setScene(new Scene(rootPane));
        stage.show();
    }

    /**
     * Replaces the root border pane's center component with the screen defined by the given
     * {@link ScreenController}.
     *
     * @param controller The JavaFX screen controller for the screen to be launched
     * Taken from Tutorial 2;
     */
    public void launchScreen(ScreenController controller) { //Has to be public to be accessed by Controllers
        try {
            FXMLLoader setupLoader = new FXMLLoader(getClass().getResource(controller.getFxmlFile()));

            setupLoader.setControllerFactory(param -> controller);
            setupLoader.setController(controller);
            Parent setupParent  = setupLoader.load();
            rootPane.setCenter(setupParent);
            stage.setTitle(controller.getTitle());
            stage.setResizable(false); //Locks Screen Size
            stage.getIcons().add(new Image(Objects.requireNonNull(ScreenNavigator.class.getResourceAsStream("/images/dimwitteddungeonsicon.png"))));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}


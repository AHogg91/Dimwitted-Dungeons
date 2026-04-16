package seng201.team0.gui.controllers;

import seng201.team0.gui.ScreenController;
import seng201.team0.gui.ScreenNavigator;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class GuildHallController extends ScreenController {
    public GuildHallController(ScreenNavigator navigator){
        super(navigator);
    }
    @Override
    protected String getFxmlFile() {
        return "/fxml/guild_hall.fxml";
    }

    @Override
    protected String getTitle() {
        return "What'll get ya through the next one?";
    }
}

package seng201.team0.services.expeditionServices;

import seng201.team0.models.GameState;
import seng201.team0.models.expeditionModels.Expedition;

import java.util.ArrayList;

public class ExpeditionStorage {
    static ArrayList<Expedition> allExpeditions;
    public void setAllExpeditions(ArrayList<Expedition> expeditions){
        this.allExpeditions = expeditions;
    }
    public static ArrayList<Expedition> getAllExpeditions(GameState gameState) {
        if (allExpeditions == null) {
            ExpeditionCreator creator = new ExpeditionCreator();
            allExpeditions = creator.createExpeditions(gameState);
        }
        return allExpeditions;
    }
}

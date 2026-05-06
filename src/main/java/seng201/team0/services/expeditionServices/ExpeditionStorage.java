package seng201.team0.services.expeditionServices;

import seng201.team0.models.GameState;
import seng201.team0.models.expeditionModels.Expedition;
import seng201.team0.models.expeditionModels.ExpeditionSequence;

import java.util.ArrayList;

public class ExpeditionStorage {
    static ArrayList<ExpeditionSequence> allExpeditions;
    public void setAllExpeditions(ArrayList<ExpeditionSequence> expeditions){
        this.allExpeditions = expeditions;
    }
    public static ArrayList<ExpeditionSequence> getAllExpeditions(GameState gameState) {
        if (allExpeditions == null) {
            ExpeditionCreator creator = new ExpeditionCreator();
            allExpeditions = creator.createExpeditions(gameState);
        }
        return allExpeditions;
    }
}

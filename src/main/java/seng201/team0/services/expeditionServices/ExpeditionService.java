package seng201.team0.services.expeditionServices;

import seng201.team0.models.GameState;
import seng201.team0.models.expeditionModels.Expedition;

import java.util.ArrayList;
import java.util.Random;

public class ExpeditionService {
    private GameState gameState;
    private static ArrayList<Expedition> allExpeditions;// = ExpeditionStorage.getAllExpeditions();

    public ExpeditionService(GameState gameState){
        this.gameState=gameState;
        this.allExpeditions = ExpeditionStorage.getAllExpeditions(gameState);
    }
    public Expedition getFirstExpedition(){
        if (allExpeditions == null || allExpeditions.isEmpty()) {
            throw new IndexOutOfBoundsException("No expeditions available to retrieve.");
        }
        return allExpeditions.getFirst();
    }
    public Expedition getRandomExpedition(){
        if (allExpeditions == null || allExpeditions.isEmpty()) {
            throw new IndexOutOfBoundsException("No expeditions available to retrieve.");
        }
        Random rng = new Random();
        int expIndex = rng.nextInt(allExpeditions.size());
        return  allExpeditions.remove(expIndex); //like pop, returns
    }

}

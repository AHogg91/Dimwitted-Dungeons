package seng201.team0.services.expeditionServices;

import seng201.team0.models.GameState;
import seng201.team0.models.expeditionModels.Expedition;
import seng201.team0.models.expeditionModels.ExpeditionSequence;
import seng201.team0.models.expeditionModels.ExpeditionType;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class ExpeditionService {
    private GameState gameState;
    private static ArrayList<ExpeditionSequence> allExpeditions;// = ExpeditionStorage.getAllExpeditions();
    private ArrayList<ExpeditionSequence> filtered;

    public ExpeditionService(GameState gameState){
        this.gameState=gameState;
        this.allExpeditions = ExpeditionStorage.getAllExpeditions(gameState);
    } //just copied legit every method we already had, and now it gets a Sequence (multiple expeditions)
    public ExpeditionSequence getRandomSequence() {
        if (allExpeditions == null || allExpeditions.isEmpty()) {
            throw new IndexOutOfBoundsException("No sequences available to retrieve.");
        }

        Random rng = new Random();
        return allExpeditions.get(rng.nextInt(allExpeditions.size()));
    }


    public ExpeditionSequence getSequenceFromType(ExpeditionType type) {
        if (filtered == null){
            filtered = new ArrayList<>();
            for (ExpeditionSequence seq : allExpeditions) {
                if (seq.getExpeditionType() == type) {
                    filtered.add(seq);
                }
            }
        }
        if (filtered.isEmpty()) {
            throw new IllegalStateException("No sequences for type: " + type);
        }
        Random rng = new Random();
        ExpeditionSequence tempExp = filtered.get(rng.nextInt(filtered.size()));
        filtered.remove(tempExp);
        return tempExp;//tempExp; //Reintegrated no duplicates for SAME expedition
    }






    /*public Expedition getFirstExpedition(){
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
    public Expedition getExpeditionFromType(ExpeditionType type){
        System.out.println(type); //correct
        if (allExpeditions == null || allExpeditions.isEmpty()) {
            throw new IndexOutOfBoundsException("No expeditions available to retrieve.");
        }
        ArrayList<Expedition> expeditionByType = new ArrayList<>();
        for (Expedition e : allExpeditions){
            if (e.getExpeditionType() == type){
                expeditionByType.add(e);
            }
        }
        if (expeditionByType.isEmpty()) {
            throw new IllegalStateException("No expeditions found for type: " + type);
        }
        Random rng = new Random();
        int expIndex = rng.nextInt(expeditionByType.size());
        Expedition tempExp = expeditionByType.get(expIndex);
        allExpeditions.remove(tempExp);
        return  tempExp; //bug was here, at the very very bottom >:(
    }*/

}

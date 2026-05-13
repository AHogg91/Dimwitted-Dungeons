package seng201.team0.services.expeditionServices;

import seng201.team0.models.GameState;
import seng201.team0.models.expeditionModels.Expedition;
import seng201.team0.models.expeditionModels.ExpeditionSequence;
import seng201.team0.models.expeditionModels.ExpeditionType;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * ExpeditionService is the general selector for {@link ExpeditionSequence}s, it handles
 * consistent selection of expeditionSequences via their type, and consistent static storage for those loaded.
 * The initial loading and storage is handled by ExpeditionCreator, and Expedition Storage.
 */
public class ExpeditionService {
    /**Static list of every expeditionSequence*/
    private static ArrayList<ExpeditionSequence> allExpeditions;
    /**The list of ExpeditionSequences with the given TYPE we want */
    private ArrayList<ExpeditionSequence> filtered;
    /**
     * Constructor for expedition service.
     * In the case the sequences haven't been loaded, creates them from the JSON, which requires the same instance of
     * GameState we run on to load to our expeditionChecks/Changes.
     * @param gameState is needed here, to convolutedly pass to storage.
     */
    public ExpeditionService(GameState gameState){
        allExpeditions = ExpeditionStorage.getAllExpeditions(gameState);
    }

    /**
     * Getter for all expedition sequences
     * @return allExpeditions, for testing.
     */
    public static ArrayList<ExpeditionSequence> getAllExpeditions() {
        return allExpeditions;
    }

    /**
     * Getter for a filtered array list of expedition sequences.
     * @return filtered arraylist, for testing.
     */
    public ArrayList<ExpeditionSequence> getFiltered() {
        return filtered;
    }

    /**
     * Gets a single expedition sequence from our totality randomly
     * @return a single ExpeditionSequence from our totality,
     * handles case if there are No Sequences available in the JSON file
     */
    public ExpeditionSequence getRandomSequence() {
        if (allExpeditions == null || allExpeditions.isEmpty()) {
            throw new IndexOutOfBoundsException("No sequences available to retrieve.");}
        Random rng = new Random();
        return allExpeditions.get(rng.nextInt(allExpeditions.size()));}

    /**
     * Checks if we've already filtered our list for our type, if not, does. If has, checks it's not empty,
     * and returns/pops a sequence of that type. ExpeditionService is instantiated once per Controller cycle,
     * this means multiple Sequences can happen, so this is intended to prevent duplicates.
     * Notice it does not delete from the permanent static expeditions Storage, rather the locally defined 'filtered'.
     * @param type, the ExpeditionType we wish for a Sequence of
     * @return said Sequence, should be of ExpeditionType type.
     */
    public ExpeditionSequence getSequenceFromType(ExpeditionType type) {
        if (filtered == null){
            filtered = new ArrayList<>();
            for (ExpeditionSequence seq : allExpeditions) {
                if (seq.getExpeditionType() == type) {
                    filtered.add(seq);}}}

        if (filtered.isEmpty()) {
            throw new IllegalStateException("No sequences for type: " + type);}

        Random rng = new Random();
        ExpeditionSequence tempExp = filtered.get(rng.nextInt(filtered.size()));
        filtered.remove(tempExp);
        return tempExp;//tempExp; //Reintegrated no duplicates for SAME mission
    }
}

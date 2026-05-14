package seng201.team0.services.expeditionServices;

import seng201.team0.models.GameState;
import seng201.team0.models.expeditionModels.Expedition;
import seng201.team0.models.expeditionModels.ExpeditionSequence;

import java.util.ArrayList;

/**
 * The main Storage for our ExpeditionSequences, if they haven't been loaded, gets {@link ExpeditionCreator} to.
 * Remains a static storage so that every instance called in ExpeditionService doesn't require a re-load from JSON.
 * We've ascertained that using this static context is viable, as it will be unchanging after load.
 *
 */
public class ExpeditionStorage {
    static ArrayList<ExpeditionSequence> allExpeditions; /**The static list of Sequences*/
    /**
     * Getter for the static expedition sequences which is the list of every sequence loaded from json
     * @param gameState, needs to be passed down to Creator if Sequeunces aren't loaded, used to properly
     *                   construct all ExpeditionChecks/Changes
     * @return the static expeditionSequences, the list of every Sequence loaded from JSON
     */
    public static ArrayList<ExpeditionSequence> getAllExpeditions(GameState gameState) {
        if (allExpeditions == null) {
            ExpeditionCreator creator = new ExpeditionCreator();
            allExpeditions = creator.createExpeditions(gameState);
        }
        return allExpeditions;
    }
}

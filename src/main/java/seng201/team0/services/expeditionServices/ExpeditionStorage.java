package seng201.team0.services.expeditionServices;

import seng201.team0.models.GameState;
import seng201.team0.models.expeditionModels.ExpeditionSequence;

import java.util.ArrayList;
import java.util.List;

/**
 * The main Storage for our ExpeditionSequences, if they haven't been loaded, gets {@link ExpeditionCreator} to.
 * Remains a static storage so that every instance called in ExpeditionService doesn't require a re-load from JSON.
 * We've ascertained that using this static context is viable, as it will be unchanging after load.
 *
 */
public class ExpeditionStorage {
    /**The static list of Sequences*/
    private static List<ExpeditionSequence> allExpeditions;
    /**
     * Getter for the static expedition sequences which is the list of every sequence loaded from JSON
     * If the list is not loaded, gets it from {@link ExpeditionCreator}
     * @param gameState, needs to be passed down to Creator if Sequences aren't loaded, used to properly
     * construct all ExpeditionChecks/Changes
     * @return the static expeditionSequences, the list of every Sequence loaded from JSON
     *
     */
    public List<ExpeditionSequence> getAllExpeditions(GameState gameState) {
        if (allExpeditions == null) {
            ExpeditionCreator creator = new ExpeditionCreator(gameState);
            allExpeditions = creator.createExpeditions();
        }
        return allExpeditions;
    }
}

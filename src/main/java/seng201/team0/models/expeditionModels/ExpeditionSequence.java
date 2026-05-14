package seng201.team0.models.expeditionModels;

import java.util.List;

/**
 * The ExpeditionSequence is a layer of abstraction above the Expedition, it is merely a container which holds multiple.
 * The ExpeditionSequence is what is iterated through in our {@link seng201.team0.gui.controllers.ExpeditionController},
 * with one Expedition in the sequence being displayed at a time.
 */
public class ExpeditionSequence {
    private ExpeditionType expeditionType; /** Clarifies which expeditionType this sequence belongs to */
    private List<Expedition> expeditions; /** A list of expeditions, garnered from the JSON file, so they aren't random*/
    /**
     * @param type, defined in the JSON file
     * @param expeditions, a list of expeditions
     * Besides during tests, ExpeditionSequences are only created in ExpeditionCreator
     */
    public ExpeditionSequence(ExpeditionType type, List<Expedition> expeditions){
        this.expeditionType=type;
        this.expeditions=expeditions;
    }
    public ExpeditionType getExpeditionType(){return this.expeditionType;} /**needed to get concurrent usage of sequences of same type*/
    public List<Expedition> getExpeditions(){return this.expeditions;} /**Just a basic getter, we iterate through this in the controller*/
}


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
     * Constructor for expedition sequence
     * @param type Enum which is the expedition type
     * @param expeditions list of the expeditions, garnered from the JSON file
     */
    public ExpeditionSequence(ExpeditionType type, List<Expedition> expeditions){
        this.expeditionType=type;
        this.expeditions=expeditions;
    }

    /**
     * Getter for the expedition type
     * @return ExpeditionType which is an enum
     */
    public ExpeditionType getExpeditionType(){return this.expeditionType;}

    /**
     * Getter for the expedition list
     * @return List which contains the expeditions
     */
    public List<Expedition> getExpeditions(){return this.expeditions;}
}


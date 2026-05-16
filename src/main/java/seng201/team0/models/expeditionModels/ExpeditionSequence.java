package seng201.team0.models.expeditionModels;

import java.util.List;

/**
 * The ExpeditionSequence is a layer of abstraction above the Expedition, it is merely a container which holds multiple.
 * The ExpeditionSequence is what is iterated through in our {@link seng201.team0.gui.controllers.ExpeditionController},
 * with one Expedition in the sequence being displayed at a time.
 */
public class ExpeditionSequence {
    /** Clarifies which expeditionType this sequence belongs to */
    private final ExpeditionType expeditionType;
    /** A list of expeditions, garnered from the JSON file, so they aren't random */
    private final List<Expedition> expeditions;

    /**
     * Constructor for expedition sequences
     * @param type enum which is the expedition type
     * @param expeditions list of expeditions, garnered from the JSON file, so they aren't random
     */
    public ExpeditionSequence(ExpeditionType type, List<Expedition> expeditions){
        this.expeditionType=type;
        this.expeditions=expeditions;
    }

    /**
     * Getter for expedition type
     * @return enum which is the expedition type
     */
    public ExpeditionType getExpeditionType(){return this.expeditionType;}

    /**
     * Getter for expeditions
     * @return List of expeditions
     */
    public List<Expedition> getExpeditions(){return this.expeditions;}
}


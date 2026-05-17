package seng201.team0.models.expeditionModels;

import java.util.List;

/**
 * An Expedition is the item we display on our ExpeditionScreen.fxml, it consists of some text
 * that leads one into the narrative setting, and contains a list of options, these options contain their
 * own functionality and methods to determine both the checks, and changes applied to our party.
 */
public class Expedition {
    private final String expeditionMessage;
    private final List<ExpeditionOption> expeditionOptions;

    /**
     * Expedition constructor
     * @param expeditionMessage, the narrative text that explains the situation you're in
     * @param expeditionOptions, the list of options you have in this scenario
     */
    public Expedition(String expeditionMessage, List<ExpeditionOption> expeditionOptions){
        this.expeditionMessage =expeditionMessage;

        /**Realistically, these checks will never be called when loading from JSON, as it does its own check there.*/
        if (expeditionOptions.size()<3 || expeditionOptions.size()>5){
            throw new IllegalStateException("Only allow expeditionOptions 3<=opt<=5, currently "+expeditionOptions.size());
        }
        this.expeditionOptions=expeditionOptions;
    }

    /**
     * Getter for the expeditionMessage, the description
     * @return the expeditionMessage, the description
     */
    public String getExpeditionMessage() {
        return expeditionMessage;
    }
    /**
     * Getter for expedition options
     * @return the List of expeditionOptions
     */
    public List<ExpeditionOption> getExpeditionOptions() {
        return expeditionOptions;
    }
}

package seng201.team0.models.expeditionModels;

import java.util.List;

/**
 * An Expedition is the item we display on our expeditionScreen.fxml, it consists of some text
 * that leads one into the narrative setting, and contains a list of options, these options contain their
 * own functionality and methods to determine both the checks, and changes applied to our party.
 */
public class Expedition {
    private String expeditionMessage;
    private List<ExpeditionOption> expeditionOptions;
    public Expedition(String expeditionMessage, List<ExpeditionOption> expeditionOptions){
        this.expeditionMessage =expeditionMessage;
        this.expeditionOptions=expeditionOptions;
    }
    public String getExpeditionMessage() {
        return expeditionMessage;
    }
    public List<ExpeditionOption> getExpeditionOptions() {
        return expeditionOptions;
    }
}

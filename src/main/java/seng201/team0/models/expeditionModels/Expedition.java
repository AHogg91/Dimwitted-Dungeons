package seng201.team0.models.expeditionModels;

import seng201.team0.models.GameState;

import java.util.Arrays;
import java.util.List;

public class Expedition {
    private String expeditionMessage;
    private List<ExpeditionOption> expeditionOptions;
    private ExpeditionType expeditionType;
    public Expedition(String expeditionMessage, ExpeditionType type, List<ExpeditionOption> expeditionOptions){
        this.expeditionMessage =expeditionMessage;
        this.expeditionType=type;
        this.expeditionOptions=expeditionOptions;
    }

    public String getExpeditionMessage() {
        return expeditionMessage;
    }
    public List<ExpeditionOption> getExpeditionOptions() {
        return expeditionOptions;
    }
    public ExpeditionType getExpeditionType(){return expeditionType;}
}

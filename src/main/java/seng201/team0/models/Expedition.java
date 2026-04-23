package seng201.team0.models;

import java.util.List;

public class Expedition {
    private String expeditionMessage;
    private List<ExpeditionOption> expeditionOptions;
    public Expedition(String expeditionMessage, List<ExpeditionOption> expeditionOptions){

    }
    public String getExpeditionMessage() {
        return expeditionMessage;
    }
    public List<ExpeditionOption> getExpeditionOptions() {
        return expeditionOptions;
    }
}

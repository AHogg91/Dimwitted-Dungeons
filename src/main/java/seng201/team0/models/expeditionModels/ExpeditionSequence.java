package seng201.team0.models.expeditionModels;

import java.util.List;

public class ExpeditionSequence {
    private ExpeditionType expeditionType;
    private List<Expedition> expeditions;
    public ExpeditionSequence(ExpeditionType type, List<Expedition> expeditions){
        this.expeditionType=type;
        this.expeditions=expeditions;
    }
    public ExpeditionType getExpeditionType(){return this.expeditionType;}
    public List<Expedition> getExpeditions(){return this.expeditions;}
}


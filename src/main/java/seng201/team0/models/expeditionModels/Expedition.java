package seng201.team0.models.expeditionModels;

import seng201.team0.models.GameState;

import java.util.Arrays;
import java.util.List;

public class Expedition {
    private String expeditionMessage;
    private List<ExpeditionOption> expeditionOptions;
    public Expedition(String expeditionMessage, List<ExpeditionOption> expeditionOptions){
        this.expeditionMessage =expeditionMessage;
        this.expeditionOptions=expeditionOptions;
    }
    public Expedition(GameState gameState){
        this.expeditionMessage="You walk into ENGCore, where do you go?";
        this.expeditionOptions= Arrays.asList(
                        new ExpeditionOption("Mechanical", gameState, true, "Stamina",
                                "You accurately differentiate a ball bearing to a fidget spinner",
                                "You fall down a flight of stairs", 50),
                        new ExpeditionOption("Electrical", gameState, true, "Stamina",
                                "You successfully rewire the system and gain respect",
                                "You short-circuit everything and look like an idiot", 50),
                        new ExpeditionOption("Civil", gameState, true, "Stamina",
                                "Your structure holds perfectly under pressure",
                                "Your structure collapses embarrassingly", 50),
                        new ExpeditionOption("Software", gameState, true, "Stamina",
                                "Your code runs flawlessly on the first try",
                                "Your code crashes immediately in front of everyone", 50));
    }

    public String getExpeditionMessage() {
        return expeditionMessage;
    }
    public List<ExpeditionOption> getExpeditionOptions() {
        return expeditionOptions;
    }
}

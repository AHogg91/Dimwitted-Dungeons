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
    public Expedition(GameState gameState) {
        this.expeditionMessage = "As you wander through the deep forest, you come across a old stone bridge, you come face to face with a troll";
        this.expeditionOptions = Arrays.asList(
                new ExpeditionOption(
                        "Punch him in the nose",
                        "He runs off crying, dropping 200 gold",
                        "You all underestimate the troll's strength, he punches ALL of you in the nose",
                        new ExpeditionCheck(gameState, 20, 100, 0),
                        new ExpeditionChange(gameState, 0, 0, 200),
                        new ExpeditionChange(gameState, -2, -5, 0)),
                new ExpeditionOption(
                        "Try beat the troll at his own game, give him a riddle.",
                        "'Uhh yeah, I know that one, go ahead', the troll lets you pass",
                        "'What? That doesn't even make sense, take this!' *throws rock at you all*",
                        new ExpeditionCheck(gameState, 70, 0, 0),
                        new ExpeditionChange(gameState, 5, 0, 50),
                        new ExpeditionChange(gameState, -3, -3, 0)),
                new ExpeditionOption(
                        "Throw the troll some Gold",
                        "'Mhm cheers mate, what's this for?', you continue onwards...",
                        "'Not a lot there bro, I'mma just have a quick check in your knapsack real quick...'",
                        new ExpeditionCheck(gameState, 40, 0, 100),
                        new ExpeditionChange(gameState, 0, 5, -50),
                        new ExpeditionChange(gameState, -2, -6, -100)),
                new ExpeditionOption(
                        "Say hello to the troll and walk past",
                        "The troll is gobsmacked, and in shock, lets you pass",
                        "'WHAT?!' the troll lunges at *partymember* (currently first party member takes damage)",
                        new ExpeditionCheck(gameState, 60, 40, 0),
                        new ExpeditionChange(gameState, 4, 0, 0),
                        new ExpeditionChange(gameState, -1, -10, gameState.getActiveParty().get(0)))
        );

    }
    public String getExpeditionMessage() {
        return expeditionMessage;
    }
    public List<ExpeditionOption> getExpeditionOptions() {
        return expeditionOptions;
    }
}

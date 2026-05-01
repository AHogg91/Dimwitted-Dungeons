package seng201.team0.services;
import org.json.simple.JSONObject;
import org.json.simple.JSONArray;
import org.json.simple.parser.JSONParser;

import seng201.team0.models.GameState;
import seng201.team0.models.expeditionModels.Expedition;
import seng201.team0.models.expeditionModels.ExpeditionChange;
import seng201.team0.models.expeditionModels.ExpeditionCheck;
import seng201.team0.models.expeditionModels.ExpeditionOption;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class ExpeditionService {
    private GameState gameState;
    private ExpeditionCreator expeditionCreator;
    private ArrayList<Expedition> allExpeditions;
    public ExpeditionService(GameState gameState){
        this.gameState=gameState;
        this.expeditionCreator=new ExpeditionCreator();
        this.allExpeditions = expeditionCreator.createExpeditions(gameState);
    }

    public Expedition getFirstExpedition(){
        return allExpeditions.getFirst();
    }
    public Expedition getRandomExpedition(){
        Random rng = new Random();
        int expIndex = rng.nextInt(allExpeditions.size());
        return  allExpeditions.remove(expIndex); //like pop, returns
    }
    //Implement JSON or getter of expeditions from here

    /*this.expeditionOptions= Arrays.asList(  //Just keeping this here for noting formatting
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


this.testExpeditionMessage = "As you wander through the deep forest, you come across a old stone bridge, you come face to face with a troll";
        this.testExpeditionOptions = Arrays.asList(
                new ExpeditionOption(
                        "Punch him in the nose",
                        "He runs off crying, dropping 200 gold",
                        "You all underestimate the troll's strength, he punches ALL of you in the nose",
                        new ExpeditionCheck(gameState,20,75,0),
                        new ExpeditionChange(gameState,0,0,200),
                        new ExpeditionChange(gameState,-2,-5,0)),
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


     */

}

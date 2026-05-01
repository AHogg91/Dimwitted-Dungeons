package seng201.team0.services;
import org.json.simple.JSONObject;
import org.json.simple.JSONArray;
import org.json.simple.parser.JSONParser;
import seng201.team0.models.Adventurer;
import seng201.team0.models.GameState;
import seng201.team0.models.expeditionModels.Expedition;
import seng201.team0.models.expeditionModels.ExpeditionChange;
import seng201.team0.models.expeditionModels.ExpeditionCheck;
import seng201.team0.models.expeditionModels.ExpeditionOption;

import java.io.FileReader;
import java.io.Reader;
import org.json.simple.parser.ParseException;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;


//Our json file will be storing more than one
public class ExpeditionCreator {
    private JSONArray allJsonExpeditions;
    public void loadExpeditions() {
        JSONParser ourParser = new JSONParser();
        try (Reader reader = new FileReader("src/main/resources/expeditions.json")) {
            Object jsonObj = ourParser.parse(reader);
            this.allJsonExpeditions = (JSONArray) jsonObj;
            //doing all this error stuff here so I don't have to pass "throws" all the way up
        } catch (FileNotFoundException e) {
            throw new RuntimeException("cannot find expeditions.json", e);
        } catch (ParseException e) {
            throw new RuntimeException("parsing failed", e);
        } catch (IOException e) {
            throw new RuntimeException("IO error", e);
        }
    }

    public ExpeditionCreator(){
        loadExpeditions();
    }

    public ArrayList<Expedition> createExpeditions(GameState gameState) {
        ArrayList<Expedition> allExpeditions = new ArrayList<>();
        for (Object term : this.allJsonExpeditions) { //goes through each expedition
            JSONObject jsonExpedition = (JSONObject) term;
            String expeditionTitle = (String) jsonExpedition.get("message");
            JSONArray optionsJson = (JSONArray) jsonExpedition.get("options"); //still has stuff inside
            List<ExpeditionOption> options = new ArrayList<>();

            for (Object optTerm : optionsJson) { //goes through each expeditionOption (3-5 likely)

                JSONObject optionJson = (JSONObject) optTerm;

                String optionTitle = (String) optionJson.get("text");
                String successMessage = (String) optionJson.get("success");
                String failureMessage = (String) optionJson.get("failure");

                JSONObject checkJson = (JSONObject) optionJson.get("check");
                ExpeditionCheck check = new ExpeditionCheck(
                        gameState,
                        (int) checkJson.get("stamina"),
                        (int) checkJson.get("perception"),
                        (int) checkJson.get("gold")
                );
                JSONObject successJson = (JSONObject) optionJson.get("successChange");
                ExpeditionChange successChange = new ExpeditionChange(
                        gameState,
                        (int) successJson.get("stamina"),
                        (int) successJson.get("perception"),
                        (int) successJson.get("gold")
                );
                JSONObject failureJson = (JSONObject) optionJson.get("failureChange");

                /*if (failureJson.get("gold") != null){
                    int final_check = (int)failureJson.get("gold");
                } else {
                    Adventurer final_check = (Adventurer)failureJson.get("target");
                }*/
                ExpeditionChange failureChange = new ExpeditionChange(
                        gameState,
                        (int) failureJson.get("stamina"),
                        (int) failureJson.get("perception"),
                        (int) failureJson.get("gold")
                );
                options.add(new ExpeditionOption(optionTitle, successMessage, failureMessage, check, successChange, failureChange));
            }
            allExpeditions.add(new Expedition(expeditionTitle, options));
        }
        return allExpeditions;
    }
}
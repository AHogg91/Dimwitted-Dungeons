package seng201.team0.services.expeditionServices;
import org.json.simple.JSONObject;
import org.json.simple.JSONArray;
import org.json.simple.parser.JSONParser;
import seng201.team0.models.GameState;
import seng201.team0.models.expeditionModels.*;

import java.io.*;

import org.json.simple.parser.ParseException;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;


//Our json file will be storing more than one expedition, so the first "item" is a list of all the expeditions
public class ExpeditionCreator {
    private JSONArray allJsonExpeditions;
    public void loadExpeditions() {
        JSONParser ourParser = new JSONParser();
        //Reader reader = new FileReader("src/main/resources/expeditions.json")
        //got this line from https://www.javaspring.net/blog/how-do-i-read-a-resource-file-from-a-java-jar-file/
        try (InputStream inputStream = ExpeditionCreator.class.getResourceAsStream("/expeditions.json")) {
            //parse takes a reader, I see that theres a inputStreamReader
            if (inputStream == null){ //only doing this cause I feel asserting it's not null is dangerous and it was freaking out
                throw new IllegalStateException("Input stream is null");
            }
            Object jsonObj = ourParser.parse((Reader) new InputStreamReader(inputStream, StandardCharsets.UTF_8 ));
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
    }

    public ArrayList<Expedition> createExpeditions(GameState gameState) {
        loadExpeditions();
        ArrayList<Expedition> allExpeditions = new ArrayList<>();
        for (Object term : this.allJsonExpeditions) { //goes through each expedition
            JSONObject jsonExpedition = (JSONObject) term;

            String expeditionTitle = (String) jsonExpedition.get("message");
            ExpeditionType expeditionType = iterateTypeEnum((String) jsonExpedition.get("type"));
            JSONArray optionsJson = (JSONArray) jsonExpedition.get("options"); //still has stuff inside
            List<ExpeditionOption> options = new ArrayList<>();

            for (Object optTerm : optionsJson) { //goes through each expeditionOption (3-5 likely)

                JSONObject optionJson = (JSONObject) optTerm;

                String optionTitle = (String) optionJson.get("text");
                String successMessage = (String) optionJson.get("success");
                String failureMessage = (String) optionJson.get("failure");

                //cannot type cast to int, throws error as is Long
                // there is a wrapper that allow sus to change
                JSONObject checkJson = (JSONObject) optionJson.get("check");
                ExpeditionCheck check = new ExpeditionCheck(
                        gameState,
                        iterateTargetEnum((String) checkJson.get("target")),
                        ((Long) checkJson.get("perception")).intValue(),
                        ((Long) checkJson.get("stamina")).intValue(),
                        ((Long) checkJson.get("gold")).intValue()
                );
                JSONObject successJson = (JSONObject) optionJson.get("successChange");
                ExpeditionChange successChange = new ExpeditionChange(
                        gameState,
                        iterateTargetEnum((String) successJson.get("target")),
                        ((Long) successJson.get("perception")).intValue(),
                        ((Long) successJson.get("stamina")).intValue(),
                        ((Long) successJson.get("gold")).intValue()
                );
                JSONObject failureJson = (JSONObject) optionJson.get("failChange");
                /*if (failureJson.get("gold") != null){
                    int final_check = (int)failureJson.get("gold");
                } else {
                    Adventurer final_check = (Adventurer)failureJson.get("target");
                }*/
                ExpeditionChange failureChange = new ExpeditionChange(
                        gameState,
                        iterateTargetEnum((String) failureJson.get("target")),
                        ((Long) failureJson.get("perception")).intValue(),
                        ((Long) failureJson.get("stamina")).intValue(),
                        ((Long) failureJson.get("gold")).intValue()
                );
                options.add(new ExpeditionOption(optionTitle, successMessage, failureMessage, check, successChange, failureChange));
            }
            if (options.size()<3){
                throw new IllegalStateException("Not enough expedition options"); //Could probably test these
            }
            if (options.size()>5){
                throw new IllegalStateException("Too many expedition options");
            }
            allExpeditions.add(new Expedition(expeditionTitle, expeditionType, options));
        }
        return allExpeditions;
    }

    public ExpeditionTarget iterateTargetEnum(String jsonEnum){
        String targetStr = jsonEnum.trim().toUpperCase();
        return ExpeditionTarget.valueOf(targetStr);
    }
    public ExpeditionType iterateTypeEnum(String jsonEnum){
        String targetStr = jsonEnum.trim().toUpperCase(); //I've been putting them in uppercase, this is just hedging bets
        return ExpeditionType.valueOf(targetStr);
    }
}
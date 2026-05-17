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


/**
 * The ExpeditionCreator is the one solely in charge of loading each ExpeditionSequence from the JSON file,
 * should only ever be called once from {@link ExpeditionStorage}.
 * Our JSON file will be storing more than one expedition, so the first "item" is a list of all the expeditions in that Sequence
 * Like ExpeditionStorage, does not depend on constructor, as it's merely a means to garner the sequences.
 */
public class ExpeditionCreator {
    /**
     * This method is what literally loads each iterable item from the JSON file using inputStream,
     * which is a godsend, and allows us to load all our resources from a jar file, garnered from: <a href="https://www.javaspring.net/blog/how-do-i-read-a-resource-file-from-a-java-jar-file/">...</a>
     * what actually iterates through the gathered information is the InputStreamReader, which extends reader,
     * and allows us to parse through the JSON information. What it returns is the ENTIRE JSON file, which
     * we typeCast to a JSONArray, to index through.
     * @return the JSONArray that holds every ExpeditionSequeunce in the JSON.
     */
    public JSONArray loadExpeditions() {
        JSONParser ourParser = new JSONParser();
        //Reader reader = new FileReader("src/main/resources/expeditions.json")
        try (InputStream inputStream = ExpeditionCreator.class.getResourceAsStream("/expeditions.json")) {
            if (inputStream == null){ //only doing this cause I feel asserting it's not null is dangerous and it was freaking out
                throw new IllegalStateException("Input stream is null");
            }
            Object jsonObj = ourParser.parse((Reader) new InputStreamReader(inputStream, StandardCharsets.UTF_8 ));
            return (JSONArray) jsonObj;
        } catch (FileNotFoundException e) {
            throw new RuntimeException("cannot find expeditions.json", e);
        } catch (ParseException e) {
            throw new RuntimeException("parsing failed", e);
        } catch (IOException e) {
            throw new RuntimeException("IO error", e); //I don't even know what IO error means lol
        }
    }

    /**
     * This method primarily just indexes through each item in the total array (Expedition Sequence) then
     * each item in that (Expedition), each item in that (ExpeditionOption) and creates each item in that
     * (ExpeditionCheck, ExpeditionChange), then passing each item back up to properly construct each Expedition,
     * then Sequence.
     * Throws error if any Expedition's set of options is less than 3, or greater than 5.
     * @param gameState, passed to expeditionChecks/Changes, required for their affects on gameState.
     * @return this list of ExpeditionSequences.
     */
    public List<ExpeditionSequence> createExpeditions(GameState gameState) {
        JSONArray allJsonExpeditions = loadExpeditions();
        List<ExpeditionSequence> allExpeditionSequences = new ArrayList<>();
        for (Object term : allJsonExpeditions) { //goes through each expeditionSequence
            JSONObject jsonSequence = (JSONObject) term;
            ExpeditionType expeditionType = iterateTypeEnum((String) jsonSequence.get("type"));
            JSONArray expeditionsJson = (JSONArray) jsonSequence.get("sequence");
            List<Expedition> expeditions = new ArrayList<>();
            for (Object expTerm : expeditionsJson){ // through each expedition
                JSONObject jsonExpedition = (JSONObject) expTerm;
                String expeditionTitle = (String) jsonExpedition.get("message");
                JSONArray optionsJson = (JSONArray) jsonExpedition.get("options");
                List<ExpeditionOption> options = new ArrayList<>();
                for (Object optTerm : optionsJson) { //goes through each expeditionOption
                    JSONObject optionJson = (JSONObject) optTerm;

                    String optionTitle = (String) optionJson.get("text");
                    String successMessage = (String) optionJson.get("success");
                    String failureMessage = (String) optionJson.get("failure");
                    //I tried indexing through and type casting to int, threw error and said it was long,
                    //Everything is of type int so just typecast a second time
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
                    ExpeditionChange failureChange = new ExpeditionChange(
                            gameState,
                            iterateTargetEnum((String) failureJson.get("target")),
                            ((Long) failureJson.get("perception")).intValue(),
                            ((Long) failureJson.get("stamina")).intValue(),
                            ((Long) failureJson.get("gold")).intValue()
                    );
                    options.add(new ExpeditionOption(optionTitle, successMessage, failureMessage, check, successChange, failureChange));
                }   //creates options first
                if (options.size()<3){
                    throw new IllegalStateException("Not enough expedition options"); //Could probably test these, not sure how tho
                }
                if (options.size()>5){
                    throw new IllegalStateException("Too many expedition options");
                }
                expeditions.add(new Expedition(expeditionTitle, options)); //then creates expeditions
            } allExpeditionSequences.add(new ExpeditionSequence(expeditionType,expeditions)); //finally sequences
        }
        return allExpeditionSequences;
    }

    /**
     * Converts string from JSON into its corresponding expedition target enum
     * @param jsonEnum, is the target enum we wish to get, in string form
     * @return the correct type (ExpeditionTarget) from said string.
     * trims text and capatilizes, this is just hedging bets
     */
    public ExpeditionTarget iterateTargetEnum(String jsonEnum){
        String targetStr = jsonEnum.trim().toUpperCase();
        return ExpeditionTarget.valueOf(targetStr);
    }
    /**
     * Converts string from JSON into its corresponding expedition type enum
     * @param jsonEnum, is the type enum we wish to get, in string form
     * @return the correct type (ExpeditionType) from said string.
     * trims text and capatilizes, this is just hedging bets
     */
    public ExpeditionType iterateTypeEnum(String jsonEnum){
        String targetStr = jsonEnum.trim().toUpperCase();
        return ExpeditionType.valueOf(targetStr);
    }
}
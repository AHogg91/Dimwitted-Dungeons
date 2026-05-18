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
    /** Field to pass to iterateChange and iterateCheck, required to construct those classes*/
    private final GameState gameState;

    /**
     * This method is what literally loads each iterable item from the JSON file using inputStream,
     * which is a godsend, and allows us to load all our resources from a jar file, garnered from: <a href="https://www.javaspring.net/blog/how-do-i-read-a-resource-file-from-a-java-jar-file/">...</a>
     * what actually iterates through the gathered information is the InputStreamReader, which extends reader,
     * and allows us to parse through the JSON information. What it returns is the ENTIRE JSON file, which
     * we can typeCast to a JSONArray, allowing us to index through.
     * @return the JSONArray that holds every ExpeditionSequence in the JSON.
     */
    private JSONArray loadExpeditions() {
        JSONParser ourParser = new JSONParser();
        try (InputStream inputStream = ExpeditionCreator.class.getResourceAsStream("/expeditions.json")) {
            if (inputStream == null){ //only doing this cause it was freaking out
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
     * Constructor for our ExpeditionCreator
     * @param gameState required to pass to expeditionChecks/Changes, made field to prevent unnecessary passing down.
     */
    public ExpeditionCreator(GameState gameState){
        this.gameState=gameState;
    }
    /**
     * This method indexes through each item in the total JSON array (each item being an Expedition Sequence)
     * then each item in that (Expedition), each item in that (ExpeditionOption) and creates each item within;
     * (ExpeditionCheck, ExpeditionChange), then constructs from the bottom upwards.
     * We can create java variables by typecasting from the JSON
     * @return this list of ExpeditionSequences.
     */
    public List<ExpeditionSequence> createExpeditions() {

        JSONArray allJsonExpeditions = loadExpeditions();
        List<ExpeditionSequence> allExpeditionSequences = new ArrayList<>();
        for (Object term : allJsonExpeditions) { //goes through each expeditionSequence
            JSONObject jsonSequence = (JSONObject) term;
            ExpeditionType expeditionType = iterateTypeEnum((String) jsonSequence.get("type"));
            allExpeditionSequences.add(new ExpeditionSequence(expeditionType,iterateExpeditions(jsonSequence)));}
        return allExpeditionSequences; //finally sequences
    }

    /**
     * Iterates through each of our expeditions in the sequence, gets lesser fields, then returns list of expeditions.
     * @param jsonSequence the current Sequence we're iterating through
     * @return the List of Expeditions for this sequence
     */
    private List<Expedition> iterateExpeditions(JSONObject jsonSequence){
        JSONArray expeditionsJson = (JSONArray) jsonSequence.get("sequence");
        List<Expedition> expeditions = new ArrayList<>();
        for (Object expTerm : expeditionsJson){ // through each expedition
            JSONObject jsonExpedition = (JSONObject) expTerm;
            String expeditionTitle = (String) jsonExpedition.get("message");
            expeditions.add(new Expedition(expeditionTitle, iterateOptions(jsonExpedition) )); //then creates expeditions
        } return expeditions; //returns all expeditions in a sequence
    }

    /**
     * Iterates through each of our options in the expedition, gets lesser fields, then returns list of options.
     * Throws error if any Expedition's set of options is less than 3, or greater than 5.
     * @param jsonExpedition the current Expedition we're iterating through
     * @return the List of ExpeditionOptions for this expedition.
     */
    private List<ExpeditionOption> iterateOptions(JSONObject jsonExpedition){
        JSONArray optionsJson = (JSONArray) jsonExpedition.get("options");
        List<ExpeditionOption> options = new ArrayList<>();
        for (Object optTerm : optionsJson) { //goes through each expeditionOption
            JSONObject optionJson = (JSONObject) optTerm;
            String optionTitle = (String) optionJson.get("text");
            String successMessage = (String) optionJson.get("success");
            String failureMessage = (String) optionJson.get("failure");

            JSONObject checkJson = (JSONObject) optionJson.get("check");
            JSONObject successJson = (JSONObject) optionJson.get("successChange");
            JSONObject failureJson = (JSONObject) optionJson.get("failChange");
            options.add(new ExpeditionOption(optionTitle, successMessage, failureMessage, iterateCheck(checkJson),
                    iterateChange(successJson), iterateChange(failureJson)));} //creates option

        if (options.size()<3){
            throw new IllegalStateException("Not enough expedition options");}
        if (options.size()>5){
            throw new IllegalStateException("Too many expedition options");}
        return options; //returns list of options
    }

    /**
     * Creates an ExpeditionCheck from the JSON variables
     * JSON has numbers returned as Longs, Everything required is of type int so just method to get required ints
     * @param checkJson the JSONObject that holds all json variables for an ExpeditionCheck
     * @return said ExpeditionCheck
     */
    private ExpeditionCheck iterateCheck(JSONObject checkJson){
        return new ExpeditionCheck(
                this.gameState,
                iterateTargetEnum((String) checkJson.get("target")),
                ((Long) checkJson.get("perception")).intValue(),
                ((Long) checkJson.get("stamina")).intValue(),
                ((Long) checkJson.get("gold")).intValue());}

    /**
     * Creates an ExpeditionChange from the JSON variables
     * JSON has numbers returned as Longs, Everything required is of type int so just method to get required ints
     * @param changeJson the JSONObject that holds all json variables for an ExpeditionChange
     * @return said ExpeditionChange
     */
    private ExpeditionChange iterateChange(JSONObject changeJson){
        return new ExpeditionChange(
                this.gameState,
                iterateTargetEnum((String) changeJson.get("target")),
                ((Long) changeJson.get("perception")).intValue(),
                ((Long) changeJson.get("stamina")).intValue(),
                ((Long) changeJson.get("gold")).intValue());}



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
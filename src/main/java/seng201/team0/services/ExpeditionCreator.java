package seng201.team0.services;
import org.json.simple.JSONObject;
import org.json.simple.JSONArray;
import org.json.simple.parser.JSONParser;

import java.io.FileReader;
import java.io.Reader;
//import org.json.simple.parser.ParseException;
//import java.io.FileNotFoundException;
//import java.io.IOException;
import java.util.Iterator;




//Our json file will be storing more than one
public class ExpeditionCreator {
    private JSONArray allExpeditions;
    public void createExpeditions() throws Exception {
        JSONParser ourParser = new JSONParser();
        Reader reader = new FileReader("expeditions.json");
        Object jsonObj = ourParser.parse(reader);
        this.allExpeditions = (JSONArray) jsonObj;


    }
}

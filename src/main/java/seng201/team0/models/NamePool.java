package seng201.team0.models;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Generates a name pool to use for adventurer names
 */
public class NamePool {

    /** Array list for possible adventurer names */
    private final ArrayList<String> names = new ArrayList<>();

    /** Constructs names by combining first and last name lists/
     * Shuffles list for uniqueness every game
     */
    public NamePool() {
        List<String> firstNames = List.of("Gael", "Roderika", "Rodrigo", "Sinn", "Theoden", "Gough", "Boggart", "Heimdall", "Sarene", "Jareth", "Albert", "Ledo", "Yoel", "Maeve", "Vin");
        List<String> lastNames = List.of("Grubb", "The Wise", "The Great", "Ashe", "Izalith", "Wolf", "Black", "Black", "Warden", "King", "Pyke", "Bashere", "Astoria", "IronFist", "Ergen");
        for (String first : firstNames) {
            for (String last : lastNames) {
                names.add(first + " " + last);
            }
        }
        Collections.shuffle(names);
    }

    /**
     * Gives the next name in the list and removes it from list
     * @return String which is the next name in list and removes it to avoid duplicates
     */
    public String nextName() {
        return names.removeFirst();
    }
}


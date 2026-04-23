package seng201.team0.models;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class NamePool {

    private final ArrayList<String> names = new ArrayList<>();

    public NamePool() {
        List<String> firstNames = List.of("Gael", "Roderika", "Rodrigo", "Sinn", "Theoden", "Gough", "Boggart", "Heimdall", "Sarene", "Jareth", "Albert", "Ledo", "Yoel", "Maeve", "Vin");
        List<String> lastNames = List.of("Grubb", "The Wise", "The Great", "Ashe", "Izalith", "Wolfheart", "Blackwood", "Treebeard", "The Warden", "Kingslayer", "Pyke", "Bashere", "Astoria", "IronFist", "Ergen");
        for (String first : firstNames) {
            for (String last : lastNames) {
                names.add(first + " " + last);
            }
        }
        Collections.shuffle(names);
    }

    public String nextName() {
        return names.removeFirst();
    }
}


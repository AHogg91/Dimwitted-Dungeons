package seng201.team0.models.expeditionModels;

public enum ExpeditionTarget {
    PARTY, //Applies to all adventurers in active party
    STRONGEST, //Chooses the character with the highest Stamina
    PERCEPTIVE, //Chooses the character with the highest Perception
    RANDOM; //Chooses a random adventurer in active party
}

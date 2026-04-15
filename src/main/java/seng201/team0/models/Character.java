package seng201.team0.models;

public class Character {
    private final String name;
    private int stamina;
    private int perception;

    public Character(String name, int stamina, int perception) {
        this.name = name;
        this.stamina = stamina;
        this.perception = perception;
    }
    public String getName() {
        return name;
    }
    public int getStamina() {
        return stamina;
    }
    public int getPerception() {
        return perception;
    }
}
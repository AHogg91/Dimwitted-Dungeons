package seng201.team0.models;

public class Adventurer {
    private final String name;
    private int stamina;
    private int perception;
    private int hireCost;
    private int pay;

    public Adventurer(String name, int stamina, int perception, int hireCost, int pay) {
        this.name = name;
        this.stamina = stamina;
        this.perception = perception;
        this.hireCost = hireCost;
        this.pay = pay;

    }

    /*public void decreaseStamina(int stamina){
        this.stamina -= stamina; //will need a check here to either throw error or retire characters
    }
    public void increaseStamina(int stamina){
        // shall discuss whether or not having two seperate methods is better
        this.stamina += stamina;
    }*/
    public void changeStamina(int stamina){
        this.stamina += stamina;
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
    public int getHireCost() {
        return hireCost;
    }
    public int getPay() {
        return pay;
    }
    @Override
    public String toString() {
        return "(" + name + ", " + stamina + ")";
    }
}
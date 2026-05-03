package seng201.team0.models.items;

public class Item {

    private String name;
    private String description;
    private int cost;
    private int stamina;
    private int perception;
    private int pay;
    private boolean applyWholeParty;
    private boolean applyToAdventurer;


    public Item(String name, String description, int cost, int stamina, int perception, int pay, boolean applyWholeParty, boolean applyToAdventurer) {
        this.name = name;
        this.description = description;
        this.cost = cost;
        this.stamina = stamina;
        this.perception = perception;
        this.pay = pay;
        this.applyWholeParty = applyWholeParty;
        this.applyToAdventurer = applyToAdventurer;
    }

    public String getName() {
        return name;
    }
    public String getDescription() {
        return description;
    }
    public int getCost() {
        return cost;
    }
    public int getStamina() {
        return stamina;
    }
    public int getPerception() {
        return perception;
    }
    public int getPay() {
        return pay;
    }
    public Boolean getApplyWholeParty() {
        return applyWholeParty;
    }
    public Boolean getApplyToAdventurer() {
        return  applyToAdventurer;
    }
}

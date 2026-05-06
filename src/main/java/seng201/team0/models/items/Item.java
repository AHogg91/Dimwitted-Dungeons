package seng201.team0.models.items;

public class Item {

    /** Fields for item stats */
    private String name;
    private String description;
    private int cost;
    private int stamina;
    private int perception;
    private int pay;
    private boolean applyWholeParty;
    private boolean applyToAdventurer;

    /**
     * Constructor for item model. Uses builder pattern.
     * @param name String which is name of item.
     * @param description String which is description of item.
     * @param cost Integer which is cost of item.
     * @param stamina Integer which is stamina of item
     * @param perception Integer which is perception of item.
     * @param pay Integer which is pay of item.
     * @param applyWholeParty Boolean which determines if item applied to whole party.
     * @param applyToAdventurer Boolean which determins if item applied to a single adventurer.
     */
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

    /** Getters for item stats */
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
    public boolean getApplyWholeParty() {
        return applyWholeParty;
    }
    public boolean getApplyToAdventurer() {
        return  applyToAdventurer;
    }
}

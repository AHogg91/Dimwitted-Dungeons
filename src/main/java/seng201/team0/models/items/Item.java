package seng201.team0.models.items;

/**
 * Model which represents an item.
 * Constructed using builder pattern so can easily create items that change specific adventurer stats e.g. stamina or perception.
 */
public class Item {

    /** Item name */
    private String name;
    /** Description of what the item does */
    private String description;
    /** How much gold the item costs */
    private int cost;
    /** Increases adventurer stamina */
    private int stamina;
    /** Increases adventurer perception */
    private int perception;
    /** Increases adventurer pay */
    private int pay;
    /** If the item applies to the whole party */
    private boolean applyWholeParty;
    /** If the item applies to a single adventurer */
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

    /**
     * Getter for item name.
     * @return The name of the item (blank string if no name)
     */
    public String getName() {
        return name;
    }

    /**
     * Getter for item description.
     * @return The description of the item (blank string is no description)
     */
    public String getDescription() {
        return description;
    }

    /**
     * Getter for item cost.
     * @return The cost to buy the item (0 if no cost constructed)
     */
    public int getCost() {
        return cost;
    }

    /**
     * Getter for item stamina
     * @return The stamina that applies to an adventurer (0 if not constructed)
     */
    public int getStamina() {
        return stamina;
    }

    /**
     * Getter for item perception
     * @return The perception that applies to an adventurer (0 if not constructed)
     */
    public int getPerception() {
        return perception;
    }
    /**
     * Getter for item pay
     * @return The pay that reduces adventurer pay (0 if not constructed)
     */
    public int getPay() {
        return pay;
    }

    /**
     * Getter for if item applies to whole party
     * @return if the item applies to whole party (false if not constructed)
     */
    public boolean getApplyWholeParty() {
        return applyWholeParty;
    }

    /**
     * Getter for if the item applies to a single adventurer
     * @return if the item applies to a single adventurer (false if not constructed)
     */
    public boolean getApplyToAdventurer() {
        return  applyToAdventurer;
    }
}

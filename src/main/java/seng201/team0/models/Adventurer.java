package seng201.team0.models;

/**
 * Model which represents an adventurer.
 * Contains useful statistics such as stamina and perception which influence gameplay.
 * Stamina, perception and pay are modified during gameplay such as from items, expedition events and random events.
 */
public class Adventurer {
    /** Adventurer name */
    private final String name;
    /** Adventurer stamina */
    private int stamina;
    /** Adventurer perception */
    private int perception;
    /** Adventurer hire cost */
    private int hireCost;
    /** Adventurer pay */
    private int pay;

    /**
     * Constructor for adventurer
     * @param name String which is name of adventurer
     * @param stamina Integer which is stamina of adventurer
     * @param perception Integer which is perception of adventurer
     * @param hireCost Integer which is the initial hire cost of the adventurer
     * @param pay Integer which is the pay of the adventurer
     */
    public Adventurer(String name, int stamina, int perception, int hireCost, int pay) {
        this.name = name;
        this.stamina = stamina;
        this.perception = perception;
        this.hireCost = hireCost;
        this.pay = pay;

    }
    /** Changes stamina by integer stamina
     * @param stamina integer which is stamina amount
     */
    public void changeStamina(int stamina){
        this.stamina += stamina;
    }
    /** Changes perception by integer perception
     * @param perception integer which is perception amount
     */
    public void changePerception(int perception){
        this.perception += perception;
    }
    /** Changes pay by integer pay, ensures resulting pay is at least 1
     * @param pay integer which is pay amount
     */
    public void changePay(int pay) {
        if (pay >= this.pay) {
            this.pay = 1;
        } else {
            this.pay -= pay;
        }
    }

    /** Getter for adventurer name.
     * @return String of adventurers name
     */
    public String getName() {
        return name;
    }
    /** Getter for adventurer stamina
     * @return Integer of adventurers stamina
     */
    public int getStamina() {
        return stamina;
    }
    /** Getter for adventurer perception
     * @return Integer of adventurers perception
     */
    public int getPerception() {
        return perception;
    }
    /** Getter for adventurer hire cost
     * @return Integer of adventurers hire cost
     */
    public int getHireCost() {
        return hireCost;
    }
    /** Getter for adventurer name
     * @return Integer of adventurers pay
     */
    public int getPay() {
        return pay;
    }
    /** toString method for adventurer, consisting of its name and stamina
     * @return String representation of an adventurer
     */
    @Override
    public String toString() {
        return "(" + name + ", " + stamina + ")";
    }

    /** isEqual method for adventurer, checks if an adventurer stats are the same as another adventurer
     * @param a adventurer to compare
     * @return true if adventurer is the same i.e. its stamina, pay, perception and hire cost are equal.
     */
    public boolean isEqual(Adventurer a){
        if (this == a){
            return true;
        }
        return this.stamina == a.getStamina() &&
                this.pay == a.getPay() &&
                this.perception == a.getPerception() &&
                this.hireCost == a.getHireCost();

    }
}
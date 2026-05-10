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

    public void changeStamina(int stamina){
        this.stamina += stamina;
    }
    public void changePerception(int perception){
        this.perception += perception;
    }
    public void changePay(int pay) {
        if (pay >= this.pay) {
            this.pay = 1;
        } else {
            this.pay -= pay;
        }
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
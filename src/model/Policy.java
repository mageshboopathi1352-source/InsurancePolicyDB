package src.model;

public class Policy {
    private int id;
    private String holderName;
    private PolicyType type;
    private double premium;

    public Policy(int id, String holderName, PolicyType type, double premium) {
        this.id = id;
        this.holderName = holderName;
        this.type = type;
        this.premium = premium;
    }

    public int getId() { return id; }
    public String getHolderName() { return holderName; }
    public PolicyType getType() { return type; }
    public double getPremium() { return premium; }

    @Override
    public String toString() {
        return id + " | " + holderName + " | " + type + " | " + premium;
    }
}
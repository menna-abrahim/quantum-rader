public class Violation {

    private String type;
    private String description;
    private double fee;

    public Violation(String type, String description, double fee) {
        this.type = type;
        this.description = description;
        this.fee = fee;
    }

    public String getType() {
        return type;
    }

    public String getDescription() {
        return description;
    }

    public double getFee() {
        return fee;
    }
}

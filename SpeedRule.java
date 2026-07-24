public class SpeedRule implements Rule {

    private CarType carType;
    private int maxSpeed;
    private double fee;

    public SpeedRule(CarType carType, int maxSpeed, double fee) {
        this.carType = carType;
        this.maxSpeed = maxSpeed;
        this.fee = fee;
    }

    @Override
    public Violation check(Observation observation) {
        if (observation.getCarType() == carType && observation.getSpeed() > maxSpeed) {
            String description = "speed of " + observation.getSpeed() + " exceeded max allowed " + maxSpeed;
            return new Violation("SPEED_LIMIT", description, fee);
        }
        return null;
    }
}

public class SeatbeltRule implements Rule {

    private double fee;

    public SeatbeltRule(double fee) {
        this.fee = fee;
    }

    @Override
    public Violation check(Observation observation) {
        if (!observation.isSeatbeltFastened()) {
            return new Violation("SEATBELT", "Seatbelt not fastned", fee);
        }
        return null;
    }
}

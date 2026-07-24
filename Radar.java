import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Radar {

    private List<Rule> rules;
    private List<Fine> issuedFines;

    public Radar(List<Rule> rules) {
        this.rules = rules;
        this.issuedFines = new ArrayList<>();
    }

    public Fine processObservation(Observation observation) {
        List<Violation> violations = new ArrayList<>();

        for (Rule rule : rules) {
            Violation violation = rule.check(observation);
            if (violation != null) {
                violations.add(violation);
            }
        }

        if (violations.isEmpty()) {
            return null;
        }

        Fine fine = new Fine(observation.getPlateNumber(), violations);
        issuedFines.add(fine);
        return fine;
    }

    public Map<String, Double> getAllFines() {
        Map<String, Double> totalsByPlate = new HashMap<>();
        for (Fine fine : issuedFines) {
            double current = totalsByPlate.getOrDefault(fine.getPlateNumber(), 0.0);
            totalsByPlate.put(fine.getPlateNumber(), current + fine.getTotalAmount());
        }
        return totalsByPlate;
    }

    public Map<String, Integer> getViolationCounts() {
        Map<String, Integer> counts = new HashMap<>();
        for (Fine fine : issuedFines) {
            for (Violation violation : fine.getViolations()) {
                int current = counts.getOrDefault(violation.getType(), 0);
                counts.put(violation.getType(), current + 1);
            }
        }
        return counts;
    }
}

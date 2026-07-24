import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class Main {

    public static void main(String[] args) {

        List<Rule> rules = new ArrayList<>();
        rules.add(new SpeedRule(CarType.TRUCK, 60, 300));
        rules.add(new SpeedRule(CarType.PRIVATE, 80, 300));
        rules.add(new SeatbeltRule(100));

        Radar radar = new Radar(rules);

        List<Observation> observations = new ArrayList<>();
        observations.add(new Observation("ABC1234", "2024-01-01", CarType.PRIVATE, 94, false));
        observations.add(new Observation("XYZ7777", "2024-01-01", CarType.TRUCK, 55, true));
        observations.add(new Observation("TRK5555", "2024-01-02", CarType.TRUCK, 70, false));
        observations.add(new Observation("BUS9090", "2024-01-02", CarType.BUS, 65, true));

        for (Observation observation : observations) {
            Fine fine = radar.processObservation(observation);
            if (fine != null) {
                fine.print();
                System.out.println();
            }
        }

        System.out.println("All fines (plate -> total amount):");
        Map<String, Double> allFines = radar.getAllFines();
        for (Map.Entry<String, Double> entry : allFines.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue().intValue() + " EGP");
        }

        System.out.println();
        System.out.println("Violated rules (type -> count):");
        Map<String, Integer> violationCounts = radar.getViolationCounts();
        for (Map.Entry<String, Integer> entry : violationCounts.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }
}

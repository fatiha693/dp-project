package ducksimulator;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;

public class RealTimeQuackTracker implements Observer {
    private final Map<String, Integer> perDuckCounts = new HashMap<>();
    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");

    @Override
    public void update(QuackObservable duck) {
        if (!(duck instanceof Quackable quackable)) {
            return;
        }

        String duckName = quackable.getName();
        int count = perDuckCounts.getOrDefault(duckName, 0) + 1;
        perDuckCounts.put(duckName, count);

        System.out.println("[Tracker " + LocalTime.now().format(formatter) + "] "
                + duckName + " quacked. Individual count: " + count);
    }

    public void printSummary() {
        System.out.println("\nReal-time per-duck quack summary:");
        for (Map.Entry<String, Integer> entry : perDuckCounts.entrySet()) {
            System.out.println("- " + entry.getKey() + ": " + entry.getValue());
        }
    }
}

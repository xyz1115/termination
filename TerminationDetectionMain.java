import java.util.concurrent.atomic.AtomicInteger;

public class TerminationDetectionMain {
    public static void main(String[] args) {
        int numProcesses = 5;
        AtomicInteger activeProcesses = new AtomicInteger(numProcesses);

        // Start processes
        for (int i = 1; i <= numProcesses; i++) {
            new Process(i, activeProcesses).start();
        }

        // Start termination detector
        new TerminationDetector(activeProcesses).start();
    }
}


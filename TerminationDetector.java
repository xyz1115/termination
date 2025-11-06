import java.util.concurrent.atomic.AtomicInteger;

public class TerminationDetector extends Thread {
    private AtomicInteger activeProcesses;

    public TerminationDetector(AtomicInteger activeProcesses) {
        this.activeProcesses = activeProcesses;
    }

    @Override
    public void run() {
        while (true) {
            if (activeProcesses.get() == 0) {
                System.out.println("All processes have terminated. Termination detected!");
                break;
            }
            try {
                Thread.sleep(500); // check periodically
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

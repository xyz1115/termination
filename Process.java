import java.util.concurrent.atomic.AtomicInteger;

public class Process extends Thread {
    private int id;
    private AtomicInteger activeProcesses;

    public Process(int id, AtomicInteger activeProcesses) {
        this.id = id;
        this.activeProcesses = activeProcesses;
    }

    @Override
    public void run() {
        try {
            System.out.println("Process " + id + " started execution.");
            
            // Simulate independent execution
            Thread.sleep((long)(Math.random() * 5000));
            
            System.out.println("Process " + id + " finished execution.");
            
            // Decrement active process count
            activeProcesses.decrementAndGet();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}

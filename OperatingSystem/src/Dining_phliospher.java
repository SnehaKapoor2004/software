import java.util.concurrent.Semaphore;

public class Dining_phliospher {

    public static void main(String[] args) {
        int N = 5;
        Semaphore[] forks = new Semaphore[N];
        // forks=[] forks=0,1,2,3,4
        for (int i = 0; i < N; i++) {
            forks[i] = new Semaphore(1);
            //forks[i] is either 0 or 1
        }

        for (int i = 0; i < N; i++) {
            int philosopher = i;

            // Determine left and right forks
            int left = philosopher;
            int right = (philosopher + 1) % N;

            // Resource Hierarchy: Always acquire the lower-numbered fork index first
            int firstFork = Math.min(left, right);
            int secondFork = Math.max(left, right);

            Thread t = new Thread(() -> {
                try {
                    System.out.println("Philosopher " + philosopher + " is hungry");

                    // Pick up forks in strict numerical order
                    forks[firstFork].acquire();
                    forks[secondFork].acquire();

                    // --- CRITICAL SECTION ---
                    System.out.println("Philosopher " + philosopher + " is EATING");
                    Thread.sleep(1000);
                    System.out.println("Philosopher " + philosopher + " FINISHED eating");

                    // Release forks
                    forks[secondFork].release();
                    forks[firstFork].release();

                } catch (Exception e) {
                    System.out.println(e);
                }
            });

            t.start();
        }
    }
}
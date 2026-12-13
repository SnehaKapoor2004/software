class Buffer {
    int item;
    boolean available = false;

    synchronized void produce(int x) throws Exception {
        while (available)
            wait();

        item = x;
        available = true;

        System.out.println("Produced: " + item);

        notify();
    }

    synchronized void consume() throws Exception {
        while (!available)
            wait();

        System.out.println("Consumed: " + item);

        available = false;

        notify();
    }
}

public class Main {
    public static void main(String[] args) {

        Buffer b = new Buffer();

        Thread producer = new Thread(() -> {
            try {
                for (int i = 1; i <= 5; i++)
                    b.produce(i);
            } catch (Exception e) {
                System.out.println(e);
            }
        });

        Thread consumer = new Thread(() -> {
            try {
                for (int i = 1; i <= 5; i++)
                    b.consume();
            } catch (Exception e) {
                System.out.println(e);
            }
        });

        producer.start();
        consumer.start();
    }
}
class sharedData {

    int readers = 0;
    boolean writing = false;

    synchronized void read() throws Exception {

        while (writing)
            wait();

        readers++;

        System.out.println("Reading...");

        Thread.sleep(500);

        readers--;

        if (readers == 0)
            notifyAll();
    }

    synchronized void write() throws Exception {

        while (writing || readers > 0)
            wait();

        writing = true;

        System.out.println("Writing...");

        Thread.sleep(500);

        writing = false;

        notifyAll();
    }
}

public class Reader_writer{

    public static void main(String[] args) {

        sharedData data = new sharedData();

        Thread r1 = new Thread(() -> {
            try {
                data.read();
            } catch (Exception e) {
                System.out.println(e);
            }
        });

        Thread r2 = new Thread(() -> {
            try {
                data.read();
            } catch (Exception e) {
                System.out.println(e);
            }
        });

        Thread w1 = new Thread(() -> {
            try {
                data.write();
            } catch (Exception e) {
                System.out.println(e);
            }
        });

        r1.start();
        r2.start();
        w1.start();
    }
}
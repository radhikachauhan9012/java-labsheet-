// Q5: Create Reader, Writer, and Logger threads with random sleep times.
import java.util.Random;

class MessageTask implements Runnable {
    private final Random random = new Random();

    public void run() {
        try {
            int delay = random.nextInt(501);
            Thread.sleep(delay);
            System.out.println(Thread.currentThread().getName()
                    + " thread: Hello, this is the " + Thread.currentThread().getName()
                    + " message. (Delay: " + delay + " ms)");
        } catch (InterruptedException e) {
            System.out.println(Thread.currentThread().getName() + " was interrupted.");
            Thread.currentThread().interrupt();
        }
    }
}

public class Q5_Reader_Writer_Logger {
    public static void main(String[] args) {
        Thread reader = new Thread(new MessageTask(), "Reader");
        Thread writer = new Thread(new MessageTask(), "Writer");
        Thread logger = new Thread(new MessageTask(), "Logger");

        reader.start();
        writer.start();
        logger.start();
    }
}

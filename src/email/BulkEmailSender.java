package email;

import java.util.ArrayList;
import java.util.List;

public class BulkEmailSender {
    public static void run() {

        long start = System.currentTimeMillis();

        List<Thread> threads = new ArrayList<>();

        for (int i = 1; i <= 20; i++) {

            Thread t = Thread.ofVirtual()
                    .start(new EmailSender(i));

            threads.add(t);
        }

        threads.forEach(thread -> {
            try {
                thread.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        long end = System.currentTimeMillis();

        System.out.println("Total Time: " + (end - start) + " ms");
    }
}

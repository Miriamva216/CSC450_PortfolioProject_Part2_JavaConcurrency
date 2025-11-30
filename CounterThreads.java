public class CounterThreads {

    private static final int MAX_COUNT_UP = 20;
    private static final int MIN_COUNT_DOWN = 0;

    // Runnable for counting up from 1 to 20
    private static class CountUpTask implements Runnable {
        @Override
        public void run() {
            for (int i = 1; i <= MAX_COUNT_UP; i++) {
                System.out.println(Thread.currentThread().getName() + " - Count Up: " + i);
                try {
                    // Small sleep to simulate work and make output easier to read
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    // Restore interrupt status and exit if interrupted
                    Thread.currentThread().interrupt();
                    System.out.println(Thread.currentThread().getName()
                            + " was interrupted while counting up.");
                    break;
                }
            }
        }
    }

    // Runnable for counting down from 20 to 0
    private static class CountDownTask implements Runnable {
        @Override
        public void run() {
            for (int i = MAX_COUNT_UP; i >= MIN_COUNT_DOWN; i--) {
                System.out.println(Thread.currentThread().getName() + " - Count Down: " + i);
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    System.out.println(Thread.currentThread().getName()
                            + " was interrupted while counting down.");
                    break;
                }
            }
        }
    }

    public static void main(String[] args) {

        // Create the two threads with descriptive names (note use of Strings here)
        Thread countUpThread = new Thread(new CountUpTask(), "CountUpThread");
        Thread countDownThread = new Thread(new CountDownTask(), "CountDownThread");

        System.out.println("Starting CountUpThread…");

        // Start first thread
        countUpThread.start();

        // Ensure second thread starts only after the first one reaches 20 (i.e., finishes)
        try {
            countUpThread.join();  // main thread waits for CountUpThread to finish
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Main thread was interrupted while waiting for CountUpThread.");
        }

        System.out.println("CountUpThread completed. Starting CountDownThread…");

        // Start second thread only after first has finished
        countDownThread.start();

        try {
            countDownThread.join();  // wait for countdown to finish before exiting
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Main thread was interrupted while waiting for CountDownThread.");
        }

        System.out.println("Both threads completed. Program exiting.");
    }
}


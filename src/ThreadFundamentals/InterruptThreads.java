package ThreadFundamentals;

public class InterruptThreads extends Thread {
    @Override
    public void run() {
        System.out.println(Thread.currentThread().getName() + " " + ": Running");

        while (true) {
            System.out.println("Running.....");
            try {
                sleep(1000);
            } catch (InterruptedException e) {
                System.out.println("Thread Interrupted");
                break;

            }
        }
    }
}
class s {
    public static void main(String[] args) throws InterruptedException {
        InterruptThreads i = new InterruptThreads();

        i.start();

        InterruptThreads.sleep(3000);
        i.interrupt();

    }
    }

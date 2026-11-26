package ThreadFundamentals;
// Runnable interface; by using AnonymousPractice


public class TwoThreads {
    public static void main(String[] args) {

        Thread Worker1 = new Thread(new Runnable() {
            @Override
            public void run() {
                for (int i = 0; i <= 5; i++)
                    System.out.println(Thread.currentThread().getName() + " " +
                            "First five Integer number is : " + i);

            }
        });

        Thread Worker2 = new Thread(new Runnable() {
            @Override
            public void run() {
                for (int i = 10; i <= 15; i++)
                    System.out.println(Thread.currentThread().getName() + " " +
                            "First five Integer number is : " + i);

            }
        });
        Worker1.setName("Number-Thread");
        Worker1.setName("Second-Thread");

        Worker1.start();
        Worker2.start();

    }
}

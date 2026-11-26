package ThreadFundamentals;

public class extendingThread extends Thread {

    boolean even;

    public extendingThread(boolean even) {
        this.even = even;
    }

    @Override
    public void run() {
        for (int i = 1; i <= 10; i++) {
            if (even && i % 2 == 0) {
                System.out.println(Thread.currentThread().getName() + " " + i);
            }
            if (!even && i % 2 != 0) {
                System.out.println(Thread.currentThread().getName() + " " + i);
            }
        }
    }
}

class main {
    public static void main(String[] args) {

        extendingThread myThread = new extendingThread(true);
        extendingThread myThread1 = new extendingThread(false);


        myThread.setName("Even Number");
        myThread1.setName("odd Number");
        myThread.start();
        myThread1.start();


    }
}


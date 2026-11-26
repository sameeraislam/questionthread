package ThreadFundamentals;

public class lifeCycle extends Thread{
    @Override
    public void run() {
        System.out.println(Thread.currentThread().getName() +
                "thread started");
        System.out.println("Thread Name : " + " " +Thread.currentThread()
                .getName());
        System.out.println("Thread Priority : " + " " +
                Thread.currentThread().getPriority());
        System.out.println("thread Alive : " + " " + Thread.currentThread().isAlive());
        System.out.println("Thread State : " + " " + Thread.currentThread().getState());
        try {
            sleep(2000);
            System.out.println("Thread completed");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
class sam {
    public static void main(String[] args)throws InterruptedException {


        lifeCycle threads = new lifeCycle();
        threads.setName("My-Thread");
        threads.setPriority(Thread.MAX_PRIORITY);
        System.out.println(threads.getState());
        threads.start();
            threads.join();
        System.out.println("After completion : " + threads.getState());

    }

}

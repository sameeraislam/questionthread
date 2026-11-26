package ThreadFundamentals;
//Daemon
public class daemo  extends Thread{
    @Override
    public void run() {
        System.out.println(Thread.currentThread().getName() + " " + "Daemon Thread Is Running");

    }
}
class thread {
    public static void main(String[] args) {
        daemo d = new daemo();
        d.setDaemon(true);
        System.out.println(d.isDaemon());
        d.start();

    }
}

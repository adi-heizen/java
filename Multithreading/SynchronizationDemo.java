class Callme {
    // critical section ko synchronized method bana diya
    synchronized void call(String msg) {
        System.out.print("[" + msg);
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            System.out.println("Interrupted");
        }
        System.out.println("]");
    }
}

class SyncCaller implements Runnable {
    private final String msg;
    private final Callme target;
    final Thread thread;

    SyncCaller(Callme targ, String s) {
        target = targ;
        msg = s;
        thread = new Thread(this);
        thread.start();
    }

    @Override
    public void run() {
        target.call(msg);
    }
}

public class SynchronizationDemo {

    public static void main(String[] args) {
        // same object share ho raha hai, isliye synchronization important hai
        Callme target = new Callme();

        SyncCaller ob1 = new SyncCaller(target, "Hello");
        SyncCaller ob2 = new SyncCaller(target, "Synchronized");
        SyncCaller ob3 = new SyncCaller(target, "World");

        try {
            ob1.thread.join();
            ob2.thread.join();
            ob3.thread.join();
        } catch (InterruptedException e) {
            System.out.println("Interrupted");
        }

        System.out.println("All synchronized calls complete.");
    }
}

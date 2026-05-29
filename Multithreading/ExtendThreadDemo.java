class ExtendedThreadWorker extends Thread {

    ExtendedThreadWorker() {
        // super() se thread ka name set hota hai
        super("Demo Thread");
        System.out.println("Child thread: " + this);
        start(); // calls run() method in a new thread of execution
    }

    @Override
    public void run() {
        try {
            for (int i = 5; i > 0; i--) {
                System.out.println("Child Thread: " + i);
                Thread.sleep(500);
            }
        } catch (InterruptedException e) {
            System.out.println("Child interrupted.");
        }
        System.out.println("Exiting child thread.");
    }
}

public class ExtendThreadDemo {

    public static void main(String[] args) {
        new ExtendedThreadWorker();

        try {
            for (int i = 5; i > 0; i--) {
                System.out.println("Main Thread: " + i);
                Thread.sleep(1000);
            }
        } catch (InterruptedException e) {
            System.out.println("Main thread interrupted.");
        }

        System.out.println("Main thread exiting.");
    }
}

class MultiWorker implements Runnable {
    private final String name;
    final Thread thread;

    MultiWorker(String threadName) {
        name = threadName;
        thread = new Thread(this, name);
        System.out.println("New thread: " + thread);
        thread.start();
    }

    @Override
    public void run() {
        try {
            for (int i = 5; i > 0; i--) {
                System.out.println(name + ": " + i);
                Thread.sleep(1000);
            }
        } catch (InterruptedException e) {
            System.out.println(name + " Interrupted");
        }
        System.out.println(name + " exiting.");
    }
}

public class MultiThreadDemo {

    public static void main(String[] args) {
        new MultiWorker("One");
        new MultiWorker("Two");
        new MultiWorker("Three");

        try {
            // main thread thoda wait karta hai so child threads complete ho jayein
            Thread.sleep(10000);
        } catch (InterruptedException e) {
            System.out.println("Main thread Interrupted");
        }

        System.out.println("Main thread exiting.");
    }
}

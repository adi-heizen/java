class JoinWorker implements Runnable {
    private final String name;
    final Thread thread;

    JoinWorker(String threadName) {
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
            System.out.println(name + " interrupted.");
        }
        System.out.println(name + " exiting.");
    }
}

public class JoinAliveDemo {

    public static void main(String[] args) {
        JoinWorker ob1 = new JoinWorker("One");
        JoinWorker ob2 = new JoinWorker("Two");
        JoinWorker ob3 = new JoinWorker("Three");

        System.out.println("Thread One is alive: " + ob1.thread.isAlive());
        System.out.println("Thread Two is alive: " + ob2.thread.isAlive());
        System.out.println("Thread Three is alive: " + ob3.thread.isAlive());

        try {
            System.out.println("Waiting for threads to finish.");
            ob1.thread.join();
            ob2.thread.join();
            ob3.thread.join();
        } catch (InterruptedException e) {
            System.out.println("Main thread Interrupted");
        }

        System.out.println("Thread One is alive: " + ob1.thread.isAlive());
        System.out.println("Thread Two is alive: " + ob2.thread.isAlive());
        System.out.println("Thread Three is alive: " + ob3.thread.isAlive());
        System.out.println("Main thread exiting.");
    }
}

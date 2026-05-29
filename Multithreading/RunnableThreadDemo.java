class RunnableWorker implements Runnable {
    Thread thread;

    RunnableWorker() {
        // new Thread(this, name) -> this object's run() chalega
        thread = new Thread(this, "Demo Thread");
        System.out.println("Child thread: " + thread);
        thread.start();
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

public class RunnableThreadDemo {

    public static void main(String[] args) {
        new RunnableWorker();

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

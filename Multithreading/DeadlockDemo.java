class LockPair {
    private final String name;

    LockPair(String name) {
        this.name = name;
    }

    String getName() {
        return name;
    }
}

public class DeadlockDemo {

    public static void main(String[] args) throws InterruptedException {
        final LockPair lockX = new LockPair("X");
        final LockPair lockY = new LockPair("Y");

        Thread t1 = new Thread(() -> {
            synchronized (lockX) {
                System.out.println("Thread 1 locked X");
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    System.out.println("Thread 1 interrupted");
                }
                System.out.println("Thread 1 waiting for Y");
                synchronized (lockY) {
                    System.out.println("Thread 1 locked Y");
                }
            }
        }, "Deadlock-1");

        Thread t2 = new Thread(() -> {
            synchronized (lockY) {
                System.out.println("Thread 2 locked Y");
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    System.out.println("Thread 2 interrupted");
                }
                System.out.println("Thread 2 waiting for X");
                synchronized (lockX) {
                    System.out.println("Thread 2 locked X");
                }
            }
        }, "Deadlock-2");

        // demo safe rahe isliye daemon set kiya, warna program hang ho sakta hai
        t1.setDaemon(true);
        t2.setDaemon(true);
        t1.start();
        t2.start();

        Thread.sleep(500);
        System.out.println("If both threads are stuck now, that is a deadlock situation.");
        System.out.println("Thread 1 alive: " + t1.isAlive());
        System.out.println("Thread 2 alive: " + t2.isAlive());
        System.out.println("Main thread exiting safely.");
    }
}

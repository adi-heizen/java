class ProducerConsumer {
    private int data;
    private boolean available = false;

    synchronized void put(int value) {
        while (available) {
            try {
                wait();
            } catch (InterruptedException e) {
                System.out.println("Producer interrupted");
            }
        }

        data = value;
        available = true;
        System.out.println("Produced: " + value);
        notify();
    }

    synchronized int get() {
        while (!available) {
            try {
                wait();
            } catch (InterruptedException e) {
                System.out.println("Consumer interrupted");
            }
        }

        available = false;
        System.out.println("Consumed: " + data);
        notify();
        return data;
    }
}

class Producer implements Runnable {
    private final ProducerConsumer pc;
    final Thread thread;

    Producer(ProducerConsumer pc) {
        this.pc = pc;
        thread = new Thread(this, "Producer");
        thread.start();
    }

    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            pc.put(i);
        }
    }
}

class Consumer implements Runnable {
    private final ProducerConsumer pc;
    final Thread thread;

    Consumer(ProducerConsumer pc) {
        this.pc = pc;
        thread = new Thread(this, "Consumer");
        thread.start();
    }

    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            pc.get();
        }
    }
}

public class WaitNotifyDemo {

    public static void main(String[] args) {
        ProducerConsumer pc = new ProducerConsumer();
        Producer producer = new Producer(pc);
        Consumer consumer = new Consumer(pc);

        try {
            producer.thread.join();
            consumer.thread.join();
        } catch (InterruptedException e) {
            System.out.println("Main interrupted");
        }

        System.out.println("Producer-consumer demo complete.");
    }
}

public class CurrentThreadDemo {

    public static void main(String[] args) {
        // currentThread() current running thread ka reference deta hai
        Thread t = Thread.currentThread();

        System.out.println("Current thread info: " + t);

        // thread ka naam change kar sakte hain
        t.setName("My Thread");
        System.out.println("After name change: " + t);

        try {
            // sleep() thread ko temporarily pause karta hai
            for (int n = 5; n > 0; n--) {
                System.out.println(n);
                Thread.sleep(1000); // 1 second pause
            }
        } catch (InterruptedException e) {
            // interrupt aaye to handle karna chahiye
            System.out.println("Main thread interrupted");
        }
    }
}

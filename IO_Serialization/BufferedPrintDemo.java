import java.io.*;

public class BufferedPrintDemo {

    public static void main(String[] args) {
        System.out.println("--- BufferedWriter & PrintWriter Demo ---");

        // BufferedWriter example
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("buffered.txt"))) {
            bw.write("Line 1 using BufferedWriter\n");
            bw.write("Line 2 using BufferedWriter\n");
            // flush to force data out of buffer
            bw.flush();
            System.out.println("BufferedWriter: wrote buffered.txt and flushed.");
        } catch (IOException e) {
            System.out.println("BufferedWriter error: " + e.getMessage());
        }

        // PrintWriter example with autoFlush = true for println
        try (PrintWriter pw = new PrintWriter(new FileWriter("printwriter.txt"), true)) {
            pw.println("First line using PrintWriter");
            pw.println("Second line using PrintWriter");
            // autoFlush=true ensures println() flushes
            System.out.println("PrintWriter: wrote printwriter.txt with autoFlush=true.");
        } catch (IOException e) {
            System.out.println("PrintWriter error: " + e.getMessage());
        }

        System.out.println("Demo files created: buffered.txt, printwriter.txt");
    }
}

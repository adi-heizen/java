/*
 * ============================================================================
 * 🔥 EXCEPTION HANDLING - Advanced Concepts & Best Practices
 * ============================================================================
 * 
 * TOPICS COVERED:
 * 1. Try-catch-finally best practices
 * 2. Multiple catch blocks (Catch ordering)
 * 3. Try-with-resources (Java 7+)
 * 4. Exception re-throwing
 * 5. Nested try-catch
 * 6. Exception chaining
 * 7. Suppressed exceptions
 * 
 * ============================================================================
 */

import java.io.*;
import java.util.*;

public class AdvancedExceptionHandling {

    // ===============================================================
    // 1. MULTIPLE CATCH BLOCKS - ORDERING MATTERS!
    // ===============================================================
    
    /*
     * IMPORTANT RULE:
     * Specific exceptions PEHLE, General exceptions BAAD me!
     * 
     * ✅ CORRECT:
     *    catch (ArithmeticException e)  // Specific
     *    catch (RuntimeException e)     // More general
     *    catch (Exception e)            // Most general
     * 
     * ❌ WRONG:
     *    catch (Exception e)            // General (sab kuch catch)
     *    catch (ArithmeticException e)  // Never reaches! ❌
     */
    
    public static void multipleCatchOrdering() {
        System.out.println("--- Multiple Catch Blocks (Correct Ordering) ---\n");
        
        try {
            // Exception throw hoga - kaun pakdega?
            // Most specific exception ko match karega!
            
            int[] arr = {1, 2, 3};
            int result = arr[10] / 0;  // ArrayIndexOutOfBoundsException
            
        } catch (ArrayIndexOutOfBoundsException e) {
            // ✅ SPECIFIC - ye pehle check hota hai
            System.out.println("✅ Specific: ArrayIndexOutOfBoundsException");
            System.out.println("   Error: " + e.getMessage());
            
        } catch (ArithmeticException e) {
            // General (agar array exception na hota)
            System.out.println("❌ ArithmeticException");
            
        } catch (RuntimeException e) {
            // More general
            System.out.println("❌ RuntimeException");
            
        } catch (Exception e) {
            // Most general - last me check
            System.out.println("❌ Exception");
        }
    }

    // ===============================================================
    // 2. MULTI-CATCH BLOCK (Java 7+) - Ek statement me multiple!
    // ===============================================================
    
    /*
     * Syntax: catch (Exception1 | Exception2 | Exception3 e)
     * 
     * Benefit:
     * - Code repetition reduce
     * - Same handling logic
     * - Clean code
     */
    
    public static void multiCatchBlock() {
        System.out.println("\n--- Multi-Catch Block (Java 7+) ---\n");
        
        try {
            int a = 10 / 0;  // Exception throw hoga
            
        } catch (ArithmeticException | NullPointerException | ArrayIndexOutOfBoundsException e) {
            // Sab 3 exceptions ko handle karo ek hi statement se
            System.out.println("✅ Caught one of: Arithmetic, Null Pointer, or Array Index");
            System.out.println("   Exception type: " + e.getClass().getSimpleName());
            System.out.println("   Message: " + e.getMessage());
        }
    }

    // ===============================================================
    // 3. TRY-WITH-RESOURCES (Java 7+) - Auto close!
    // ===============================================================
    
    /*
     * PEHLE (Java 6):
     * FileReader reader = null;
     * try {
     *     reader = new FileReader("file.txt");
     * } finally {
     *     if (reader != null) reader.close();  // Manual
     * }
     * 
     * AB (Java 7+):
     * try (FileReader reader = new FileReader("file.txt")) {
     *     // Auto close hoga!
     * }
     * 
     * RULE: Class ko AutoCloseable implement karna chahiye
     */
    
    public static void tryWithResources() {
        System.out.println("\n--- Try-With-Resources (Auto-Close) ---\n");
        
        // ✅ Java 7+ syntax: Auto-closes resource
        try (BufferedReader reader = new BufferedReader(
                new FileReader("data.txt"))) {
            
            String line;
            System.out.println("Reading file...");
            while ((line = reader.readLine()) != null) {
                System.out.println("Line: " + line);
            }
            
            // reader.close() AUTOMATICALLY called! ✅
            
        } catch (FileNotFoundException e) {
            System.out.println("❌ File not found: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("❌ IO Error: " + e.getMessage());
        }
        
        // reader automatically closed even if exception occurs
    }

    // ===============================================================
    // 4. MULTIPLE RESOURCES (Java 7+)
    // ===============================================================
    
    public static void multipleResources() {
        System.out.println("\n--- Multiple Resources (Auto-Close) ---\n");
        
        try (BufferedReader reader = new BufferedReader(new FileReader("input.txt"));
             BufferedWriter writer = new BufferedWriter(new FileWriter("output.txt"))) {
            
            // Dono resources automatically close honge!
            String line;
            System.out.println("Copying file...");
            
            while ((line = reader.readLine()) != null) {
                writer.write(line);
                writer.newLine();
            }
            System.out.println("✅ Copy complete!");
            
        } catch (IOException e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
        
        // Both reader and writer automatically closed
    }

    // ===============================================================
    // 5. EXCEPTION RE-THROWING
    // ===============================================================
    
    /*
     * Re-throw matlab: Exception catch karo aur fir throw karo
     * 
     * Use case:
     * - Logging karna
     * - Cleanup karna
     * - Phir caller ko throw karna
     */
    
    public static void exceptionRethrow() throws Exception {
        System.out.println("\n--- Exception Re-Throwing ---\n");
        
        try {
            performRiskyOperation();
            
        } catch (IOException e) {
            System.out.println("❌ Caught: " + e.getMessage());
            
            // Cleanup kaam
            System.out.println("   Logging error...");
            
            // Phir throw karo caller ko
            System.out.println("   Re-throwing to caller...");
            throw e;
        }
    }

    private static void performRiskyOperation() throws IOException {
        throw new IOException("Something went wrong!");
    }

    // ===============================================================
    // 6. EXCEPTION CHAINING
    // ===============================================================
    
    /*
     * Jab ek exception dusre se aaye:
     * 
     * A → B → C
     * |
     * Root cause C hai, lekin A throw ho gaya
     * Chain se pata chalta hai ki original cause kya tha
     */
    
    public static void exceptionChaining() {
        System.out.println("\n--- Exception Chaining ---\n");
        
        try {
            processData();
            
        } catch (CustomProcessingException e) {
            System.out.println("❌ Caught: " + e.getMessage());
            
            // Cause dekho
            Throwable cause = e.getCause();
            System.out.println("📌 Original cause: " + cause);
            System.out.println("📌 Cause message: " + cause.getMessage());
            
            // Full chain dekho
            System.out.println("\nFull exception chain:");
            e.printStackTrace();
        }
    }

    private static void processData() throws CustomProcessingException {
        try {
            // Original exception
            int result = 10 / 0;
        } catch (ArithmeticException e) {
            // Chain karte hue naya exception throw karo
            throw new CustomProcessingException("Data processing failed", e);
        }
    }

    static class CustomProcessingException extends Exception {
        public CustomProcessingException(String message, Throwable cause) {
            super(message, cause);
        }
    }

    // ===============================================================
    // 7. NESTED TRY-CATCH
    // ===============================================================
    
    /*
     * Jab multiple levels ke exceptions ho
     * 
     * Use case:
     * - Outer: Database connection
     * - Inner: Query execution
     */
    
    public static void nestedTryCatch() {
        System.out.println("\n--- Nested Try-Catch ---\n");
        
        try {
            System.out.println("✅ Outer Try: Connecting...");
            
            try {
                System.out.println("  ✅ Inner Try: Executing query...");
                throw new Exception("Query failed!");
                
            } catch (Exception e) {
                System.out.println("  ✅ Inner Catch: " + e.getMessage());
                throw e;  // Re-throw to outer
            }
            
        } catch (Exception e) {
            System.out.println("✅ Outer Catch: Handled final exception");
        } finally {
            System.out.println("✅ Outer Finally: Cleaning up...");
        }
    }

    // ===============================================================
    // 8. RETURN IN TRY-CATCH-FINALLY
    // ===============================================================
    
    /*
     * Finally ALWAYS execute hota hai, chahe return ho!
     * 
     * Order:
     * 1. Return statement evaluate
     * 2. Finally execute
     * 3. Return actual value
     */
    
    public static int returnWithFinally() {
        System.out.println("\n--- Return with Finally ---\n");
        
        try {
            System.out.println("✅ Try block");
            return 10;  // Return hona chahta hai
            
        } finally {
            System.out.println("✅ Finally: Ye return se pehle chalega!");
        }
        
        // return 10 ye yaha actual execute hota hai
    }

    // ===============================================================
    // 9. FINALLY MODIFYING RETURN VALUE (Advanced)
    // ===============================================================
    
    /*
     * ⚠️ RISKY: Finally return change kar sakta hai!
     * 
     * ❌ BAD PRACTICE:
     * try { return 10; }
     * finally { return 20; }  // 20 return hoga! ❌
     */
    
    public static int finallyModifyingReturn() {
        System.out.println("\n--- Finally Modifying Return (Don't Do!) ---\n");
        
        try {
            System.out.println("✅ Try block");
            return 10;
            
        } finally {
            System.out.println("⚠️ Finally: CHANGING RETURN VALUE!");
            // ❌ ye bad practice hai
            // return 20;  // Commented out
        }
    }

    // ===============================================================
    // 10. SUPPRESSED EXCEPTIONS (Java 7+)
    // ===============================================================
    
    /*
     * Try-with-resources se exceptions suppress ho sakte hain
     * 
     * Example:
     * - Resource close() me exception
     * - Main code me bhi exception
     * 
     * Main exception throw hota hai
     * Close() exception "suppressed" hota hai
     */
    
    public static void suppressedExceptions() {
        System.out.println("\n--- Suppressed Exceptions ---\n");
        
        try (ResourceWithException resource = new ResourceWithException()) {
            System.out.println("✅ Using resource...");
            throw new Exception("Main exception!");
            
        } catch (Exception e) {
            System.out.println("❌ Main exception: " + e.getMessage());
            
            // Suppressed exceptions check karo
            Throwable[] suppressed = e.getSuppressed();
            System.out.println("📌 Suppressed exceptions: " + suppressed.length);
            
            for (Throwable t : suppressed) {
                System.out.println("   - " + t.getMessage());
            }
        }
    }

    static class ResourceWithException implements AutoCloseable {
        @Override
        public void close() throws Exception {
            // Close() me bhi exception
            throw new Exception("Error closing resource!");
        }
    }

    // ===============================================================
    // 11. BEST PRACTICES SUMMARY
    // ===============================================================
    
    public static void bestPractices() {
        System.out.println("\n╔═══════════════════════════════════════════════════╗");
        System.out.println("║       BEST PRACTICES FOR EXCEPTION HANDLING        ║");
        System.out.println("╚═══════════════════════════════════════════════════╝\n");
        
        System.out.println("✅ DO:");
        System.out.println("  1. Catch specific exceptions first");
        System.out.println("  2. Use try-with-resources for auto-close");
        System.out.println("  3. Log exceptions with full context");
        System.out.println("  4. Chain exceptions to preserve cause");
        System.out.println("  5. Clean up resources in finally");
        System.out.println("  6. Use multi-catch for similar handling");
        System.out.println("  7. Throw custom exceptions for business logic");
        
        System.out.println("\n❌ DON'T:");
        System.out.println("  1. Catch (Exception e) for everything");
        System.out.println("  2. Silently swallow exceptions");
        System.out.println("  3. Return from finally block");
        System.out.println("  4. Catch Error class");
        System.out.println("  5. Write generic error messages");
        System.out.println("  6. Catch then re-throw without adding value");
        System.out.println("  7. Mix checked and unchecked carelessly");
    }

    // ===============================================================
    // 12. REAL-WORLD PATTERN: Try-Catch-Finally-Log
    // ===============================================================
    
    public static void realWorldPattern() {
        System.out.println("\n--- Real-World Pattern ---\n");
        
        String fileName = "data.txt";
        
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            int lineNumber = 0;
            
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                // Process line
                System.out.println("Line " + lineNumber + ": " + line);
            }
            
        } catch (FileNotFoundException e) {
            // Specific handling
            System.out.println("❌ File not found: " + fileName);
        } catch (IOException e) {
            // General IO error
            System.out.println("❌ IO Error: " + e.getMessage());
            e.printStackTrace();
        } finally {
            // Cleanup (auto-done by try-with-resources)
            System.out.println("✅ File processing complete!");
        }
    }

    // ===============================================================
    // MAIN - Run all examples
    // ===============================================================
    
    public static void main(String[] args) {
        System.out.println("🔥 ADVANCED EXCEPTION HANDLING\n");
        System.out.println("═════════════════════════════════════════════\n");

        multipleCatchOrdering();
        multiCatchBlock();
        
        try {
            tryWithResources();
        } catch (Exception e) {
            System.out.println("(File doesn't exist for demo)");
        }
        
        multipleResources();
        
        try {
            exceptionRethrow();
        } catch (Exception e) {
            System.out.println("✅ Main caught re-thrown exception");
        }
        
        exceptionChaining();
        nestedTryCatch();
        
        int value = returnWithFinally();
        System.out.println("Returned value: " + value);
        
        int value2 = finallyModifyingReturn();
        System.out.println("Returned value: " + value2);
        
        suppressedExceptions();
        bestPractices();
        realWorldPattern();

        System.out.println("\n═════════════════════════════════════════════");
        System.out.println("✅ Advanced exception handling ab clear hai! 🎉");
    }
}

/*
 * ============================================================================
 * 📝 QUICK REFERENCE - DECISION TREE:
 * ============================================================================
 * 
 * Problem              → Solution
 * ─────────────────────────────────────
 * Resource management  → Try-with-resources
 * Multiple exception   → Multi-catch (|)
 * Exception + cleanup  → Try-catch-finally
 * Wrong type cast      → Specific catch
 * Need logging         → Exception chaining
 * Auto-close resource  → AutoCloseable interface
 * 
 * ============================================================================
 * 🎯 COMMON EXAM PATTERNS:
 * ============================================================================
 * 
 * Q: Finally always execute?
 * A: Haan! (99.99% - JVM crash chhod kar)
 * 
 * Q: Finally return change kar sakta hai?
 * A: Haan! (Lekin bad practice)
 * 
 * Q: Try-with-resources benefits?
 * A: Auto-close, Suppressed exceptions, Clean code
 * 
 * Q: Catch order?
 * A: Specific → General
 * 
 * Q: Exception chaining?
 * A: Original exception preserve karna
 * ============================================================================
 */

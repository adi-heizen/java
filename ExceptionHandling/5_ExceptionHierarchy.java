/*
 * ============================================================================
 * 🔥 EXCEPTION HIERARCHY - Complete Tree Diagram
 * ============================================================================
 * 
 * CONCEPT:
 * Java me exceptions ek family tree ke tarah hote hain
 * Throwable top pe hai, sab usse hi extend hote hain
 * 
 * ============================================================================
 * COMPLETE HIERARCHY TREE:
 * ============================================================================
 *
 *                          Object
 *                            |
 *                        Throwable ⭐
 *                       /          \
 *                    /                \
 *              Exception          Error 🔴
 *              /  |  \         (System-level)
 *            /    |    \
 *      Checked  Unchecked
 *    Exceptions (RuntimeException)
 *               /  |  |  \  \
 *             /    |  |   \  \
 *   Arithmetic Null Array Illegal Class
 *   Exception  Pointer Index Argument Cast
 *             Exception Exception Exception Exception
 *
 * ============================================================================
 * LAYER 1: THROWABLE (Base)
 * ============================================================================
 * 
 * Throwable -> Root of all exception hierarchy
 * Methods:
 *   - getMessage() - error message
 *   - printStackTrace() - error trace
 *   - getStackTrace() - complete stack
 *   - getCause() - original exception
 *   - toString() - string representation
 * 
 * Sub-types:
 *   1. Exception - handle karna zaroori
 *   2. Error - system problems, handle avoid karo
 */

/*
 * ============================================================================
 * THROWABLE CLASS - Base class
 * ============================================================================
 * 
 * Ye sabse baad upper level class hai
 * Sirf do sub-types:
 * 1. Exception (hamara responsibility)
 * 2. Error (system ki responsibility)
 */
public class ExceptionHierarchy {

    public static void demonstrateThrowable() {
        System.out.println("--- Throwable Hierarchy ---\n");
        
        // Throwable ke methods
        try {
            int a = 10 / 0;
        } catch (Throwable t) {  // ye sab exceptions pakd sakta hai!
            System.out.println("1️⃣ getMessage(): " + t.getMessage());
            System.out.println("2️⃣ toString(): " + t.toString());
            System.out.println("3️⃣ getClass(): " + t.getClass().getName());
            
            // Stack trace
            System.out.println("4️⃣ printStackTrace():");
            t.printStackTrace();
        }
    }

    // ===============================================================
    // LAYER 2: EXCEPTION vs ERROR
    // ===============================================================
    
    /*
     * ┌─────────────────────────────────────────────────┐
     * │ THROWABLE                                       │
     * │   ├─ EXCEPTION (Handle karna hai)              │
     * │   │    ├─ Checked Exceptions                   │
     * │   │    │   └─ IOException, SQLException, etc   │
     * │   │    └─ Unchecked (RuntimeException)         │
     * │   │        └─ NullPointerException, etc        │
     * │   │                                            │
     * │   └─ ERROR (Handle avoid karo)                 │
     * │        ├─ OutOfMemoryError                     │
     * │        ├─ StackOverflowError                   │
     * │        └─ etc (system-level)                   │
     * └─────────────────────────────────────────────────┘
     */

    public static void exceptionVsError() {
        System.out.println("\n--- Exception vs Error ---\n");
        
        // Exception: Hum handle kar sakte hain
        System.out.println("1️⃣ EXCEPTION (Handle-able):");
        try {
            throw new Exception("Ek normal exception!");
        } catch (Exception e) {
            System.out.println("   ✅ Caught: " + e);
        }
        
        // Error: Mostly nahi handle kar sakte
        System.out.println("\n2️⃣ ERROR (System-level):");
        System.out.println("   ❌ OutOfMemoryError, StackOverflowError");
        System.out.println("   ❌ Handle avoid karo (hum kuch kar nahi sakte)");
    }

    // ===============================================================
    // LAYER 3: CHECKED vs UNCHECKED
    // ===============================================================
    
    /*
     * ┌────────────────────────────────────────────────────────┐
     * │ EXCEPTION (Throwable se extend)                        │
     * │                                                        │
     * │ 1️⃣ CHECKED EXCEPTION (Direct)                         │
     * │    ├─ IOException                                     │
     * │    ├─ ClassNotFoundException                          │
     * │    ├─ FileNotFoundException                           │
     * │    └─ Custom checked exceptions                       │
     * │                                                        │
     * │ 2️⃣ UNCHECKED EXCEPTION (RuntimeException)            │
     * │    └─ RuntimeException (extends Exception)            │
     * │        ├─ ArithmeticException                         │
     * │        ├─ NullPointerException                        │
     * │        ├─ ArrayIndexOutOfBoundsException              │
     * │        ├─ IllegalArgumentException                    │
     * │        └─ ClassCastException                          │
     * └────────────────────────────────────────────────────────┘
     */

    public static void checkedVsUnchecked() {
        System.out.println("\n--- Checked vs Unchecked ---\n");
        
        // Checked Exception
        System.out.println("1️⃣ CHECKED EXCEPTION:");
        System.out.println("   Syntax: extends Exception");
        System.out.println("   Compiler: ✅ Checks");
        System.out.println("   Handle: ⚠️ Compulsory");
        System.out.println("   Examples: IOException, SQLException");
        
        try {
            // Ye throws likha padta hai ya catch karna padta hai
            throwCheckedException();
        } catch (Exception e) {
            System.out.println("   ✅ Caught: Checked exception");
        }
        
        // Unchecked Exception
        System.out.println("\n2️⃣ UNCHECKED EXCEPTION:");
        System.out.println("   Syntax: extends RuntimeException");
        System.out.println("   Compiler: ❌ Doesn't check");
        System.out.println("   Handle: 😄 Optional");
        System.out.println("   Examples: ArithmeticException, NullPointerException");
        
        try {
            throwUnchecked Exception();
        } catch (RuntimeException e) {
            System.out.println("   ✅ Caught: Unchecked exception");
        }
    }

    private static void throwCheckedException() throws Exception {
        throw new Exception("Checked exception!");
    }

    private static void throwUnchecked Exception() {
        throw new RuntimeException("Unchecked exception!");
    }

    // ===============================================================
    // LAYER 4: RuntimeException Hierarchy
    // ===============================================================
    
    /*
     * ┌────────────────────────────────────────────────────────┐
     * │ RuntimeException (extends Exception)                   │
     * │                                                        │
     * │ ├─ ArithmeticException                                │
     * │ ├─ NullPointerException                               │
     * │ ├─ ArrayIndexOutOfBoundsException                     │
     * │ ├─ StringIndexOutOfBoundsException                    │
     * │ ├─ IllegalArgumentException                           │
     * │ ├─ IllegalStateException                              │
     * │ ├─ ClassCastException                                 │
     * │ ├─ UnsupportedOperationException                      │
     * │ └─ ... (many more)                                    │
     * └────────────────────────────────────────────────────────┘
     */

    public static void runtimeExceptionTypes() {
        System.out.println("\n--- RuntimeException Sub-types ---\n");
        
        // 1. ArithmeticException
        System.out.println("1️⃣ ArithmeticException (Divide by zero):");
        try {
            int result = 10 / 0;
        } catch (ArithmeticException e) {
            System.out.println("   ✅ Caught: " + e.getClass().getName());
        }
        
        // 2. NullPointerException
        System.out.println("\n2️⃣ NullPointerException (Null object access):");
        try {
            String str = null;
            str.length();
        } catch (NullPointerException e) {
            System.out.println("   ✅ Caught: " + e.getClass().getName());
        }
        
        // 3. ArrayIndexOutOfBoundsException
        System.out.println("\n3️⃣ ArrayIndexOutOfBoundsException (Array bounds):");
        try {
            int[] arr = {1, 2, 3};
            int val = arr[10];
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("   ✅ Caught: " + e.getClass().getName());
        }
        
        // 4. IllegalArgumentException
        System.out.println("\n4️⃣ IllegalArgumentException (Wrong argument):");
        try {
            Thread.currentThread().sleep(-100);  // Negative sleep time
        } catch (IllegalArgumentException e) {
            System.out.println("   ✅ Caught: " + e.getClass().getName());
        } catch (InterruptedException e) {
            // ignore
        }
        
        // 5. ClassCastException
        System.out.println("\n5️⃣ ClassCastException (Invalid cast):");
        try {
            Object obj = "Hello";
            Integer num = (Integer) obj;
        } catch (ClassCastException e) {
            System.out.println("   ✅ Caught: " + e.getClass().getName());
        }
    }

    // ===============================================================
    // LAYER 5: Checked Exceptions in java.lang
    // ===============================================================
    
    /*
     * ┌────────────────────────────────────────────────────────┐
     * │ Checked Exceptions (extends Exception directly)        │
     * │                                                        │
     * │ ├─ ClassNotFoundException                             │
     * │ ├─ InstantiationException                             │
     * │ ├─ InterruptedException                               │
     * │ ├─ NoSuchMethodException                              │
     * │ ├─ NoSuchFieldException                               │
     * │ ├─ IOException (from java.io)                         │
     * │ │  ├─ FileNotFoundException                           │
     * │ │  └─ EOFException                                    │
     * │ ├─ SQLException (from java.sql)                       │
     * │ └─ ... (many more)                                    │
     * └────────────────────────────────────────────────────────┘
     */

    public static void checkedExceptionTypes() throws Exception {
        System.out.println("\n--- Checked Exception Sub-types ---\n");
        
        // 1. ClassNotFoundException
        System.out.println("1️⃣ ClassNotFoundException:");
        try {
            Class.forName("com.NonExistent");
        } catch (ClassNotFoundException e) {
            System.out.println("   ✅ Caught: " + e.getClass().getName());
        }
        
        // 2. IOException
        System.out.println("\n2️⃣ IOException:");
        try {
            java.io.FileReader reader = new java.io.FileReader("nonexistent.txt");
        } catch (java.io.IOException e) {
            System.out.println("   ✅ Caught: " + e.getClass().getName());
        }
        
        // 3. InterruptedException
        System.out.println("\n3️⃣ InterruptedException:");
        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            System.out.println("   ✅ Caught: " + e.getClass().getName());
        }
    }

    // ===============================================================
    // LAYER 6: Error Types
    // ===============================================================
    
    /*
     * ┌────────────────────────────────────────────────────────┐
     * │ Error (extends Throwable directly)                    │
     * │                                                        │
     * │ ├─ OutOfMemoryError        - Memory exhaust           │
     * │ ├─ StackOverflowError      - Stack exhaust            │
     * │ ├─ VirtualMachineError     - JVM problem              │
     * │ ├─ AssertionError          - Assertion failed         │
     * │ ├─ LinkageError            - Class linking issue      │
     * │ └─ ... (system-level)                                 │
     * │                                                        │
     * │ ⚠️ AVOID HANDLING ERRORS!                             │
     * └────────────────────────────────────────────────────────┘
     */

    public static void errorTypes() {
        System.out.println("\n--- Error Sub-types (DO NOT HANDLE) ---\n");
        
        System.out.println("1️⃣ OutOfMemoryError:");
        System.out.println("   ❌ Occurs when: JVM memory full");
        System.out.println("   ⚠️ Why avoid: Can't recover");
        
        System.out.println("\n2️⃣ StackOverflowError:");
        System.out.println("   ❌ Occurs when: Stack memory full (infinite recursion)");
        System.out.println("   ⚠️ Why avoid: Can't recover");
        
        System.out.println("\n3️⃣ AssertionError:");
        System.out.println("   ❌ Occurs when: Assertion fails");
        System.out.println("   ⚠️ Why avoid: Indicates programming error");
    }

    // ===============================================================
    // PRACTICAL: Inheritance Chain
    // ===============================================================
    
    public static void inheritanceChain() {
        System.out.println("\n--- Inheritance Chain Check ---\n");
        
        try {
            int a = 10 / 0;
        } catch (Throwable t) {
            Class<?> cls = t.getClass();
            
            System.out.println("Exception: " + cls.getName());
            System.out.println("Inheritance chain:");
            
            // Print parent classes
            Class<?> parent = cls.getSuperclass();
            int level = 1;
            while (parent != null) {
                System.out.println("  ".repeat(level) + "↑ " + parent.getName());
                parent = parent.getSuperclass();
                level++;
            }
        }
        
        /*
         * Output:
         * Exception: java.lang.ArithmeticException
         * Inheritance chain:
         *   ↑ java.lang.RuntimeException
         *     ↑ java.lang.Exception
         *       ↑ java.lang.Throwable
         *         ↑ java.lang.Object
         */
    }

    // ===============================================================
    // INSTANCEOF CHECK
    // ===============================================================
    
    public static void instanceofCheck() {
        System.out.println("\n--- Instanceof Checks ---\n");
        
        try {
            String str = null;
            str.length();
        } catch (Throwable t) {
            System.out.println("Exception caught!");
            System.out.println("Is Throwable? " + (t instanceof Throwable));
            System.out.println("Is Exception? " + (t instanceof Exception));
            System.out.println("Is RuntimeException? " + (t instanceof RuntimeException));
            System.out.println("Is NullPointerException? " + (t instanceof NullPointerException));
            System.out.println("Is ArithmeticException? " + (t instanceof ArithmeticException));
        }
    }

    // ===============================================================
    // COMPLETE DIAGRAM ASCII
    // ===============================================================
    
    public static void printCompleteHierarchy() {
        System.out.println("\n╔════════════════════════════════════════════════╗");
        System.out.println("║      COMPLETE EXCEPTION HIERARCHY TREE         ║");
        System.out.println("╚════════════════════════════════════════════════╝\n");
        
        System.out.println("                         Object");
        System.out.println("                           │");
        System.out.println("                       Throwable ⭐");
        System.out.println("                      /          \\");
        System.out.println("                    /              \\");
        System.out.println("              Exception          Error 🔴");
        System.out.println("              /  |  \\         (System)");
        System.out.println("            /    |    \\");
        System.out.println("      Checked  Runtime  Checked...");
        System.out.println("    (Direct)   Exception");
        System.out.println("               /  |  |  \\");
        System.out.println("             /    |  |   \\");
        System.out.println("        Arith  Null Array Illegal");
        System.out.println("        Exc    Ptr  Index Arg");
        System.out.println("        /      |    |     |");
        System.out.println("      DIV    NPE  AIE   IAE");
        System.out.println("     by 0");
        System.out.println("");
        
        System.out.println("Legend:");
        System.out.println("  ✅ = Checked (must handle)");
        System.out.println("  ⭐ = Root of all");
        System.out.println("  🔴 = Errors (avoid)");
    }

    // Main method
    public static void main(String[] args) {
        System.out.println("🔥 EXCEPTION HIERARCHY - COMPLETE GUIDE\n");
        System.out.println("=====================================\n");

        demonstrateThrowable();
        exceptionVsError();
        checkedVsUnchecked();
        runtimeExceptionTypes();
        
        try {
            checkedExceptionTypes();
        } catch (Exception e) {
            // ignore
        }
        
        errorTypes();
        inheritanceChain();
        instanceofCheck();
        printCompleteHierarchy();

        System.out.println("=====================================");
        System.out.println("✅ Exception hierarchy ab bilkul clear hai! 🎉");
    }
}

/*
 * ============================================================================
 * 📝 COMPLETE HIERARCHY SUMMARY:
 * ============================================================================
 * 
 * LEVEL 0: Object (All Java objects)
 * │
 * LEVEL 1: Throwable ⭐ (Root for error handling)
 * │
 * LEVEL 2: Exception / Error
 * │        ├─ Exception (Can be handled)
 * │        └─ Error (System-level, avoid)
 * │
 * LEVEL 3: Checked / Unchecked
 * │        ├─ Checked: IOException, ClassNotFoundException
 * │        └─ Unchecked: RuntimeException (sub-class)
 * │
 * LEVEL 4: RuntimeException sub-types
 *          ├─ ArithmeticException
 *          ├─ NullPointerException
 *          ├─ ArrayIndexOutOfBoundsException
 *          └─ ... (many more)
 * 
 * ============================================================================
 * 🔑 KEY CONCEPTS:
 * ============================================================================
 * 
 * 1. IS-A RELATIONSHIP:
 *    • NullPointerException IS-A RuntimeException
 *    • RuntimeException IS-A Exception
 *    • Exception IS-A Throwable
 * 
 * 2. CATCH PRIORITY (top to bottom):
 *    catch (NullPointerException e)      // Most specific
 *    catch (RuntimeException e)          // More specific
 *    catch (Exception e)                 // General
 *    catch (Throwable e)                 // Most general
 * 
 * 3. CHECKED vs UNCHECKED:
 *    Checked:   Exception (direct) + Custom
 *    Unchecked: RuntimeException (subclass)
 * 
 * 4. HANDLE STRATEGY:
 *    • Throwable catch → can catch everything (not recommended)
 *    • Exception catch → catches checked + unchecked (recommended)
 *    • Specific catch → be precise
 * 
 * ============================================================================
 * 🎯 EXAM QUESTIONS:
 * ============================================================================
 * Q1. Exception hierarchy ka root kya hai?
 * A1. Throwable class
 * 
 * Q2. RuntimeException kaha aata hai hierarchy me?
 * A2. Exception ke andar, aur checked exceptions Exception direct.
 * 
 * Q3. Error ko handle kyu avoid karte hain?
 * A3. Kyunki ye system-level problems hain, recover nahi ho sakte.
 * ============================================================================
 */

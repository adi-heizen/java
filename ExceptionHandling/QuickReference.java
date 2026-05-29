/*
 * ============================================================================
 * 📋 QUICK REFERENCE - Exception Handling Complete Cheat Sheet
 * ============================================================================
 * 
 * Ye file exam se ek raat pehle dekh lo! 🚀
 * Sab concepts ek place pe!
 * 
 * ============================================================================
 */

public class QuickReference {

    /*
     * ========================================================================
     * 1️⃣ CHECKED vs UNCHECKED - TABLE
     * ========================================================================
     */
    
    /*
     * ┌──────────────────────┬──────────────┬────────────────────┐
     * │ Feature              │ Checked      │ Unchecked          │
     * ├──────────────────────┼──────────────┼────────────────────┤
     * │ Extends              │ Exception    │ RuntimeException   │
     * │ Compiler             │ ✅ Checks    │ ❌ Doesn't check   │
     * │ Handle Required      │ ✅ Yes       │ ❌ No              │
     * │ Syntax               │ throws       │ Optional           │
     * │ When throws?         │ Compile-time │ Runtime            │
     * │ Examples             │ IOException  │ NPE, ArithmeticEx  │
     * └──────────────────────┴──────────────┴────────────────────┘
     * 
     * RULE:
     * Checked exception → Must catch or throws
     * Unchecked exception → Optional
     * Error → Avoid handling
     */

    /*
     * ========================================================================
     * 2️⃣ FINALLY BLOCK - GOLDEN RULE
     * ========================================================================
     */
    
    /*
     * FINALLY ALWAYS EXECUTES:
     * 
     * ✅ Exception aaye
     * ✅ Exception na aaye
     * ✅ Catch match ho
     * ✅ Catch match na ho
     * ✅ Return statement
     * ✅ If no catch
     * 
     * Exception:
     * ❌ JVM crash (System.exit())
     * 
     * SYNTAX:
     * try {
     * } catch {
     * } finally {  // Always executes!
     * }
     */

    /*
     * ========================================================================
     * 3️⃣ EXCEPTION HIERARCHY - TREE
     * ========================================================================
     */
    
    /*
     *                    Throwable
     *                    /      \
     *              Exception    Error
     *              /    \
     *        Checked  RuntimeException
     *                /  |  |  \  \
     *              /    |  |   \  \
     *          Arith  Null Array Illegal Class
     *          Exc    Ptr  Index  Arg    Cast
     * 
     * RULE:
     * try/catch → Exception (never Error)
     * catch order → Specific THEN General
     */

    /*
     * ========================================================================
     * 4️⃣ BUILT-IN EXCEPTIONS - QUICK LIST
     * ========================================================================
     */
    
    /*
     * UNCHECKED (RuntimeException):
     * • ArithmeticException          → 10 / 0
     * • NullPointerException         → null.method()
     * • ArrayIndexOutOfBoundsException → arr[100] (size 5)
     * • StringIndexOutOfBoundsException → str.charAt(100)
     * • IllegalArgumentException    → wrong parameter
     * • ClassCastException          → (String) integer
     * • NegativeArraySizeException  → new int[-5]
     * 
     * CHECKED (Exception):
     * • IOException                 → File operations
     * • ClassNotFoundException      → Class.forName("X")
     * • SQLException               → Database error
     * • InstantiationException     → new AbstractClass()
     * • NoSuchMethodException      → reflection
     * • InterruptedException       → Thread.sleep()
     * 
     * ERROR (Avoid):
     * • OutOfMemoryError           → JVM memory full
     * • StackOverflowError         → Infinite recursion
     */

    /*
     * ========================================================================
     * 5️⃣ CUSTOM EXCEPTION TEMPLATE
     * ========================================================================
     */
    
    /*
     * CHECKED:
     * class MyException extends Exception {
     *     public MyException(String msg) {
     *         super(msg);
     *     }
     * }
     * 
     * UNCHECKED:
     * class MyRuntimeException extends RuntimeException {
     *     public MyRuntimeException(String msg) {
     *         super(msg);
     *     }
     * }
     */

    /*
     * ========================================================================
     * 6️⃣ TRY-CATCH ORDERING - GOLDEN RULE
     * ========================================================================
     */
    
    /*
     * ✅ CORRECT:
     * try {
     *     // code
     * } catch (SpecificException e) {     // Most specific first
     *     // handle
     * } catch (ParentException e) {       // Then general
     *     // handle
     * } catch (Exception e) {             // Most general
     *     // handle
     * }
     * 
     * ❌ WRONG:
     * try {
     *     // code
     * } catch (Exception e) {             // General (catches all)
     *     // Never reaches below!
     * } catch (SpecificException e) {     // Never executes! ❌
     *     // unreachable
     * }
     */

    /*
     * ========================================================================
     * 7️⃣ METHODS OF EXCEPTION/THROWABLE
     * ========================================================================
     */
    
    /*
     * getMessage()        → Exception message
     * toString()          → Class name + message
     * printStackTrace()   → Full error trace
     * getStackTrace()     → Array of stack elements
     * getCause()          → Original exception (chaining)
     * getSuppressed()     → Suppressed exceptions (try-with-resources)
     * 
     * USAGE:
     * try {
     * } catch (Exception e) {
     *     e.getMessage();        // Get message
     *     e.printStackTrace();    // Print full trace
     *     e.getCause();         // Get original error
     * }
     */

    /*
     * ========================================================================
     * 8️⃣ TRY-WITH-RESOURCES (Java 7+) - AUTO CLOSE!
     * ========================================================================
     */
    
    /*
     * PEHLE (Manual):
     * FileReader reader = null;
     * try {
     *     reader = new FileReader("file.txt");
     *     // read
     * } finally {
     *     if (reader != null) reader.close();  // Manual! ❌
     * }
     * 
     * AB (Auto):
     * try (FileReader reader = new FileReader("file.txt")) {
     *     // read
     *     // reader automatically closes! ✅
     * } catch (IOException e) {
     *     // handle
     * }
     * 
     * MULTIPLE RESOURCES:
     * try (Resource1 r1 = new R1();
     *      Resource2 r2 = new R2()) {
     *     // Both auto-close!
     * }
     * 
     * BENEFIT:
     * ✅ Automatic closing
     * ✅ Cleaner code
     * ✅ Handles suppressed exceptions
     */

    /*
     * ========================================================================
     * 9️⃣ MULTI-CATCH BLOCK (Java 7+)
     * ========================================================================
     */
    
    /*
     * PEHLE (Repetition):
     * try {
     *     // code
     * } catch (IOException e) {
     *     handle();
     * } catch (SQLException e) {
     *     handle();  // Same code repeated!
     * }
     * 
     * AB (Clean):
     * try {
     *     // code
     * } catch (IOException | SQLException e) {
     *     handle();  // One catch for multiple!
     * }
     * 
     * RULE:
     * • Use | to separate exceptions
     * • All must be same level or unrelated
     * • Catch variable can use common methods only
     */

    /*
     * ========================================================================
     * 🔟 EXCEPTION CHAINING - PRESERVE CAUSE
     * ========================================================================
     */
    
    /*
     * WHY:
     * Original exception ka cause preserve karna
     * Debugging easy hona
     * 
     * PATTERN:
     * try {
     *     // original code
     * } catch (IOException e) {
     *     throw new CustomException("Context", e);  // Chain!
     * }
     * 
     * BENEFIT:
     * ✅ getCause() se original error pata chalega
     * ✅ printStackTrace() full chain dikhega
     * ✅ Debugging easy
     * 
     * CLASS:
     * class CustomException extends Exception {
     *     public CustomException(String msg, Throwable cause) {
     *         super(msg, cause);  // Chain karte huye constructor
     *     }
     * }
     */

    /*
     * ========================================================================
     * 1️⃣1️⃣ NESTED TRY-CATCH
     * ========================================================================
     */
    
    /*
     * STRUCTURE:
     * try {
     *     try {
     *         // Inner code
     *     } catch (Inner e) {
     *         // Inner handle
     *     }
     * } catch (Outer e) {
     *     // Outer handle
     * }
     * 
     * EXECUTION:
     * 1. Outer try
     * 2. Inner try
     * 3. Inner catch (if exception)
     * 4. Outer catch (if not caught)
     * 5. Continue
     */

    /*
     * ========================================================================
     * 1️⃣2️⃣ RETURN IN TRY-CATCH-FINALLY
     * ========================================================================
     */
    
    /*
     * ✅ FINALLY ALWAYS EXECUTES BEFORE RETURN:
     * 
     * static int test() {
     *     try {
     *         return 10;
     *     } finally {
     *         System.out.println("Finally");  // Executes!
     *     }
     * }
     * 
     * OUTPUT:
     * Finally
     * (Return 10)
     * 
     * RISKY (Don't Do):
     * static int test() {
     *     try {
     *         return 10;
     *     } finally {
     *         return 20;  // ❌ Return changed to 20!
     *     }
     * }
     * 
     * BAD PRACTICE!
     */

    /*
     * ========================================================================
     * 1️⃣3️⃣ SYNTAX RULES
     * ========================================================================
     */
    
    /*
     * ✅ VALID:
     * • try + catch
     * • try + finally
     * • try + catch + finally
     * • Multiple catch
     * • Multi-catch (|)
     * • try-with-resources
     * • Nested try-catch
     * 
     * ❌ INVALID:
     * • try alone (no catch/finally)
     * • Multiple finally
     * • return from finally (bad practice)
     * • catch without try
     * • finally without try
     */

    /*
     * ========================================================================
     * 1️⃣4️⃣ COMMON ERRORS & FIXES
     * ========================================================================
     */
    
    /*
     * ERROR 1: "Checked exception not caught"
     * ❌ public void read() {
     *        FileReader reader = new FileReader("file.txt");
     *    }
     * 
     * FIX:
     * ✅ public void read() throws IOException {
     *        FileReader reader = new FileReader("file.txt");
     *    }
     * 
     * OR:
     * ✅ public void read() {
     *        try {
     *            FileReader reader = new FileReader("file.txt");
     *        } catch (IOException e) {
     *            e.printStackTrace();
     *        }
     *    }
     * 
     * ERROR 2: "Unreachable catch block"
     * ❌ try {
     *    } catch (Exception e) {     // Catches all
     *    } catch (IOException e) {   // Never reaches!
     *    }
     * 
     * FIX:
     * ✅ try {
     *    } catch (IOException e) {    // Specific first
     *    } catch (Exception e) {      // General after
     *    }
     * 
     * ERROR 3: "try without catch or finally"
     * ❌ try {
     *        // code
     *    }
     * 
     * FIX:
     * ✅ try {
     *        // code
     *    } catch (Exception e) {
     *        // handle
     *    }
     * 
     * OR:
     * ✅ try {
     *        // code
     *    } finally {
     *        // cleanup
     *    }
     */

    /*
     * ========================================================================
     * 1️⃣5️⃣ EXAM CHEAT - 5 MOST IMPORTANT POINTS
     * ========================================================================
     */
    
    /*
     * 1️⃣ CHECKED EXCEPTION MUST BE HANDLED
     *    throw new Exception();  → ❌ Compile error (if not caught/thrown)
     *    throw new RuntimeException();  → ✅ OK
     * 
     * 2️⃣ FINALLY ALWAYS EXECUTES
     *    Chahe kuch bhi ho, finally zaroor chalega!
     *    Exception ho, na ho, return statement ho - sab me chalega!
     * 
     * 3️⃣ CATCH ORDER MATTERS
     *    Specific exception pehle, General exception baad me
     *    catch (IOException) → catch (Exception)
     * 
     * 4️⃣ TRY-WITH-RESOURCES AUTO CLOSES
     *    try (Resource r = new Resource()) { }
     *    r automatically close hoga!
     * 
     * 5️⃣ EXCEPTION HIERARCHY
     *    Throwable → Exception/Error
     *    Exception → Checked/RuntimeException
     *    RuntimeException → ArithmeticException, NullPointerException
     */

    /*
     * ========================================================================
     * 1️⃣6️⃣ ONE-LINER RULES (Ratta!)
     * ========================================================================
     */
    
    /*
     * 1. "Checked exception compiler check karta hai, handle zaroori"
     * 2. "Finally hamesha execute hota hai, chahe kuch bhi ho"
     * 3. "Specific exception pehle, general baad"
     * 4. "Try-with-resources auto-close karta hai"
     * 5. "Exception chaining se cause preserve hota hai"
     * 6. "Error ke liye handle na karo, system-level hai"
     * 7. "Throwable = Top of hierarchy, sirf info ke liye"
     * 8. "Custom exception = Business logic ke liye"
     * 9. "Multi-catch = Same handling logic ke liye"
     * 10. "Suppressed exception = Try-with-resources me"
     */

    /*
     * ========================================================================
     * 🎯 QUICK DECISION MAKER
     * ========================================================================
     */
    
    /*
     * Q: Compile-time error aayega?
     * A: Agar checked exception handle nahi kiya → YES
     * 
     * Q: Finally chalega?
     * A: HAMESHA (99.99% cases)
     * 
     * Q: Kaunsa exception catch karu pehle?
     * A: Most specific wala
     * 
     * Q: Try ke saath kya zaroori hai?
     * A: Catch YA finally (dono nahi to error)
     * 
     * Q: Custom exception checked ya unchecked?
     * A: Dono possible, requirement dekhkr decide karo
     * 
     * Q: Resource handle kaise?
     * A: Try-with-resources (Java 7+)
     * 
     * Q: Multiple exceptions same handling?
     * A: Multi-catch block (|)
     * 
     * Q: Original error trace chahiye?
     * A: Exception chaining (getCause())
     */

    public static void main(String[] args) {
        System.out.println("📋 QUICK REFERENCE - Exception Handling Cheat Sheet\n");
        System.out.println("═══════════════════════════════════════════════════\n");

        System.out.println("✅ USE CASES:\n");
        
        // Case 1: Checked Exception
        System.out.println("1. Checked Exception (Compiler forces):");
        System.out.println("   throw new Exception(); → Must catch or throws!\n");
        
        // Case 2: Finally
        System.out.println("2. Finally Block:");
        System.out.println("   Always executes, chahe exception ho ya na ho!\n");
        
        // Case 3: Multiple Catch
        System.out.println("3. Multiple Catch:");
        System.out.println("   Specific first, then general!\n");
        
        // Case 4: Try-With-Resources
        System.out.println("4. Try-With-Resources:");
        System.out.println("   try (Resource r = new R()) { }\n");
        
        // Case 5: Custom Exception
        System.out.println("5. Custom Exception:");
        System.out.println("   class MyEx extends Exception {}\n");

        System.out.println("═══════════════════════════════════════════════════");
        System.out.println("✅ Ab exam de do! 🚀");
    }
}

/*
 * ============================================================================
 * 📝 PRINT THIS & STICK ON WALL!
 * ============================================================================
 * 
 * EXCEPTION HIERARCHY:
 * 
 * Throwable (⭐ Root)
 * ├─ Exception (✅ Handle)
 * │  ├─ Checked (IOException, etc)
 * │  └─ Unchecked/RuntimeException (NPE, ArithmeticEx)
 * └─ Error (❌ Avoid)
 * 
 * CATCH ORDER:
 * 
 * catch (Specific)    ← First
 * catch (General)     ← Last
 * 
 * FINALLY RULE:
 * 
 * ALWAYS EXECUTES! ✅
 * (Exception ho ya na ho)
 * 
 * TRY-WITH-RESOURCES:
 * 
 * try (Resource r = new R()) {
 *     // Auto-close!
 * }
 * 
 * CHECKED vs UNCHECKED:
 * 
 * Checked    → Must handle (Compiler checks)
 * Unchecked  → Optional (No compiler check)
 * ============================================================================
 */

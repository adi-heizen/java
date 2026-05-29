/*
 * ============================================================================
 * 🔥 FINALLY BLOCK - Complete Guide
 * ============================================================================
 * 
 * CONCEPT:
 * finally = "Chahe kuch bhi ho, ye code chalega hi chalega!"
 * 
 * ============================================================================
 * PROBLEM KYA THI?
 * ============================================================================
 * 
 * Exception aane pe program ka flow suddenly change ho jata hai
 * Kabhi-kabhi method beech me exit ho jata hai
 * 
 * Real Example:
 * - File open kiya
 * - Exception aaya
 * - File close hone wala code SKIP HO GAYA! ❌ Ye problem hai!
 * 
 * ============================================================================
 * SOLUTION = finally block
 * ============================================================================
 * 
 * finally block ALWAYS execute hota hai:
 * ✅ Exception aaye ya na aaye
 * ✅ Catch match ho ya na ho
 * ✅ Return statement ho ya na ho
 * 
 * ============================================================================
 */

import java.io.*;

public class FinallyBlockDemo {

    // ===============================================================
    // CASE 1: Normal case - no exception
    // ===============================================================
    
    public static void case1_NoException() {
        System.out.println("\n--- CASE 1: No Exception ---");
        
        try {
            System.out.println("✅ Try block: Code execute hua");
        } catch (Exception e) {
            System.out.println("❌ Catch block: ye nahi chalega (exception nahi tha)");
        } finally {
            System.out.println("✅ Finally block: Ye DEFINITELY chalega! (cleanup)");
        }
        
        /*
         * OUTPUT:
         * ✅ Try block: Code execute hua
         * ✅ Finally block: Ye DEFINITELY chalega! (cleanup)
         */
    }

    // ===============================================================
    // CASE 2: Exception with matching catch
    // ===============================================================
    
    public static void case2_ExceptionMatched() {
        System.out.println("\n--- CASE 2: Exception Matched ---");
        
        try {
            System.out.println("✅ Try block: Ye chalega");
            int result = 10 / 0;  // Exception throw hoga!
        } catch (ArithmeticException e) {
            System.out.println("✅ Catch block: Exception pakdi gaya!");
        } finally {
            System.out.println("✅ Finally block: Ye BINA CONDITION ke chalega!");
        }
        
        /*
         * OUTPUT:
         * ✅ Try block: Ye chalega
         * ✅ Catch block: Exception pakdi gaya!
         * ✅ Finally block: Ye BINA CONDITION ke chalega!
         * 
         * Note: Finally block har case me execute hota hai!
         */
    }

    // ===============================================================
    // CASE 3: Exception without matching catch
    // ===============================================================
    
    public static void case3_NoMatchingCatch() {
        System.out.println("\n--- CASE 3: No Matching Catch ---");
        
        try {
            System.out.println("✅ Try block: Ye chalega");
            String str = null;
            str.length();  // NullPointerException throw hoga
        } catch (ArithmeticException e) {
            System.out.println("❌ Catch block: Match nahi hoga (NullPointerException hai)");
        } finally {
            System.out.println("✅ Finally block: Ye BINA EXCEPTION pakde bhi chalega!");
        }
        
        /*
         * OUTPUT:
         * ✅ Try block: Ye chalega
         * ✅ Finally block: Ye BINA EXCEPTION pakde bhi chalega!
         * Exception in thread "main" java.lang.NullPointerException
         * 
         * IMPORTANT: Finally chalega, phir exception throw hoga!
         */
    }

    // ===============================================================
    // CASE 4: Return statement with finally
    // ===============================================================
    
    public static int case4_ReturnWithFinally() {
        System.out.println("\n--- CASE 4: Return + Finally ---");
        
        try {
            System.out.println("✅ Try block: Ye chalega");
            return 10;  // Method yaha return hona chahta hai
        } finally {
            // IMPORTANT! Ye phir bhi chalega!
            System.out.println("✅ Finally block: Return hone se pehle ye zarur chalega!");
        }
        
        /*
         * OUTPUT:
         * ✅ Try block: Ye chalega
         * ✅ Finally block: Return hone se pehle ye zarur chalega!
         * (Return hoga 10)
         */
    }

    // ===============================================================
    // CASE 5: File handling - Real-life example
    // ===============================================================
    
    public static void case5_FileHandling() {
        System.out.println("\n--- CASE 5: File Handling Example ---");
        
        BufferedReader reader = null;
        
        try {
            System.out.println("✅ File open kiya");
            reader = new BufferedReader(new FileReader("nonexistent.txt"));
            
            String line = reader.readLine();
            System.out.println("Content: " + line);
            
        } catch (FileNotFoundException e) {
            System.out.println("❌ File nahi mila: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("❌ IO Error: " + e.getMessage());
        } finally {
            // IMPORTANT! File close karna zaroori hai!
            if (reader != null) {
                try {
                    reader.close();
                    System.out.println("✅ Finally block: File close kar diya!");
                } catch (IOException e) {
                    System.out.println("❌ Close karte time error: " + e.getMessage());
                }
            }
        }
        
        /*
         * IMPORTANT:
         * Chaahe file open hue ya nahi, chaahe error aaya ya nahi
         * Finally block DEFINITELY execute hoga
         * Ye FILE LEAKS rokne ke liye zaroori hai!
         */
    }

    // ===============================================================
    // CASE 6: Multiple catch blocks with finally
    // ===============================================================
    
    public static void case6_MultipleCatch() {
        System.out.println("\n--- CASE 6: Multiple Catch + Finally ---");
        
        try {
            int[] arr = {1, 2, 3};
            System.out.println("✅ Array: " + arr[5]);  // ArrayIndexOutOfBoundsException
            
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("✅ Catch 1: Array exception pakda!");
        } catch (NullPointerException e) {
            System.out.println("❌ Catch 2: Ye nahi chalega");
        } catch (Exception e) {
            System.out.println("❌ Catch 3: General exception");
        } finally {
            System.out.println("✅ Finally: Sab se last me ye chalega!");
        }
    }

    // ===============================================================
    // CASE 7: Finally with throw statement
    // ===============================================================
    
    public static void case7_FinallyWithThrow() {
        System.out.println("\n--- CASE 7: Finally with Throw ---");
        
        try {
            System.out.println("✅ Try block");
            throw new Exception("Try se throw!");
        } catch (Exception e) {
            System.out.println("✅ Catch: " + e.getMessage());
        } finally {
            System.out.println("✅ Finally: Ye zarur chalega!");
            // Agar yaha throw karte to naya exception propagate hoga
        }
    }

    // ===============================================================
    // CASE 8: Try-Finally (bina catch ke)
    // ===============================================================
    
    public static void case8_TryFinallyWithoutCatch() throws Exception {
        System.out.println("\n--- CASE 8: Try-Finally Without Catch ---");
        
        try {
            System.out.println("✅ Try block");
            throw new Exception("Koi bhi exception!");
        } finally {
            System.out.println("✅ Finally: Ye bhi chalega!");
            System.out.println("   (Uske baad exception propagate hoga)");
        }
        
        /*
         * IMPORTANT RULE:
         * Har try ke saath:
         * - Ya to catch hona chahiye
         * - Ya finally hona chahiye
         * - Ya dono
         * 
         * Akela try = SYNTAX ERROR!
         */
    }

    // ===============================================================
    // CASE 9: Nested try-finally
    // ===============================================================
    
    public static void case9_NestedTryFinally() {
        System.out.println("\n--- CASE 9: Nested Try-Finally ---");
        
        try {
            System.out.println("✅ Outer Try");
            try {
                System.out.println("  ✅ Inner Try");
                throw new Exception("Inner exception!");
            } finally {
                System.out.println("  ✅ Inner Finally");
            }
        } catch (Exception e) {
            System.out.println("✅ Outer Catch");
        } finally {
            System.out.println("✅ Outer Finally");
        }
        
        /*
         * OUTPUT ORDER:
         * ✅ Outer Try
         *   ✅ Inner Try
         *   ✅ Inner Finally (inner exception ke baad)
         * ✅ Outer Catch
         * ✅ Outer Finally
         */
    }

    // ===============================================================
    // IMPORTANT RULE 🎯
    // ===============================================================
    
    /*
     * ┌────────────────────────────────────────────────────────────┐
     * │ FINALLY EXECUTION ORDER:                                   │
     * │                                                            │
     * │ 1. Try block execute hota hai                              │
     * │ 2. Agar exception:                                         │
     * │    - Catch block execute hota hai (agar match)             │
     * │ 3. Agar return statement:                                  │
     * │    - Return execute hone se pehle                          │
     * │ 4. Finally ALWAYS execute hota hai                         │
     * │ 5. Phir program aage badhta hai                            │
     * │                                                            │
     * │ GUARANTEE: Finally 99.99% execute hota hai! ✅             │
     * │ (Sirf agar JVM crash ho to skip ho)                        │
     * └────────────────────────────────────────────────────────────┘
     */

    // ===============================================================
    // REAL-LIFE ANALOGY 😄
    // ===============================================================
    
    /*
     * 🏫 School ka scenario:
     * 
     * try {
     *     // Class chalti hai
     * } catch {
     *     // Agar teacher gauss ho gaya, substitute teacher
     * } finally {
     *     // Bell bajega (class chahe normal ho ya chaotic)
     * }
     * 
     * BELL (finally) ZARUR BAJEGA! 🔔
     */

    public static void main(String[] args) {
        System.out.println("🔥 FINALLY BLOCK - COMPLETE DEMO\n");
        System.out.println("=====================================\n");

        // Run all cases
        case1_NoException();
        case2_ExceptionMatched();
        case3_NoMatchingCatch();
        
        int result = case4_ReturnWithFinally();
        System.out.println("Returned value: " + result);
        
        case5_FileHandling();
        case6_MultipleCatch();
        case7_FinallyWithThrow();
        
        try {
            case8_TryFinallyWithoutCatch();
        } catch (Exception e) {
            System.out.println("✅ Main: Caught exception from case8");
        }
        
        case9_NestedTryFinally();

        System.out.println("\n=====================================");
        System.out.println("✅ Ab finally block bilkul clear hai! 🎉");
    }
}

/*
 * ============================================================================
 * 📝 YAAD RAKHNE WALI BAATEIN:
 * ============================================================================
 * 
 * 1. FINALLY GUARANTEED EXECUTION:
 *    • finally block HAMESHA execute hota hai (99.99% cases me)
 *    • Exception ho ya na ho
 *    • Return statement ho ya na ho
 *    • Catch match ho ya na ho
 * 
 * 2. EXECUTION SEQUENCE:
 *    1. Try block
 *    2. Catch block (agar exception aur match)
 *    3. Finally block (HAMESHA)
 *    4. Rest of program
 * 
 * 3. USE CASES:
 *    • File close karna (resource cleanup)
 *    • Database connection close karna
 *    • Lock release karna
 *    • Logging karna
 * 
 * 4. SYNTAX RULES:
 *    • Akela try = ERROR ❌
 *    • Try + catch = OK ✅
 *    • Try + finally = OK ✅
 *    • Try + catch + finally = OK ✅
 * 
 * ============================================================================
 * 🎯 EXAM QUESTIONS:
 * ============================================================================
 * Q1. Finally block kab execute hota hai?
 * A1. Hamesha, chahe exception aaye ya na aaye!
 * 
 * Q2. Agar return statement ho try me to finally chalega?
 * A2. Haan! Return se pehle finally zarur chalega!
 * 
 * Q3. Try ke bina finally ho sakta hai?
 * A3. Nahi! Try zaroori hai.
 * ============================================================================
 */

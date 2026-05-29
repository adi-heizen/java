/*
 * ============================================================================
 * 🔥 CHECKED vs UNCHECKED EXCEPTIONS - Complete Guide
 * ============================================================================
 * 
 * IMPORTANT: Isko pakka samaj lo - ye exam ka sabse important topic hai!
 * 
 * ============================================================================
 * CONCEPT: Kya difference hai?
 * ============================================================================
 * 
 * 1️⃣ CHECKED EXCEPTIONS:
 *    ➡️ Compiler FORCEFULLY check karta hai
 *    ➡️ Handle karna compulsory hai
 *    ➡️ Ya catch karo YA throws likho
 *    ➡️ Example: Exception, FileNotFoundException, ClassNotFoundException
 * 
 * 2️⃣ UNCHECKED EXCEPTIONS:
 *    ➡️ Compiler check nahi karta
 *    ➡️ Handle karna optional hai
 *    ➡️ Throws likhna zaroori nahi
 *    ➡️ Example: RuntimeException, ArithmeticException, NullPointerException
 * 
 * ============================================================================
 */

public class CheckedVsUnchecked {

    // ===============================================================
    // CASE 1: UNCHECKED EXCEPTION (Compiler ko care nahi! 😎)
    // ===============================================================
    
    /*
     * ye method compile hoga aur exception nahi hogi throws list me
     * KYUN? Kyunki ye RuntimeException hai - unchecked!
     */
    public static void uncheckedExceptionExample() {
        // Divide by zero - ArithmeticException (Unchecked)
        // ❌ Compiler ko problem nahi hoga
        // ❌ throws likhne ki zarurat nahi
        // ❌ catch karna optional hai
        
        int a = 10;
        int b = 0;
        
        // ye line exception throw karega runtime pe
        // but compiler will NOT complain
        try {
            int result = a / b;  // ArithmeticException aayega
            System.out.println("Result: " + result);
        } catch (ArithmeticException e) {
            System.out.println("❌ Oops! Division by zero nahi ho sakta!");
        }
    }

    // ===============================================================
    // CASE 2: CHECKED EXCEPTION (Compiler FORCE karega! ⚠️)
    // ===============================================================
    
    /*
     * ye method compile hona hai to throws likha padega
     * KYUN? Kyunki ye Exception class hai - checked!
     */
    public static void checkedExceptionExample() throws Exception {
        // Exception throw karna
        // ✅ Compiler ye dekh raha hai
        // ✅ throws likhna zaroori tha
        // ✅ catch karna ya throws likha padta
        
        throw new Exception("Ye ek checked exception hai!");
    }

    // ===============================================================
    // CASE 3: INCORRECT - Checked exception without handling
    // ===============================================================
    
    /*
     * YAHA ERROR AAYEGA! ❌
     * 
     * public static void wrongMethod() {
     *     throw new Exception("Error!");  // ❌ Compile error!
     * }
     * 
     * FIX:
     * Option 1: throws likho
     * Option 2: try-catch likho
     */

    // ===============================================================
    // CASE 4: CORRECT - Handle checked exception
    // ===============================================================
    
    public static void correctMethod1() {
        // ✅ OPTION 1: try-catch se handle karo
        try {
            throw new Exception("Main catch karunga!");
        } catch (Exception e) {
            System.out.println("✅ Exception caught: " + e.getMessage());
        }
    }

    public static void correctMethod2() throws Exception {
        // ✅ OPTION 2: throws likhkar pass karo
        throw new Exception("Main throws karunga, caller handle karega!");
    }

    // ===============================================================
    // CASE 5: RuntimeException without handling
    // ===============================================================
    
    public static void runtimeExceptionExample() {
        // ✅ ye valid hai - compiler complain nahi karega
        // RuntimeException unchecked hai
        // ❌ catch karna optional
        // ❌ throws likhna optional
        
        String str = null;
        // ye NullPointerException throw karega
        // but compiler ko problem nahi
        System.out.println(str.length());  // Runtime par crash!
    }

    // ===============================================================
    // CASE 6: ARRAY Index Out of Bounds (Unchecked)
    // ===============================================================
    
    public static void arrayExceptionExample() {
        // ✅ ye bhi unchecked exception hai
        int[] arr = {1, 2, 3};
        
        // ye ArrayIndexOutOfBoundsException throw karega
        // but compiler will NOT force handle karna
        try {
            System.out.println(arr[10]);  // Index 10 exist nahi karta!
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("❌ Array index out of bounds!");
        }
    }

    // ===============================================================
    // IMPORTANT RULE 🎯
    // ===============================================================
    
    /*
     * ┌─────────────────────────────────────────────────────┐
     * │ RULE: Har CHECKED exception ke liye do options:     │
     * │                                                     │
     * │ 1. Catch karo (try-catch se)                        │
     * │ 2. Throws likho (method signature me)               │
     * │                                                     │
     * │ Agar dono nahi kiye → COMPILE ERROR! ❌             │
     * │                                                     │
     * │ UNCHECKED ko kuch nahi karna zaroori - optional!    │
     * └─────────────────────────────────────────────────────┘
     */

    // ===============================================================
    // REAL-LIFE ANALOGY 😄
    // ===============================================================
    
    /*
     * 👨‍🏫 Teacher ke paas exam questions hote hain:
     * 
     * 1. COMPULSORY QUESTIONS (Checked Exception)
     *    ➡️ Attempt karna zaruri hai
     *    ➡️ Handle (solve) karna must
     *    ➡️ Skip kiya = 0 marks = FAIL ❌
     * 
     * 2. OPTIONAL QUESTIONS (Unchecked Exception)
     *    ➡️ Karna ya na karna - tumhara choice
     *    ➡️ Skip kiya = koi problem nahi ✅
     */

    public static void main(String[] args) {
        System.out.println("🔥 CHECKED vs UNCHECKED EXCEPTIONS\n");

        // ✅ Unchecked exception (compiler ko problem nahi)
        System.out.println("--- UNCHECKED EXCEPTION ---");
        uncheckedExceptionExample();

        // ✅ Checked exception (try-catch se handle)
        System.out.println("\n--- CHECKED EXCEPTION (Handled) ---");
        correctMethod1();

        // ✅ RuntimeException example
        System.out.println("\n--- RUNTIME EXCEPTION ---");
        try {
            runtimeExceptionExample();
        } catch (NullPointerException e) {
            System.out.println("❌ NullPointerException caught!");
        }

        // ✅ Array exception example
        System.out.println("\n--- ARRAY INDEX EXCEPTION ---");
        arrayExceptionExample();

        // ✅ Checked exception with throws
        System.out.println("\n--- CHECKED EXCEPTION (Throws) ---");
        try {
            correctMethod2();
        } catch (Exception e) {
            System.out.println("✅ Exception from correctMethod2: " + e.getMessage());
        }

        System.out.println("\n✅ Sabkuch samajh aa gaya! 🎉");
    }
}

/*
 * ============================================================================
 * 📝 YAAD RAKHNE WALI BAATEIN:
 * ============================================================================
 * 
 * 1. CHECKED EXCEPTIONS:
 *    • Exception class se extend hote hain
 *    • Compiler forcefully check karta hai
 *    • Handle ya throws - dono zaruri hai
 *    • Examples: IOException, FileNotFoundException, SQLException
 * 
 * 2. UNCHECKED EXCEPTIONS:
 *    • RuntimeException se extend hote hain
 *    • Compiler check nahi karta
 *    • Optional - handle karna ya na karna
 *    • Examples: ArithmeticException, NullPointerException, ArrayIndexOutOfBoundsException
 * 
 * 3. ERROR:
 *    • Throwable class se aate hain directly
 *    • System-level errors (OutOfMemoryError, StackOverflowError)
 *    • Handle karna zyada se zyada avoid karo
 * 
 * ============================================================================
 * 🎯 EXAM QUESTION:
 * ============================================================================
 * "Ek checked exception kya hota hai aur ye unchecked se kaise alag hai?"
 * 
 * Answer: Checked exception ka naam compiler forcefully check karta hai.
 * Agar handle nahi kiya (catch ya throws), to compile-time error aayega.
 * Unchecked exception runtime par aata hai aur compiler check nahi karta.
 * ============================================================================
 */

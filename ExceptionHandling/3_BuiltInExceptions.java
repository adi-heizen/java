/*
 * ============================================================================
 * 🔥 JAVA'S BUILT-IN EXCEPTIONS - Complete Guide
 * ============================================================================
 * 
 * Java me exceptions kb aate hain?
 * ➡️ Mostly java.lang package se aate hain
 * ➡️ Ye package automatically import hota hai
 * ➡️ Tumhe import likhna nahi padta
 * 
 * ============================================================================
 * MAIN CATEGORIES:
 * ============================================================================
 * 
 * 1. UNCHECKED EXCEPTIONS (RuntimeException se extend)
 *    ➡️ Compiler check nahi karta
 *    ➡️ throws likhna optional
 *    ➡️ Handle karna optional
 * 
 * 2. CHECKED EXCEPTIONS (Exception se extend)
 *    ➡️ Compiler check karta hai
 *    ➡️ throws likhna zaroori
 *    ➡️ Handle karna zaroori
 * 
 * 3. ERROR (Throwable se extend)
 *    ➡️ System-level problems
 *    ➡️ Handle avoid karo
 * 
 * ============================================================================
 */

public class BuiltInExceptions {

    // ===============================================================
    // 🟢 UNCHECKED EXCEPTIONS (RuntimeException subclasses)
    // ===============================================================
    
    // =========== 1. ArithmeticException ===========
    
    /*
     * Meaning: Arithmetic operation me error
     * Example: Divide by zero, modulo by zero
     * Type: UNCHECKED ✅ (handle optional)
     * Compiler: Check nahi karta
     */
    public static void arithmeticException_Demo() {
        System.out.println("\n--- ArithmeticException Demo ---");
        
        try {
            int a = 10;
            int b = 0;
            
            // ❌ Ye exception throw karega
            int result = a / b;
            System.out.println("Result: " + result);
            
        } catch (ArithmeticException e) {
            System.out.println("❌ Error: " + e.getMessage());
            System.out.println("   Matlab: Koi 0 se divide kar diya!");
        }
    }

    // =========== 2. NullPointerException ===========
    
    /*
     * Meaning: Null object pe operation
     * Example: null object ka method call karna
     * Type: UNCHECKED ✅ (handle optional)
     * Compiler: Check nahi karta
     */
    public static void nullPointerException_Demo() {
        System.out.println("\n--- NullPointerException Demo ---");
        
        try {
            String str = null;
            
            // ❌ Ye exception throw karega
            int length = str.length();
            System.out.println("Length: " + length);
            
        } catch (NullPointerException e) {
            System.out.println("❌ Error: " + e.getMessage());
            System.out.println("   Matlab: Null object pe kuch karne ki koshish!");
        }
    }

    // =========== 3. ArrayIndexOutOfBoundsException ===========
    
    /*
     * Meaning: Array index array ki limit se bahar hai
     * Example: 5 size array me index 10 access
     * Type: UNCHECKED ✅ (handle optional)
     * Compiler: Check nahi karta
     */
    public static void arrayIndexOutOfBoundsException_Demo() {
        System.out.println("\n--- ArrayIndexOutOfBoundsException Demo ---");
        
        try {
            int[] arr = {10, 20, 30};
            // Valid indices: 0, 1, 2
            // Invalid: 3 ya usse zyada
            
            // ❌ Ye exception throw karega
            System.out.println("Element: " + arr[10]);
            
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("❌ Error: " + e.getMessage());
            System.out.println("   Matlab: Array index limit cross ho gaya!");
        }
    }

    // =========== 4. IndexOutOfBoundsException ===========
    
    /*
     * Meaning: String, ArrayList ke liye index error
     * Example: String length 5 hai, index 10 access
     * Type: UNCHECKED ✅ (handle optional)
     * Compiler: Check nahi karta
     */
    public static void indexOutOfBoundsException_Demo() {
        System.out.println("\n--- IndexOutOfBoundsException Demo ---");
        
        try {
            String str = "Hello";  // Length 5
            
            // ❌ Ye exception throw karega
            char ch = str.charAt(10);
            System.out.println("Char: " + ch);
            
        } catch (IndexOutOfBoundsException e) {
            System.out.println("❌ Error: " + e.getMessage());
            System.out.println("   Matlab: String ke index se bahar gaya!");
        }
    }

    // =========== 5. NegativeArraySizeException ===========
    
    /*
     * Meaning: Array negative size se create karna
     * Example: new int[-5]
     * Type: UNCHECKED ✅ (handle optional)
     * Compiler: Check nahi karta
     */
    public static void negativeArraySizeException_Demo() {
        System.out.println("\n--- NegativeArraySizeException Demo ---");
        
        try {
            int size = -5;
            
            // ❌ Ye exception throw karega
            int[] arr = new int[size];
            System.out.println("Array created!");
            
        } catch (NegativeArraySizeException e) {
            System.out.println("❌ Error: " + e.getMessage());
            System.out.println("   Matlab: Negative size se array nahi ban sakta!");
        }
    }

    // =========== 6. IllegalArgumentException ===========
    
    /*
     * Meaning: Method ko galat argument pass
     * Example: Kisi method ko expected type ka argument nahi
     * Type: UNCHECKED ✅ (handle optional)
     * Compiler: Check nahi karta
     */
    public static void illegalArgumentException_Demo() {
        System.out.println("\n--- IllegalArgumentException Demo ---");
        
        try {
            // Custom method jo argument check karta hai
            setAge(-5);  // Negative age nahi chalega!
            
        } catch (IllegalArgumentException e) {
            System.out.println("❌ Error: " + e.getMessage());
            System.out.println("   Matlab: Galat argument pass kiya!");
        }
    }

    // Helper method for IllegalArgumentException
    public static void setAge(int age) {
        if (age < 0 || age > 150) {
            throw new IllegalArgumentException("Age must be between 0-150!");
        }
        System.out.println("Age set: " + age);
    }

    // =========== 7. ClassCastException ===========
    
    /*
     * Meaning: Object ko galat type me cast karna
     * Example: String object ko Integer me cast
     * Type: UNCHECKED ✅ (handle optional)
     * Compiler: Check nahi karta (runtime par pata chalta hai)
     */
    public static void classCastException_Demo() {
        System.out.println("\n--- ClassCastException Demo ---");
        
        try {
            Object obj = "Hello";  // ye ek String hai
            
            // ❌ Ye exception throw karega
            Integer num = (Integer) obj;  // String ko Integer me cast!
            System.out.println("Number: " + num);
            
        } catch (ClassCastException e) {
            System.out.println("❌ Error: " + e.getMessage());
            System.out.println("   Matlab: Galat type me cast kiya!");
        }
    }

    // ===============================================================
    // 🟡 CHECKED EXCEPTIONS (Exception se extend)
    // ===============================================================
    
    // =========== 1. ClassNotFoundException ===========
    
    /*
     * Meaning: Class nahi mili
     * Example: Reflection se class load karna, class nahi hai
     * Type: CHECKED ❌ (handle zaroori)
     * Compiler: Check karta hai
     */
    public static void classNotFoundException_Demo() throws ClassNotFoundException {
        System.out.println("\n--- ClassNotFoundException Demo ---");
        
        try {
            // Non-existent class load karne ki koshish
            Class.forName("com.example.NonExistentClass");
            System.out.println("Class loaded!");
            
        } catch (ClassNotFoundException e) {
            System.out.println("❌ Error: " + e.getMessage());
            System.out.println("   Matlab: Class nahi mila!");
            // Ya to throw karo ya handle karo
            throw e;  // Throws kiya
        }
    }

    // =========== 2. InstantiationException ===========
    
    /*
     * Meaning: Abstract class ya interface ka object nahi ban sakta
     * Example: new AbstractClass() - ERROR!
     * Type: CHECKED ❌ (handle zaroori)
     * Compiler: Check karta hai
     */
    public static void instantiationException_Demo() throws InstantiationException {
        System.out.println("\n--- InstantiationException Demo ---");
        
        try {
            // Abstract class se object create karne ki koshish
            Class<?> clazz = MyAbstractClass.class;
            MyAbstractClass obj = (MyAbstractClass) clazz.newInstance();
            
        } catch (InstantiationException e) {
            System.out.println("❌ Error: " + e.getMessage());
            System.out.println("   Matlab: Abstract class ka object nahi ban sakta!");
            throw e;
        } catch (IllegalAccessException e) {
            System.out.println("❌ Error: Access denied!");
        }
    }

    // Abstract class example
    abstract static class MyAbstractClass {
        abstract void test();
    }

    // =========== 3. NoSuchMethodException ===========
    
    /*
     * Meaning: Method exist nahi karta
     * Example: Reflection se non-existent method access
     * Type: CHECKED ❌ (handle zaroori)
     * Compiler: Check karta hai
     */
    public static void noSuchMethodException_Demo() throws NoSuchMethodException {
        System.out.println("\n--- NoSuchMethodException Demo ---");
        
        try {
            // Non-existent method access
            String.class.getMethod("nonExistentMethod");
            
        } catch (NoSuchMethodException e) {
            System.out.println("❌ Error: " + e.getMessage());
            System.out.println("   Matlab: Method nahi mila!");
            throw e;
        }
    }

    // =========== 4. IOException ===========
    
    /*
     * Meaning: Input/Output operation fail
     * Example: File read/write fail, network error
     * Type: CHECKED ❌ (handle zaroori)
     * Compiler: Check karta hai
     */
    public static void ioException_Demo() throws java.io.IOException {
        System.out.println("\n--- IOException Demo ---");
        
        try {
            // File read karte waqt
            java.io.FileReader reader = new java.io.FileReader("nonexistent.txt");
            
        } catch (java.io.IOException e) {
            System.out.println("❌ Error: " + e.getMessage());
            System.out.println("   Matlab: File operation fail!");
            throw e;
        }
    }

    // ===============================================================
    // 🔴 ERROR (Throwable se direct extend)
    // ===============================================================
    
    // =========== 1. OutOfMemoryError ===========
    
    /*
     * Meaning: Java ko memory nahi mila
     * Example: Bohot bada array create karna
     * Type: ERROR (Handle avoid karo)
     * Compiler: Check nahi karta
     * 
     * NOTE: Errors handle karna usually avoid karo
     * Kyunki system-level problem hai
     */
    public static void outOfMemoryError_Demo() {
        System.out.println("\n--- OutOfMemoryError Demo ---");
        
        try {
            // RISKY: Bohot bada array create karte hain
            // int[] arr = new int[Integer.MAX_VALUE];
            
            System.out.println("OutOfMemoryError example (commented out for safety)");
            System.out.println("   Matlab: JVM ko memory nahi mila!");
            
        } catch (OutOfMemoryError e) {
            System.out.println("❌ Error: Out of memory!");
        }
    }

    // =========== 2. StackOverflowError ===========
    
    /*
     * Meaning: Stack memory exhaust
     * Example: Infinite recursion
     * Type: ERROR (Handle avoid karo)
     * Compiler: Check nahi karta
     */
    public static void stackOverflowError_Demo() {
        System.out.println("\n--- StackOverflowError Demo ---");
        
        try {
            // recursion() function infinite loop karega
            // recursion(); // Commented for safety
            
            System.out.println("StackOverflowError example (commented out for safety)");
            System.out.println("   Matlab: Stack full ho gaya (infinite recursion)!");
            
        } catch (StackOverflowError e) {
            System.out.println("❌ Error: Stack overflow!");
        }
    }

    // Infinite recursion method (commented out)
    // public static void recursion() {
    //     recursion();  // Infinite loop!
    // }

    // ===============================================================
    // COMPARISON TABLE
    // ===============================================================
    
    /*
     * ┌──────────────────────────┬────────┬──────────┬────────────┐
     * │ Type                     │ Extend │ Compiler │ Handle     │
     * ├──────────────────────────┼────────┼──────────┼────────────┤
     * │ Unchecked Exception      │ Runtime│ ❌ No    │ Optional   │
     * │ Checked Exception        │ Exc    │ ✅ Yes   │ Compulsory │
     * │ Error                    │ Throw  │ ❌ No    │ Avoid      │
     * └──────────────────────────┴────────┴──────────┴────────────┘
     */

    // ===============================================================
    // HIERARCHY DIAGRAM
    // ===============================================================
    
    /*
     *                        Throwable
     *                       /         \
     *                    /               \
     *              Exception            Error
     *              /  |  \              (Skip)
     *            /    |    \
     *      Checked   Runtime
     *    Exceptions Exceptions
     *               (extends Exception)
     *
     * RuntimeException ke andar:
     *   - ArithmeticException
     *   - NullPointerException
     *   - ArrayIndexOutOfBoundsException
     *   - IllegalArgumentException
     *   - ClassCastException
     *   - etc.
     *
     * Exception ke andar (Checked):
     *   - IOException
     *   - ClassNotFoundException
     *   - SQLException
     *   - etc.
     */

    public static void main(String[] args) {
        System.out.println("🔥 JAVA'S BUILT-IN EXCEPTIONS\n");
        System.out.println("=====================================\n");

        System.out.println("🟢 UNCHECKED EXCEPTIONS (RuntimeException):");
        System.out.println("─────────────────────────────────────────");
        arithmeticException_Demo();
        nullPointerException_Demo();
        arrayIndexOutOfBoundsException_Demo();
        indexOutOfBoundsException_Demo();
        negativeArraySizeException_Demo();
        illegalArgumentException_Demo();
        classCastException_Demo();

        System.out.println("\n🟡 CHECKED EXCEPTIONS (Exception):");
        System.out.println("─────────────────────────────────────");
        try {
            classNotFoundException_Demo();
        } catch (ClassNotFoundException e) {
            System.out.println("✅ Caught: " + e.getClass().getName());
        }

        try {
            instantiationException_Demo();
        } catch (InstantiationException e) {
            System.out.println("✅ Caught: " + e.getClass().getName());
        }

        try {
            noSuchMethodException_Demo();
        } catch (NoSuchMethodException e) {
            System.out.println("✅ Caught: " + e.getClass().getName());
        }

        try {
            ioException_Demo();
        } catch (java.io.IOException e) {
            System.out.println("✅ Caught: " + e.getClass().getName());
        }

        System.out.println("\n🔴 ERROR (System-level):");
        System.out.println("───────────────────────");
        outOfMemoryError_Demo();
        stackOverflowError_Demo();

        System.out.println("\n=====================================");
        System.out.println("✅ Sab exceptions samajh aa gaye! 🎉");
    }
}

/*
 * ============================================================================
 * 📝 YAAD RAKHNE WALI BAATEIN:
 * ============================================================================
 * 
 * 1. UNCHECKED EXCEPTIONS (RuntimeException):
 *    • ArithmeticException - division/modulo by zero
 *    • NullPointerException - null object pe operation
 *    • ArrayIndexOutOfBoundsException - array index error
 *    • IllegalArgumentException - wrong argument
 *    • ClassCastException - invalid type casting
 * 
 * 2. CHECKED EXCEPTIONS (Exception):
 *    • ClassNotFoundException - class not found
 *    • InstantiationException - abstract class object
 *    • NoSuchMethodException - method not found
 *    • IOException - file/network error
 *    • SQLException - database error
 * 
 * 3. ERROR (Throwable):
 *    • OutOfMemoryError - memory exhaust
 *    • StackOverflowError - stack exhaust
 *    • Handle avoid karo!
 * 
 * ============================================================================
 * 🎯 EXAM QUESTIONS:
 * ============================================================================
 * Q1. ArithmeticException checked ya unchecked?
 * A1. Unchecked! RuntimeException se extend.
 * 
 * Q2. IOException handle karna zaroori?
 * A2. Haan! Checked exception hai.
 * 
 * Q3. Error ko kyu handle avoid karte hain?
 * A3. Kyunki ye system-level problems hain, handle nahi ho sakte.
 * ============================================================================
 */

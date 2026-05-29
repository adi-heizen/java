/*
 * ============================================================================
 * 🔥 CUSTOM EXCEPTIONS - Khud ka exception banana!
 * ============================================================================
 * 
 * CONCEPT:
 * Java ke built-in exceptions kaafi hain, lekin kabhi tumhe
 * khud ka exception banana padta hai!
 * 
 * Example:
 * "Agar age negative hai to InvalidAgeException throw karo!"
 * "Agar amount zero hai to InsufficientFundsException throw karo!"
 * 
 * ============================================================================
 * HOW TO CREATE?
 * ============================================================================
 * 
 * Step 1: Exception class ko extend karo
 *         class MyException extends Exception {}
 * 
 * Step 2: Constructor me super() call karo
 *         super(message)
 * 
 * Step 3: Use karo ja!
 *         throw new MyException("message");
 * 
 * ============================================================================
 */

// ===============================================================
// CUSTOM EXCEPTION #1: Simple checked exception
// ===============================================================

/*
 * CONCEPT:
 * Jab age negative ho to ye exception throw karna
 * 
 * FEATURES:
 * - Exception extend karta hai (Checked exception)
 * - Message pass kar sakte ho
 * - Throwable ke methods available
 */
class InvalidAgeException extends Exception {
    
    // Constructor 1: Simple message
    public InvalidAgeException(String message) {
        super(message);
        /*
         * super() call:
         * ➡️ Parent Exception class ko initialize karega
         * ➡️ Message set karega
         * ➡️ toString() method properly kaam karega
         */
    }

    // Constructor 2: Message + cause
    public InvalidAgeException(String message, Throwable cause) {
        super(message, cause);
        /*
         * Agar chain of exceptions ho:
         * Exception A → Exception B → Exception C
         * Cause se pata chalta hai kya original problem tha!
         */
    }

    // Constructor 3: No-arg constructor
    public InvalidAgeException() {
        super("Invalid age!");
    }

    // Custom method (optional)
    public String getErrorCode() {
        return "AGE_INVALID_001";
    }
}

// ===============================================================
// CUSTOM EXCEPTION #2: Unchecked exception (RuntimeException)
// ===============================================================

/*
 * CONCEPT:
 * Jab insufficient funds ho to ye exception throw karna
 * 
 * FEATURES:
 * - RuntimeException extend karta hai (Unchecked exception)
 * - Handle karna optional
 * - Bank applications me common
 */
class InsufficientFundsException extends RuntimeException {
    
    private double requiredAmount;
    private double availableAmount;

    // Constructor with details
    public InsufficientFundsException(double required, double available) {
        super("Insufficient funds! Required: " + required + 
              ", Available: " + available);
        this.requiredAmount = required;
        this.availableAmount = available;
    }

    // Getters
    public double getRequiredAmount() {
        return requiredAmount;
    }

    public double getAvailableAmount() {
        return availableAmount;
    }

    public double getShortfallAmount() {
        return requiredAmount - availableAmount;
    }
}

// ===============================================================
// CUSTOM EXCEPTION #3: Business logic exception
// ===============================================================

/*
 * CONCEPT:
 * Jab koi business rule violate ho
 * 
 * FEATURES:
 * - Checked exception
 * - Custom fields for detailed info
 * - Real-world applications me use hota hai
 */
class InvalidTransactionException extends Exception {
    
    private String transactionId;
    private String reason;
    private long timestamp;

    public InvalidTransactionException(String transactionId, String reason) {
        super("Transaction " + transactionId + " failed: " + reason);
        this.transactionId = transactionId;
        this.reason = reason;
        this.timestamp = System.currentTimeMillis();
    }

    // Getters
    public String getTransactionId() {
        return transactionId;
    }

    public String getReason() {
        return reason;
    }

    public long getTimestamp() {
        return timestamp;
    }
}

// ===============================================================
// CUSTOM EXCEPTION #4: Nested/Chained exception
// ===============================================================

/*
 * CONCEPT:
 * Jab ek exception dusre exception se generate ho
 * 
 * FEATURES:
 * - Cause chain maintain karta hai
 * - Root cause pata chalta hai
 * - Debugging easy hota hai
 */
class DataProcessingException extends Exception {
    
    public DataProcessingException(String message, Throwable cause) {
        super(message, cause);
        /*
         * Agar original exception IOException tha
         * Ab wo cause ban gaya
         * 
         * Stack trace me dono exceptions dikhenge:
         * DataProcessingException
         *   Caused by: IOException
         */
    }

    public DataProcessingException(String message) {
        super(message);
    }
}

// ===============================================================
// PRACTICAL EXAMPLE: Bank Application
// ===============================================================

class BankAccount {
    private String accountNumber;
    private double balance;
    private String accountHolder;

    public BankAccount(String accountNumber, String accountHolder, double initialBalance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = initialBalance;
    }

    // Method that throws custom checked exception
    public void validateAge(int age) throws InvalidAgeException {
        /*
         * Checked exception:
         * ✅ Compiler check karega
         * ✅ Caller ko handle karna padega
         * ✅ throws likhna zaroori
         */
        
        if (age < 0 || age > 150) {
            throw new InvalidAgeException("Age must be between 0-150, got: " + age);
        }
        System.out.println("✅ Age valid: " + age);
    }

    // Method that throws custom unchecked exception
    public void withdraw(double amount) throws InsufficientFundsException {
        /*
         * Unchecked exception:
         * ❌ Compiler check nahi karega
         * ❌ Handle karna optional
         * ❌ throws likhna optional (good practice hota hai)
         */
        
        if (amount > balance) {
            throw new InsufficientFundsException(amount, balance);
        }
        balance -= amount;
        System.out.println("✅ Withdrawn: " + amount + ", Balance: " + balance);
    }

    // Method with custom business exception
    public void transfer(double amount, BankAccount receiver) 
            throws InvalidTransactionException {
        
        String transactionId = "TXN_" + System.currentTimeMillis();
        
        try {
            if (amount <= 0) {
                throw new InvalidTransactionException(transactionId, 
                    "Amount must be positive");
            }
            
            if (amount > balance) {
                throw new InvalidTransactionException(transactionId,
                    "Insufficient funds");
            }
            
            this.balance -= amount;
            receiver.balance += amount;
            
            System.out.println("✅ Transfer successful!");
            System.out.println("   Transaction ID: " + transactionId);
            System.out.println("   Amount: " + amount);
            
        } catch (InvalidTransactionException e) {
            System.out.println("❌ Transaction failed: " + e.getReason());
            throw e;  // Re-throw
        }
    }

    public double getBalance() {
        return balance;
    }
}

// ===============================================================
// MAIN CLASS - Demo
// ===============================================================

public class CustomExceptions {

    public static void main(String[] args) {
        System.out.println("🔥 CUSTOM EXCEPTIONS - Complete Guide\n");
        System.out.println("=====================================\n");

        // =========== Demo 1: Checked Exception ===========
        System.out.println("--- Demo 1: Checked Exception (InvalidAgeException) ---");
        demonstrateCheckedCustomException();

        // =========== Demo 2: Unchecked Exception ===========
        System.out.println("\n--- Demo 2: Unchecked Exception (InsufficientFundsException) ---");
        demonstrateUncheckedCustomException();

        // =========== Demo 3: Business Exception ===========
        System.out.println("\n--- Demo 3: Business Exception (InvalidTransactionException) ---");
        demonstrateBusinessException();

        // =========== Demo 4: Chained Exception ===========
        System.out.println("\n--- Demo 4: Chained Exception ---");
        demonstrateChainedException();

        // =========== Demo 5: Real-world Bank Example ===========
        System.out.println("\n--- Demo 5: Real-world Bank Example ---");
        demonstrateBankApplication();

        System.out.println("\n=====================================");
        System.out.println("✅ Custom exceptions ab clear hain! 🎉");
    }

    // =========== Demo Methods ===========

    private static void demonstrateCheckedCustomException() {
        /*
         * Checked exception:
         * ✅ Compiler check karega
         * ✅ Handle karna zaroori
         */
        
        try {
            validateAge(25);  // Valid
            validateAge(-5);  // Invalid - exception aayega
            
        } catch (InvalidAgeException e) {
            System.out.println("❌ Caught: " + e.getMessage());
            System.out.println("   Error Code: " + e.getErrorCode());
            e.printStackTrace();
        }
    }

    private static void validateAge(int age) throws InvalidAgeException {
        if (age < 0 || age > 150) {
            throw new InvalidAgeException("Age must be between 0-150, got: " + age);
        }
        System.out.println("✅ Valid age: " + age);
    }

    private static void demonstrateUncheckedCustomException() {
        /*
         * Unchecked exception:
         * ❌ Compiler check nahi karega
         * ❌ Handle optional
         * But good practice: handle karo!
         */
        
        try {
            double required = 1000;
            double available = 500;
            
            if (available < required) {
                throw new InsufficientFundsException(required, available);
            }
            
        } catch (InsufficientFundsException e) {
            System.out.println("❌ Caught: " + e.getMessage());
            System.out.println("   Shortfall: " + e.getShortfallAmount());
        }
    }

    private static void demonstrateBusinessException() {
        /*
         * Business exception:
         * Custom fields se detailed info mil sakta hai
         */
        
        BankAccount account1 = new BankAccount("ACC001", "John", 5000);
        BankAccount account2 = new BankAccount("ACC002", "Jane", 3000);
        
        try {
            account1.transfer(-100, account2);  // Invalid amount
        } catch (InvalidTransactionException e) {
            System.out.println("❌ Caught: " + e.getMessage());
            System.out.println("   Transaction ID: " + e.getTransactionId());
            System.out.println("   Reason: " + e.getReason());
        }
    }

    private static void demonstrateChainedException() {
        /*
         * Chained exception:
         * Original exception ka cause store hota hai
         */
        
        try {
            try {
                // Original exception
                throw new java.io.IOException("File not found!");
            } catch (java.io.IOException e) {
                // Chain karte huye naya exception
                throw new DataProcessingException("Failed to process file", e);
            }
        } catch (DataProcessingException e) {
            System.out.println("❌ Caught: " + e.getMessage());
            
            // Original cause pata chalta hai
            Throwable cause = e.getCause();
            System.out.println("   Original cause: " + cause);
            System.out.println("   Cause message: " + cause.getMessage());
        }
    }

    private static void demonstrateBankApplication() {
        System.out.println("✅ Bank Application Demo:\n");
        
        try {
            // Create accounts
            BankAccount john = new BankAccount("ACC001", "John", 5000);
            BankAccount jane = new BankAccount("ACC002", "Jane", 2000);
            
            System.out.println("John's balance: " + john.getBalance());
            System.out.println("Jane's balance: " + jane.getBalance());
            
            // Valid transfer
            System.out.println("\n1️⃣ Valid transfer:");
            john.transfer(1000, jane);
            
            System.out.println("John's balance: " + john.getBalance());
            System.out.println("Jane's balance: " + jane.getBalance());
            
            // Invalid transfer (insufficient funds)
            System.out.println("\n2️⃣ Invalid transfer (insufficient funds):");
            john.transfer(10000, jane);
            
        } catch (InvalidTransactionException e) {
            System.out.println("❌ Transaction failed!");
        }
    }
}

/*
 * ============================================================================
 * 📝 IMPORTANT POINTS:
 * ============================================================================
 * 
 * 1. HOW TO CREATE CUSTOM EXCEPTION:
 *    a) Checked: extends Exception
 *    b) Unchecked: extends RuntimeException
 * 
 * 2. CONSTRUCTOR:
 *    - super(message) call karo
 *    - Multiple constructors ban sakti hain
 *    - Custom fields add kar sakte ho
 * 
 * 3. METHODS AVAILABLE:
 *    - getMessage() - exception message
 *    - getCause() - chained exception
 *    - printStackTrace() - full trace
 *    - toString() - string representation
 * 
 * 4. WHEN TO USE:
 *    - Business logic specific exceptions
 *    - Custom validation rules
 *    - Clear error messages
 *    - Better error handling
 * 
 * 5. GOOD PRACTICES:
 *    ✅ Meaningful names (InvalidAgeException)
 *    ✅ Inherit correct type (Checked/Unchecked)
 *    ✅ Add custom fields for details
 *    ✅ Provide multiple constructors
 *    ✅ Use in appropriate places
 * 
 * ============================================================================
 * 🎯 EXAM QUESTIONS:
 * ============================================================================
 * Q1. Custom exception kaise create karte hain?
 * A1. Exception ya RuntimeException ko extend karo.
 * 
 * Q2. Super() call kyu zaroori hai?
 * A2. Parent class initialize karne ke liye.
 * 
 * Q3. Checked custom exception kab throw hoga?
 * A3. Jab compiler check karega aur condition violate ho.
 * ============================================================================
 */

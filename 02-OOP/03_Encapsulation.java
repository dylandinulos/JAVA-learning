/**
 * LESSON 3: Encapsulation
 * 
 * Encapsulation = bundling data (attributes) and methods together
 * + hiding implementation details
 * + controlling access via getters/setters
 */

public class EncapsulationExample {
    
    public static void main(String[] args) {
        
        System.out.println("=== ENCAPSULATION EXAMPLE ===\n");
        
        // Create BankAccount with encapsulated data
        BankAccount account = new BankAccount("Alice", 1000);
        
        System.out.println("Account holder: " + account.getHolderName());
        System.out.println("Balance: $" + account.getBalance());
        
        
        // DEPOSIT
        System.out.println("\nDepositing $500...");
        account.deposit(500);
        System.out.println("New balance: $" + account.getBalance());
        
        
        // WITHDRAW
        System.out.println("\nWithdrawing $200...");
        account.withdraw(200);
        System.out.println("New balance: $" + account.getBalance());
        
        
        // TRY INVALID OPERATIONS
        System.out.println("\nTrying invalid operations:");
        
        // Can't withdraw more than balance
        account.withdraw(2000);
        System.out.println("Balance: $" + account.getBalance());
        
        // Can't deposit negative amount
        account.deposit(-100);
        System.out.println("Balance: $" + account.getBalance());
        
        
        // Student grade example
        System.out.println("\n=== STUDENT GRADE EXAMPLE ===");
        StudentGrade student = new StudentGrade(\"Bob\", 92);
        System.out.println(student.getName() + \" grade: \" + student.getGrade());
        
        // Set valid grade
        student.setGrade(85);
        System.out.println(\"Updated grade: \" + student.getGrade());
        
        // Try invalid grade (this is prevented)
        student.setGrade(150);
        System.out.println(\"Attempted invalid grade 150: \" + student.getGrade());
    }
}

/**
 * ENCAPSULATED CLASS
 * Data is private, access is controlled through public methods
 */
class BankAccount {
    
    // PRIVATE ATTRIBUTES - cannot be accessed directly from outside
    private String holderName;
    private double balance;
    
    // CONSTRUCTOR
    public BankAccount(String holderName, double initialBalance) {
        this.holderName = holderName;
        this.balance = initialBalance;
    }
    
    // PUBLIC GETTER - read-only access to private data
    public String getHolderName() {
        return holderName;
    }
    
    public double getBalance() {
        return balance;
    }
    
    // PUBLIC SETTER - controlled access to modify private data
    public void setHolderName(String name) {
        if (name != null && !name.isEmpty()) {
            this.holderName = name;
        }
    }
    
    // BUSINESS LOGIC METHODS
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println(\"Deposited: $\" + amount);
        } else {
            System.out.println(\"Invalid deposit amount!\");
        }
    }
    
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println(\"Withdrawn: $\" + amount);
        } else if (amount > balance) {
            System.out.println(\"Insufficient funds!\");
        } else {
            System.out.println(\"Invalid withdrawal amount!\");
        }
    }
}

/**
 * Another encapsulation example with grade validation
 */
class StudentGrade {
    
    private String name;
    private int grade;
    
    public StudentGrade(String name, int grade) {
        this.name = name;
        setGrade(grade); // Use setter for validation
    }
    
    public String getName() {
        return name;
    }
    
    public int getGrade() {
        return grade;
    }
    
    // Setter with validation
    public void setGrade(int grade) {
        if (grade >= 0 && grade <= 100) {
            this.grade = grade;
        } else {
            System.out.println(\"Invalid grade! Must be 0-100.\");
        }
    }
}

/*
 * ENCAPSULATION PRINCIPLES:
 * 
 * 1. DATA HIDING
 *    - Make attributes private
 *    - Only accessible through public methods
 * 
 * 2. PUBLIC GETTERS
 *    - Allow reading private data
 *    - Read-only access
 * 
 * 3. PUBLIC SETTERS
 *    - Allow modifying private data
 *    - Can add validation
 * 
 * 4. BUSINESS LOGIC
 *    - Methods that validate and process operations
 *    - Ensure data consistency
 * 
 * BENEFITS:
 * ✓ Data protection - prevents invalid states
 * ✓ Validation - ensures data integrity
 * ✓ Flexibility - change implementation without breaking code
 * ✓ Control - define exactly how data is accessed
 * ✓ Maintainability - easier to modify code safely
 * 
 * EXAMPLE WITHOUT ENCAPSULATION (BAD):
 * account.balance = -5000; // Invalid!
 * 
 * EXAMPLE WITH ENCAPSULATION (GOOD):
 * account.withdraw(5000); // Validated and controlled
 * 
 * NAMING CONVENTION FOR GETTERS/SETTERS:
 * private int age;
 * - Getter: getAge() { return age; }
 * - Setter: setAge(int age) { this.age = age; }
 * 
 * For boolean:
 * private boolean active;
 * - Getter: isActive() { return active; }
 * - Setter: setActive(boolean active) { this.active = active; }
 */

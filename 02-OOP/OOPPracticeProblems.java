/**
 * PRACTICE PROBLEMS - OOP Level
 * 
 * Solve these to practice Object-Oriented Programming concepts
 */

/*
 * PROBLEM 1: Bank Account Class
 * 
 * Create a BankAccount class with:
 * - Private attributes: accountNumber (String), balance (double)
 * - Constructor to initialize both
 * - getBalance() method
 * - deposit(amount) method with validation
 * - withdraw(amount) method with validation
 * - transferTo(BankAccount recipient, amount) method
 * 
 * Test in main method with at least 2 accounts
 */


/*
 * PROBLEM 2: Shape Hierarchy
 * 
 * Create:
 * - Shape abstract class with abstract getArea() and getPerimeter()
 * - Square class extending Shape
 * - Circle class extending Shape
 * - Rectangle class extending Shape
 * 
 * Create objects of each shape and calculate total area and perimeter
 * Use polymorphism with an array of shapes
 */


/*
 * PROBLEM 3: School System
 * 
 * Create:
 * - Person abstract class with name and age
 * - Student class extending Person with studentID and GPA
 * - Teacher class extending Person with employeeID and subject
 * - Implement displayInfo() for each
 * 
 * Create array of students and teachers
 * Display info for all people
 */


/*
 * PROBLEM 4: Payment Processing Interface
 * 
 * Create PaymentMethod interface with:
 * - processPayment(amount) method
 * - getTransactionID() method
 * 
 * Implement with:
 * - CreditCard class
 * - DebitCard class  
 * - PayPal class
 * 
 * Process multiple payments using polymorphism
 */


/*
 * PROBLEM 5: Employee Management
 * 
 * Create Employee class with:
 * - Private: name, employeeID, salary
 * - Getters and setters with validation
 * - calculateBonus() method (salary * 0.1)
 * - giveBenefit(benefit amount) method
 * 
 * Create Manager subclass extending Employee with:
 * - department
 * - getTeamSize() method
 * 
 * Override calculateBonus() to give 20% instead of 10%
 */


/*
 * SOLUTION TEMPLATE FOR PROBLEM 1:
 * 
 * public class BankAccount {
 *     private String accountNumber;
 *     private double balance;
 *     
 *     public BankAccount(String accountNumber, double initialBalance) {
 *         this.accountNumber = accountNumber;
 *         this.balance = initialBalance;
 *     }
 *     
 *     public double getBalance() {
 *         return balance;
 *     }
 *     
 *     public void deposit(double amount) {
 *         if (amount > 0) {
 *             balance += amount;
 *             System.out.println(\"Deposited: \" + amount);
 *         }
 *     }
 *     
 *     public void withdraw(double amount) {
 *         if (amount > 0 && amount <= balance) {
 *             balance -= amount;
 *             System.out.println(\"Withdrawn: \" + amount);
 *         } else {
 *             System.out.println(\"Insufficient funds\");
 *         }
 *     }
 *     
 *     public void transferTo(BankAccount recipient, double amount) {
 *         if (amount > 0 && amount <= balance) {
 *             this.balance -= amount;
 *             recipient.balance += amount;
 *             System.out.println(\"Transferred: \" + amount);
 *         }
 *     }
 * }
 */

/**
 * PRACTICE PROBLEMS - Basics Level
 * 
 * Solve these problems to reinforce what you've learned
 * Solutions are at the bottom (commented out)
 */

public class BasicsPracticeProblems {
    
    public static void main(String[] args) {
        
        // PROBLEM 1: Calculate temperature conversion
        System.out.println("=== PROBLEM 1: Celsius to Fahrenheit ===");
        // Formula: F = (C * 9/5) + 32
        // Convert 25 Celsius to Fahrenheit
        double celsius = 25;
        // TODO: Calculate and print Fahrenheit temperature
        
        
        // PROBLEM 2: Simple calculator
        System.out.println("\n=== PROBLEM 2: Simple Calculator ===");
        // Perform all arithmetic operations on 20 and 5
        // Print: 20 + 5 = 25, 20 - 5 = 15, etc.
        
        
        // PROBLEM 3: Grade calculator
        System.out.println("\n=== PROBLEM 3: Grade Calculator ===");
        // Given scores: 85, 92, 78, 88, 95
        // Calculate average and print letter grade
        // A: 90+, B: 80+, C: 70+, D: 60+, F: below 60
        
        
        // PROBLEM 4: Count digits
        System.out.println("\n=== PROBLEM 4: Count Digits ===");
        // Count how many times digit 3 appears in 3333733
        // Expected output: 6 times (or 5, depending on interpretation)
        
        
        // PROBLEM 5: Print pattern
        System.out.println("\n=== PROBLEM 5: Print Triangle Pattern ===");
        // Print this pattern:
        // *
        // **
        // ***
        // ****
        // *****
        
        
        // PROBLEM 6: Find min and max
        System.out.println("\n=== PROBLEM 6: Find Min and Max ===");
        // From array {45, 23, 67, 12, 89, 34}, find min and max
        // Print: "Min: 12, Max: 89"
        
        
        // PROBLEM 7: Palindrome check
        System.out.println("\n=== PROBLEM 7: Check if Number is Palindrome ===");
        // Check if 12321 is a palindrome (reads same forwards and backwards)
        // Expected output: true
        
        
        // PROBLEM 8: Sum of even numbers
        System.out.println("\n=== PROBLEM 8: Sum of Even Numbers ===");
        // Sum all even numbers from 1 to 50
        // Expected output: 650
        
        
        // PROBLEM 9: Multiplication multiplication table
        System.out.println("\n=== PROBLEM 9: 7 Times Table ===");
        // Print multiplication table for 7 (7*1 through 7*10)
        
        
        // PROBLEM 10: Simple interest
        System.out.println("\n=== PROBLEM 10: Calculate Simple Interest ===");
        // Principal = 1000, Rate = 5% per year, Time = 3 years
        // Formula: SI = (P * R * T) / 100
        // Calculate and print simple interest
    }
}

/*
 * ============= SOLUTIONS =============
 * 
 * PROBLEM 1 SOLUTION:
 * double fahrenheit = (celsius * 9/5) + 32;
 * System.out.println(celsius + "C = " + fahrenheit + "F");
 * Output: 25.0C = 77.0F
 * 
 * 
 * PROBLEM 2 SOLUTION:
 * int x = 20, y = 5;
 * System.out.println(x + " + " + y + " = " + (x + y));
 * System.out.println(x + " - " + y + " = " + (x - y));
 * System.out.println(x + " * " + y + " = " + (x * y));
 * System.out.println(x + " / " + y + " = " + (x / y));
 * System.out.println(x + " % " + y + " = " + (x % y));
 * 
 * 
 * PROBLEM 3 SOLUTION:
 * int[] scores = {85, 92, 78, 88, 95};
 * int sum = 0;
 * for (int score : scores) {
 *     sum += score;
 * }
 * double average = sum / (double) scores.length;
 * 
 * String grade;
 * if (average >= 90) grade = "A";
 * else if (average >= 80) grade = "B";
 * else if (average >= 70) grade = "C";
 * else if (average >= 60) grade = "D";
 * else grade = "F";
 * 
 * System.out.println("Average: " + average + ", Grade: " + grade);
 * Output: Average: 87.6, Grade: B
 * 
 * 
 * PROBLEM 4 SOLUTION:
 * int number = 3333733;
 * int count = 0;
 * while (number > 0) {
 *     if (number % 10 == 3) {
 *         count++;
 *     }
 *     number /= 10;
 * }
 * System.out.println("Digit 3 appears " + count + " times");
 * Output: Digit 3 appears 6 times
 * 
 * 
 * PROBLEM 5 SOLUTION:
 * for (int i = 1; i <= 5; i++) {
 *     for (int j = 0; j < i; j++) {
 *         System.out.print("*");
 *     }
 *     System.out.println();
 * }
 * 
 * 
 * PROBLEM 6 SOLUTION:
 * int[] arr = {45, 23, 67, 12, 89, 34};
 * int min = arr[0], max = arr[0];
 * for (int num : arr) {
 *     if (num < min) min = num;
 *     if (num > max) max = num;
 * }
 * System.out.println("Min: " + min + ", Max: " + max);
 * Output: Min: 12, Max: 89
 * 
 * 
 * PROBLEM 7 SOLUTION:
 * int original = 12321;
 * int number = original;
 * int reversed = 0;
 * while (number > 0) {
 *     reversed = reversed * 10 + (number % 10);
 *     number /= 10;
 * }
 * System.out.println(original + " is palindrome: " + (original == reversed));
 * Output: 12321 is palindrome: true
 * 
 * 
 * PROBLEM 8 SOLUTION:
 * int sum = 0;
 * for (int i = 1; i <= 50; i++) {
 *     if (i % 2 == 0) {
 *         sum += i;
 *     }
 * }
 * System.out.println("Sum of even numbers: " + sum);
 * Output: Sum of even numbers: 650
 * 
 * 
 * PROBLEM 9 SOLUTION:
 * for (int i = 1; i <= 10; i++) {
 *     System.out.println("7 * " + i + " = " + (7 * i));
 * }
 * 
 * 
 * PROBLEM 10 SOLUTION:
 * double principal = 1000;
 * double rate = 5;
 * double time = 3;
 * double simpleInterest = (principal * rate * time) / 100;
 * System.out.println("Simple Interest: " + simpleInterest);
 * Output: Simple Interest: 150.0
 */

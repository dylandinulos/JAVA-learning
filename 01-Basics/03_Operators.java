/**
 * LESSON 3: Operators
 * 
 * Operators perform operations on variables and values
 */

public class Operators {
    
    public static void main(String[] args) {
        
        // ARITHMETIC OPERATORS
        System.out.println("=== ARITHMETIC OPERATORS ===");
        int a = 10, b = 3;
        
        System.out.println("a = " + a + ", b = " + b);
        System.out.println("Addition: " + (a + b));        // 13
        System.out.println("Subtraction: " + (a - b));     // 7
        System.out.println("Multiplication: " + (a * b));  // 30
        System.out.println("Division: " + (a / b));        // 3 (integer division)
        System.out.println("Modulus (remainder): " + (a % b)); // 1
        
        
        // ASSIGNMENT OPERATORS
        System.out.println("\n=== ASSIGNMENT OPERATORS ===");
        int x = 5;
        x += 3;  // x = x + 3 = 8
        System.out.println("x += 3: " + x);
        
        x -= 2;  // x = x - 2 = 6
        System.out.println("x -= 2: " + x);
        
        x *= 2;  // x = x * 2 = 12
        System.out.println("x *= 2: " + x);
        
        x /= 3;  // x = x / 3 = 4
        System.out.println("x /= 3: " + x);
        
        
        // INCREMENT/DECREMENT
        System.out.println("\n=== INCREMENT/DECREMENT ===");
        int count = 0;
        
        count++;  // Post-increment: use value, then increment
        System.out.println("count++: " + count);  // 1
        
        ++count;  // Pre-increment: increment, then use value
        System.out.println("++count: " + count);  // 2
        
        System.out.println(count--); // 2 (uses then decrements)
        System.out.println(count);   // 1
        
        System.out.println(--count); // 0 (decrements then uses)
        
        
        // COMPARISON OPERATORS (return boolean)
        System.out.println("\n=== COMPARISON OPERATORS ===");
        int num1 = 15, num2 = 15;
        
        System.out.println("num1 > num2: " + (num1 > num2));   // false
        System.out.println("num1 < num2: " + (num1 < num2));   // false
        System.out.println("num1 >= num2: " + (num1 >= num2)); // true
        System.out.println("num1 <= num2: " + (num1 <= num2)); // true
        System.out.println("num1 == num2: " + (num1 == num2)); // true
        System.out.println("num1 != num2: " + (num1 != num2)); // false
        
        
        // LOGICAL OPERATORS
        System.out.println("\n=== LOGICAL OPERATORS ===");
        boolean isAdult = true;
        boolean hasLicense = true;
        
        // AND - both must be true
        System.out.println("Can drive: " + (isAdult && hasLicense)); // true
        
        boolean isStuding = false;
        // OR - at least one must be true
        System.out.println("Busy: " + (isAdult || isStuding)); // true
        
        // NOT - reverses boolean
        System.out.println("Not studying: " + (!isStuding)); // true
        
        
        // OPERATOR PRECEDENCE
        System.out.println("\n=== OPERATOR PRECEDENCE ===");
        int result = 2 + 3 * 4; // 14 (multiplication first)
        System.out.println("2 + 3 * 4 = " + result);
        
        int result2 = (2 + 3) * 4; // 20 (parentheses first)
        System.out.println("(2 + 3) * 4 = " + result2);
        
        // Order: () > * / % > + - > comparisons > && > ||
        
        
        // TERNARY OPERATOR (conditional)
        System.out.println("\n=== TERNARY OPERATOR ===");
        int age = 20;
        String status = (age >= 18) ? "Adult" : "Minor";
        System.out.println("Status: " + status); // Adult
        
        // Syntax: condition ? valueIfTrue : valueIfFalse
    }
}

/*
 * KEY POINTS:
 * 
 * ARITHMETIC: +, -, *, /, % (modulus)
 * 
 * ASSIGNMENT: =, +=, -=, *=, /=, %=
 * 
 * INCREMENT/DECREMENT: ++, --
 *   - Pre-increment (++x): increment first
 *   - Post-increment (x++): use first, then increment
 * 
 * COMPARISON: >, <, >=, <=, ==, !=
 * 
 * LOGICAL: && (AND), || (OR), ! (NOT)
 * 
 * TERNARY: condition ? valueIfTrue : valueIfFalse
 * 
 * OPERATOR PRECEDENCE:
 * 1. Parentheses ()
 * 2. Multiplication, Division, Modulus (*, /, %)
 * 3. Addition, Subtraction (+, -)
 * 4. Comparison (>, <, >=, <=)
 * 5. Equality (==, !=)
 * 6. Logical AND (&&)
 * 7. Logical OR (||)
 */

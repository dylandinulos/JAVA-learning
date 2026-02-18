/**
 * LESSON 5: Methods
 * 
 * Methods are reusable blocks of code that perform specific tasks
 */

public class Methods {
    
    public static void main(String[] args) {
        
        // CALLING METHODS
        System.out.println("=== METHOD EXAMPLES ===");
        
        // Method with no parameters, no return
        greet();
        
        // Method with parameters
        greet("Alice");
        greet("Bob");
        
        // Method with return value
        int sum = add(5, 3);
        System.out.println("5 + 3 = " + sum);
        
        int product = multiply(4, 7);
        System.out.println("4 * 7 = " + product);
        
        // Method with conditional logic
        int max = findMax(15, 23);
        System.out.println("Max of 15 and 23: " + max);
        
        // Method with loops
        printMultiples(5, 5);
        
        // Method that modifies array
        int[] numbers = {1, 2, 3, 4, 5};
        int arraySum = sumArray(numbers);
        System.out.println("Sum of array: " + arraySum);
        
        // Overloading - same method name, different parameters
        System.out.println("\nOverloading example:");
        System.out.println("add(5, 3) = " + add(5, 3));
        System.out.println("add(2.5, 1.5) = " + add(2.5, 1.5));
        
        // Method with variable arguments
        int result = sum(1, 2, 3, 4, 5);
        System.out.println("Sum of 1,2,3,4,5 = " + result);
    }
    
    
    // ==== METHOD DEFINITIONS ====
    
    /**
     * A simple method with no parameters and no return value
     * void = returns nothing
     */
    public static void greet() {
        System.out.println("Hello!");
    }
    
    /**
     * Method with one parameter
     */
    public static void greet(String name) {
        System.out.println("Hello, " + name + "!");
    }
    
    /**
     * Method with parameters and return value
     * Returns: int
     * Parameters: int a, int b
     */
    public static int add(int a, int b) {
        int result = a + b;
        return result;
        
        // Or shorter:
        // return a + b;
    }
    
    /**
     * Another method with return value
     */
    public static int multiply(int x, int y) {
        return x * y;
    }
    
    /**
     * Method with if-else logic
     */
    public static int findMax(int num1, int num2) {
        if (num1 > num2) {
            return num1;
        } else {
            return num2;
        }
        
        // Or using ternary:
        // return (num1 > num2) ? num1 : num2;
    }
    
    /**
     * Method with loop
     */
    public static void printMultiples(int number, int count) {
        System.out.println("Multiples of " + number + ":");
        for (int i = 1; i <= count; i++) {
            System.out.print((number * i) + " ");
        }
        System.out.println();
    }
    
    /**
     * Method that processes an array
     */
    public static int sumArray(int[] arr) {
        int total = 0;
        for (int num : arr) {
            total += num;
        }
        return total;
    }
    
    /**
     * OVERLOADED METHOD - same name, different parameter types
     * Java matches based on parameter type
     */
    public static double add(double a, double b) {
        return a + b;
    }
    
    /**
     * METHOD WITH VARIABLE ARGUMENTS (varargs)
     * int... numbers means any number of int arguments
     */
    public static int sum(int... numbers) {
        int total = 0;
        for (int num : numbers) {
            total += num;
        }
        return total;
    }
}

/*
 * METHOD ANATOMY:
 * 
 * public static returnType methodName(paramType param1, paramType param2) {
 *     // Method body
 *     // Statements
 *     return value;  // Only if returnType is not void
 * }
 * 
 * COMPONENTS:
 * 
 * public - Access modifier (public = accessible anywhere)
 * 
 * static - Belongs to class, not object instances
 * 
 * returnType - What the method returns
 *     - void: returns nothing
 *     - int, double, String, etc.: returns that type
 *     - Must have return statement
 * 
 * methodName - Name of method (camelCase)
 * 
 * parameters - Input values (optional)
 *     - paramType paramName, paramType paramName2, etc.
 * 
 * METHOD NAMING:
 * - Start with lowercase letter
 * - camelCase
 * - Should be a verb (action): getName, calculateSum, printArray
 * 
 * BEST PRACTICES:
 * 
 * 1. One responsibility per method
 * 2. Method names should clearly describe what they do
 * 3. Keep methods short and focused
 * 4. Use parameters to make methods flexible
 * 5. Return values when you need
 * 6. Add comments for complex logic
 * 
 * OVERLOADING:
 * - Same method name, different parameters
 * - Java distinguishes by parameter types/count
 * - Improves readability
 * 
 * VARARGS:
 * - Use int... to accept variable number of arguments
 * - Treated as an array inside method
 * - Must be last parameter
 */

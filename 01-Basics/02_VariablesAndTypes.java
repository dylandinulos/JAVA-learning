/**
 * LESSON 2: Variables and Data Types
 * 
 * Variables are containers for storing data values
 */

public class VariablesAndTypes {
    
    public static void main(String[] args) {
        
        // PRIMITIVE DATA TYPES
        
        // Integer types
        byte age = 25;           // -128 to 127
        short population = 5000; // -32,768 to 32,767
        int salary = 50000;      // -2.1B to 2.1B (most common)
        long distance = 1000000000L; // Very large numbers
        
        // Decimal types
        float price = 19.99f;    // 32-bit, less precise
        double height = 5.9;     // 64-bit, more precise (preferred)
        
        // Boolean
        boolean isActive = true;
        boolean isEmpty = false;
        
        // Character
        char grade = 'A';
        
        
        // NON-PRIMITIVE TYPES (Reference types)
        String name = "John";    // Text/String
        int[] numbers = {1, 2, 3, 4, 5}; // Array
        
        
        // VARIABLE NAMING RULES
        // - Must start with letter, $ or _
        // - Can contain numbers (not first)
        // - Case-sensitive
        // - Use camelCase for variables
        
        int myVariable = 10;  // Good
        int my_variable = 20; // Avoid underscores
        int MyVariable = 30;  // Avoid capitals (reserved for classes)
        
        
        // TYPE CASTING
        
        // Implicit casting (widening - smaller to larger)
        int myInt = 10;
        double myDouble = myInt; // 10.0
        
        // Explicit casting (narrowing - larger to smaller)
        double myDouble2 = 9.99;
        int myInt2 = (int) myDouble2; // 9 (truncates decimal)
        
        String numberStr = "42";
        int number = Integer.parseInt(numberStr); // "42" -> 42
        
        
        // CONSTANTS
        final double PI = 3.14159; // Cannot change after assignment
        final int DAYS_IN_WEEK = 7;
        
        
        // PRINTING VARIABLES
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Height: " + height);
        System.out.println("Grade: " + grade);
        
        // String formatting
        System.out.printf("Salary: $%d, Price: $%.2f%n", salary, price);
        // %d = integer, %.2f = 2 decimal places, %n = newline
    }
}

/*
 * PRIMITIVE TYPES SUMMARY:
 * 
 * byte    | 1 byte  | -128 to 127
 * short   | 2 bytes | -32K to 32K
 * int     | 4 bytes | -2.1B to 2.1B (MOST USED)
 * long    | 8 bytes | Very large numbers
 * float   | 4 bytes | Floating point (less precise)
 * double  | 8 bytes | Floating point (more precise) (PREFERRED)
 * boolean | 1 byte  | true or false
 * char    | 2 bytes | Single character
 * 
 * KEY POINTS:
 * - int is the default for whole numbers
 * - double is the default for decimals
 * - final keyword makes variables constants
 * - Type casting converts between types
 */

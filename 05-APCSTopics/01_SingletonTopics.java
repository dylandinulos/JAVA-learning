/**
 * AP CS A SPECIFIC TOPICS
 * 
 * Topics that frequently appear on AP Computer Science A exam
 */

public class APCSSingletonTopics {
    
    public static void main(String[] args) {
        
        // Topic 1: String problem from APCS
        System.out.println(\"=== TOPIC 1: STRING MANIPULATION ===\\n\");
        String text = \"Hello, World!\";
        System.out.println(\"Original: \" + text);
        System.out.println(\"Reversed: \" + reverseString(text));
        System.out.println(\"Is Palindrome: \" + isPalindrome(\"racecar\"));
        
        
        // Topic 2: Array/ArrayList problems
        System.out.println(\"\\n=== TOPIC 2: ARRAY OPERATIONS ===\\n\");
        int[] arr = {3, 1, 4, 1, 5, 9, 2, 6, 5, 3};
        System.out.println(\"Array: \");
        printArray(arr);
        System.out.println(\"Sum: \" + sumArray(arr));
        System.out.println(\"Average: \" + averageArray(arr));
        System.out.println(\"Count of 5: \" + countElement(arr, 5));
        
        
        // Topic 3: 2D Arrays
        System.out.println(\"\\n=== TOPIC 3: 2D ARRAYS ===\\n\");
        int[][] matrix = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        System.out.println(\"Matrix:\");
        print2D(matrix);
        System.out.println(\"Total sum: \" + sumMatrix(matrix));
        System.out.println(\"Diagonal sum: \" + sumDiagonal(matrix));
        
        
        // Topic 4: Recursion
        System.out.println(\"\\n=== TOPIC 4: RECURSION ===\\n\");
        System.out.println(\"Factorial of 5: \" + factorial(5));
        System.out.println(\"Fibonacci(10): \" + fibonacci(10));
        System.out.println(\"Power(2, 5): \" + power(2, 5));
        
        
        // Topic 5: Object and Class problems
        System.out.println(\"\\n=== TOPIC 5: OBJECTS ===\\n\");
        Rectangle rect = new Rectangle(5, 4);
        System.out.println(\"Rectangle: \" + rect);
        System.out.println(\"Area: \" + rect.getArea());
        System.out.println(\"Perimeter: \" + rect.getPerimeter());
    }
    
    
    // ===== STRING PROBLEMS =====
    
    // Reverse a string
    public static String reverseString(String s) {
        String reversed = \"\";
        for (int i = s.length() - 1; i >= 0; i--) {
            reversed += s.charAt(i);
        }
        return reversed;
    }
    
    // Check if palindrome
    public static boolean isPalindrome(String s) {
        String clean = s.replaceAll(\" \", \"\").toLowerCase();
        String reversed = reverseString(clean);
        return clean.equals(reversed);
    }
    
    
    // ===== ARRAY PROBLEMS =====
    
    public static int sumArray(int[] arr) {
        int sum = 0;
        for (int num : arr) {
            sum += num;
        }
        return sum;
    }
    
    public static double averageArray(int[] arr) {
        return (double) sumArray(arr) / arr.length;
    }
    
    public static int countElement(int[] arr, int target) {
        int count = 0;
        for (int num : arr) {
            if (num == target) count++;
        }
        return count;
    }
    
    public static void printArray(int[] arr) {
        for (int num : arr) {
            System.out.print(num + \" \");
        }
        System.out.println();
    }
    
    
    // ===== 2D ARRAY PROBLEMS =====
    
    public static int sumMatrix(int[][] matrix) {
        int sum = 0;
        for (int[] row : matrix) {
            for (int val : row) {
                sum += val;
            }
        }
        return sum;
    }
    
    public static int sumDiagonal(int[][] matrix) {
        int sum = 0;
        for (int i = 0; i < matrix.length; i++) {
            sum += matrix[i][i];
        }
        return sum;
    }
    
    public static void print2D(int[][] matrix) {
        for (int[] row : matrix) {
            for (int val : row) {
                System.out.print(val + \"\\t\");
            }
            System.out.println();
        }
    }
    
    
    // ===== RECURSION PROBLEMS =====
    
    // Factorial: 5! = 5 * 4 * 3 * 2 * 1 = 120
    public static int factorial(int n) {
        if (n == 0 || n == 1) {
            return 1;
        }
        return n * factorial(n - 1);
    }
    
    // Fibonacci sequence
    public static int fibonacci(int n) {
        if (n <= 1) {
            return n;
        }
        return fibonacci(n - 1) + fibonacci(n - 2);
    }
    
    // Power: 2^5 = 32
    public static int power(int base, int exp) {
        if (exp == 0) {
            return 1;
        }
        return base * power(base, exp - 1);
    }
}

/**
 * Rectangle class - typical APCS object
 */
class Rectangle {
    private double length;
    private double width;
    
    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }
    
    public double getArea() {
        return length * width;
    }
    
    public double getPerimeter() {
        return 2 * (length + width);
    }
    
    public String toString() {
        return \"Rectangle(\" + length + \" x \" + width + \")\";
    }
}

/*
 * AP CS A TOPICS TO MASTER:
 * 
 * 1. ARRAYS
 * - Creating and accessing
 * - Iterating (for, for-each)
 * - Algorithms (search, sort, find max/min)
 * - 2D arrays
 * 
 * 2. ARRAYLISTS
 * - add(), get(), set(), remove()
 * - size(), contains(), indexOf()
 * - Iteration and manipulation
 * 
 * 3. STRINGS
 * - length(), charAt(), substring()
 * - contains(), indexOf(), split()
 * - equals(), compareTo()
 * 
 * 4. OBJECTS & CLASSES
 * - Creating classes with attributes and methods
 * - Constructors
 * - Getters and setters
 * - toString()
 * 
 * 5. INHERITANCE & POLYMORPHISM
 * - extends keyword
 * - Method overriding
 * - super keyword
 * 
 * 6. RECURSION
 * - Base case and recursive case
 * - Factorial, fibonacci, etc.
 * - Understanding call stack
 * 
 * 7. SEARCHING & SORTING
 * - Linear and binary search
 * - Bubble, selection, insertion, merge sort
 * - Time complexity
 * 
 * 8. ALGORITHMS
 * - Traversing arrays
 * - Searching and sorting
 * - Comparing for equality
 * - Writing efficient code
 * 
 * EXAM TIPS:
 * - Trace through code carefully
 * - Understand off-by-one errors
 * - Know ArrayList vs array differences
 * - Be comfortable with nested loops
 * - Understand inheritance and polymorphism
 * - Practice free-response questions
 */

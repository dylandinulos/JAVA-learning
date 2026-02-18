/**
 * AP CS A EXAM PRACTICE QUESTIONS
 * 
 * These are representative of actual APCS exam questions
 */

import java.util.ArrayList;

public class APCSExamPractice {
    
    public static void main(String[] args) {
        
        // PRACTICE QUESTION 1: Trace and predict output
        System.out.println(\"=== PRACTICE 1: ARRAY MANIPULATION ===\\n\");
        int[] nums = {10, 20, 30, 40, 50};
        modifyArray(nums);
        System.out.println(\"After modification:\");
        for (int num : nums) {
            System.out.print(num + \" \");
        }
        System.out.println();
        
        
        // PRACTICE QUESTION 2: 2D Array
        System.out.println(\"\\n=== PRACTICE 2: 2D ARRAY ===\\n\");
        int[][] grid = {
            {1, 2, 3, 4},
            {5, 6, 7, 8},
            {9, 10, 11, 12}
        };
        System.out.println(\"Count of even numbers: \" + countEven2D(grid));
        System.out.println(\"Sum of first row: \" + sumRow(grid, 0));
        
        
        // PRACTICE QUESTION 3: ArrayList and String
        System.out.println(\"\\n=== PRACTICE 3: ARRAYLIST & STRING ===\\n\");
        ArrayList<String> words = new ArrayList<>();
        words.add(\"hello\");
        words.add(\"world\");
        words.add(\"java\");
        System.out.println(\"Words: \" + words);
        System.out.println(\"Total characters: \" + countTotalChars(words));
        System.out.println(\"Longest word: \" + findLongestWord(words));
        
        
        // PRACTICE QUESTION 4: Inheritance and Polymorphism
        System.out.println(\"\\n=== PRACTICE 4: POLYMORPHISM ===\\n\");
        Animal[] animals = {new Dog(\"Buddy\"), new Cat(\"Whiskers\"), new Dog(\"Rex\")};
        for (Animal animal : animals) {
            animal.makeSound();
        }
        
        
        // PRACTICE QUESTION 5: Recursion
        System.out.println(\"\\n=== PRACTICE 5: RECURSION ===\\n\");
        System.out.println(\"Sum of 1 to 10: \" + sumRecursive(10));
        System.out.println(\"Count down from 5:\");
        countDown(5);
        System.out.println(\"\\nIs '12321' palindrome: \" + isPalindromeNumber(12321));
        
        
        // PRACTICE QUESTION 6: Common Patterns
        System.out.println(\"\\n=== PRACTICE 6: COMMON PATTERNS ===\\n\");
        int[] data = {5, 2, 8, 1, 9, 3, 7};
        System.out.println(\"Original: \");
        printArray(data);
        
        // Find values greater than average
        double avg = calculateAverage(data);
        System.out.println(\"Average: \" + avg);
        System.out.println(\"Values greater than average:\");
        printGreaterThanAverage(data, avg);
    }
    
    
    // ===== PRACTICE SOLUTIONS =====
    
    // PRACTICE 1: Modify array in place
    public static void modifyArray(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            arr[i] = arr[i] + 5;
        }
    }
    
    
    // PRACTICE 2: Count even in 2D array
    public static int countEven2D(int[][] grid) {
        int count = 0;
        for (int[] row : grid) {
            for (int val : row) {
                if (val % 2 == 0) {
                    count++;
                }
            }
        }
        return count;
    }
    
    public static int sumRow(int[][] grid, int row) {
        int sum = 0;
        for (int val : grid[row]) {
            sum += val;
        }
        return sum;
    }
    
    
    // PRACTICE 3: ArrayList with String operations
    public static int countTotalChars(ArrayList<String> words) {
        int total = 0;
        for (String word : words) {
            total += word.length();
        }
        return total;
    }
    
    public static String findLongestWord(ArrayList<String> words) {
        String longest = words.get(0);
        for (String word : words) {
            if (word.length() > longest.length()) {
                longest = word;
            }
        }
        return longest;
    }
    
    
    // PRACTICE 4: Inheritance/Polymorphism classes
    abstract class Animal {
        protected String name;
        public Animal(String name) {
            this.name = name;
        }
        abstract void makeSound();
    }
    
    class Dog extends Animal {
        public Dog(String name) {
            super(name);
        }
        @Override
        void makeSound() {
            System.out.println(name + \" says: Woof!\");
        }
    }
    
    class Cat extends Animal {
        public Cat(String name) {
            super(name);
        }
        @Override
        void makeSound() {
            System.out.println(name + \" says: Meow!\");
        }
    }
    
    // Note: Can't define abstract class in main method, moved above
    
    
    // PRACTICE 5: Recursion
    public static int sumRecursive(int n) {
        if (n == 0) {
            return 0;
        }
        return n + sumRecursive(n - 1);
    }
    
    public static void countDown(int n) {
        if (n == 0) {
            return;
        }
        System.out.println(n);
        countDown(n - 1);
    }
    
    public static boolean isPalindromeNumber(int num) {
        String s = String.valueOf(num);
        return isPalindromeString(s);
    }
    
    public static boolean isPalindromeString(String s) {
        if (s.length() <= 1) {
            return true;
        }
        if (s.charAt(0) != s.charAt(s.length() - 1)) {
            return false;
        }
        return isPalindromeString(s.substring(1, s.length() - 1));
    }
    
    
    // PRACTICE 6: Common patterns
    public static double calculateAverage(int[] arr) {
        int sum = 0;
        for (int num : arr) {
            sum += num;
        }
        return (double) sum / arr.length;
    }
    
    public static void printGreaterThanAverage(int[] arr, double avg) {
        for (int num : arr) {
            if (num > avg) {
                System.out.print(num + \" \");
            }
        }
        System.out.println();
    }
    
    public static void printArray(int[] arr) {
        for (int num : arr) {
            System.out.print(num + \" \");
        }
        System.out.println();
    }
}

/*
 * COMMON APCS EXAM PATTERNS:
 * 
 * PATTERN 1: Array Traversal
 * - Iterate through array
 * - Modify/accumulate values
 * - Find specific elements
 * 
 * PATTERN 2: 2D Array Processing
 * - Sum rows/columns/diagonals
 * - Count elements matching condition
 * - Find max/min in 2D structure
 * 
 * PATTERN 3: String/ArrayList Operations
 * - Combine strings
 * - Count occurrences
 * - Find longest/shortest
 * 
 * PATTERN 4: Class Design
 * - Create classes with proper encapsulation
 * - Implement getters/setters
 * - Override toString()
 * 
 * PATTERN 5: Polymorphism
 * - Understand IS-A relationships
 * - Method overriding
 * - Treating subclass as superclass
 * 
 * PATTERN 6: Recursion
 * - Identify base case
 * - Identify recursive case
 * - Trace execution
 * 
 * EXAM QUESTION TYPES:
 * 
 * 1. TRACE CODE
 * - Predict output
 * - Identify errors
 * 
 * 2. WRITE CODE
 * - Implement method
 * - Complete class
 * 
 * 3. MULTIPLE CHOICE
 * - Understand behavior
 * - Know library methods
 * 
 * TIPS FOR SUCCESS:
 * - Practice tracing code carefully
 * - Know ArrayList methods well
 * - Understand array indexing deeply
 * - Master 2D array traversal
 * - Be comfortable with enhanced for loops
 * - Know when to use inheritance
 * - Practice recursion until comfortable
 */

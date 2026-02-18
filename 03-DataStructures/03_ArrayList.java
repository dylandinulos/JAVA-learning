/**
 * LESSON 3: ArrayList
 * 
 * Dynamic array that grows/shrinks as needed
 * Part of java.util package
 * Similar to arrays but more flexible
 */

import java.util.ArrayList;
import java.util.Collections;

public class ArrayListLesson {
    
    public static void main(String[] args) {
        
        // DECLARING AND CREATING ARRAYLIST
        System.out.println(\"=== ARRAYLIST BASICS ===\\n\");
        
        // Create ArrayList of Integers
        ArrayList<Integer> numbers = new ArrayList<>();
        
        // ADD elements
        System.out.println(\"Adding elements:\");
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);
        System.out.println(\"Numbers: \" + numbers); // [10, 20, 30, 40]
        System.out.println(\"Size: \" + numbers.size());
        
        
        // ACCESS elements
        System.out.println(\"\\nAccessing elements:\");
        System.out.println(\"First: \" + numbers.get(0));
        System.out.println(\"Last: \" + numbers.get(numbers.size() - 1));
        
        
        // MODIFY elements
        System.out.println(\"\\nModifying elements:\");
        numbers.set(1, 25);  // Change index 1 to 25
        System.out.println(\"After set(1, 25): \" + numbers);
        
        
        // INSERT element at specific position
        System.out.println(\"\\nInserting elements:\");
        numbers.add(2, 27);  // Insert 27 at index 2
        System.out.println(\"After add(2, 27): \" + numbers);
        
        
        // REMOVE elements
        System.out.println(\"\\nRemoving elements:\");
        numbers.remove(2);   // Remove element at index 2
        System.out.println(\"After remove(2): \" + numbers);
        
        numbers.remove(Integer.valueOf(40)); // Remove value 40
        System.out.println(\"After remove(40): \" + numbers);
        
        
        // ITERATE through ArrayList
        System.out.println(\"\\nIterating through ArrayList:\");
        for (int num : numbers) {
            System.out.println(num);
        }
        
        
        // ARRAYLIST OF STRINGS
        System.out.println(\"\\n=== ARRAYLIST OF STRINGS ===\\n\");
        ArrayList<String> names = new ArrayList<>();
        names.add(\"Alice\");
        names.add(\"Bob\");
        names.add(\"Charlie\");
        names.add(\"Diana\");
        
        System.out.println(\"Names: \" + names);
        System.out.println(\"Contains Alice: \" + names.contains(\"Alice\"));
        System.out.println(\"Index of Bob: \" + names.indexOf(\"Bob\"));
        
        
        // SORTING AND SEARCHING
        System.out.println(\"\\n=== SORTING AND SEARCHING ===\\n\");
        ArrayList<Integer> values = new ArrayList<>();
        values.add(64);
        values.add(25);
        values.add(12);
        values.add(22);
        values.add(11);
        
        System.out.println(\"Original: \" + values);
        
        Collections.sort(values);
        System.out.println(\"Sorted: \" + values);
        
        Collections.reverse(values);
        System.out.println(\"Reversed: \" + values);
        
        
        // CLEARING ARRAYLIST
        System.out.println(\"\\n=== CLEARING ===\\n\");
        ArrayList<Integer> temp = new ArrayList<>();
        temp.add(1);
        temp.add(2);
        temp.add(3);
        System.out.println(\"Before clear: \" + temp);
        temp.clear();
        System.out.println(\"After clear: \" + temp);
        System.out.println(\"Size: \" + temp.size());
        
        
        // ARRAYLIST OF OBJECTS
        System.out.println(\"\\n=== ARRAYLIST OF OBJECTS ===\\n\");
        ArrayList<Student> students = new ArrayList<>();
        students.add(new Student(\"Alice\", 90));
        students.add(new Student(\"Bob\", 85));
        students.add(new Student(\"Charlie\", 92));
        
        for (Student student : students) {
            System.out.println(student.toString());
        }
        
        
        // PRACTICAL EXAMPLE: Sum of ArrayList
        System.out.println(\"\\n=== PRACTICAL EXAMPLE ===\\n\");
        ArrayList<Integer> scores = new ArrayList<>();
        scores.add(85);
        scores.add(90);
        scores.add(78);
        scores.add(92);
        scores.add(88);
        
        System.out.println(\"Scores: \" + scores);
        System.out.println(\"Sum: \" + getSum(scores));
        System.out.println(\"Average: \" + getAverage(scores));
        System.out.println(\"Max: \" + getMax(scores));
    }
    
    
    // ===== UTILITY METHODS =====
    
    public static int getSum(ArrayList<Integer> list) {
        int sum = 0;
        for (int value : list) {
            sum += value;
        }
        return sum;
    }
    
    public static double getAverage(ArrayList<Integer> list) {
        return (double) getSum(list) / list.size();
    }
    
    public static int getMax(ArrayList<Integer> list) {
        int max = list.get(0);
        for (int value : list) {
            if (value > max) {
                max = value;
            }
        }
        return max;
    }
}

/**
 * Simple Student class for ArrayList example
 */
class Student {
    private String name;
    private int grade;
    
    public Student(String name, int grade) {
        this.name = name;
        this.grade = grade;
    }
    
    public String toString() {
        return name + \": \" + grade;
    }
}

/*
 * ARRAYLIST SUMMARY:
 * 
 * DECLARATION:
 * ArrayList<Integer> numbers = new ArrayList<>();
 * ArrayList<String> names = new ArrayList<>();
 * 
 * COMMON METHODS:
 * add(element)              // Add at end
 * add(index, element)       // Add at specific position
 * get(index)                // Get element
 * set(index, element)       // Modify element
 * remove(index)             // Remove by index
 * remove(element)           // Remove by value
 * size()                    // Get size
 * contains(element)         // Check if exists
 * indexOf(element)          // Find index
 * clear()                   // Remove all
 * 
 * SORTING:
 * Collections.sort(list)    // Sort ascending
 * Collections.reverse(list) // Reverse order
 * 
 * ITERATION:
 * for (type var : list) { }
 * for (int i = 0; i < list.size(); i++) { }
 * 
 * ARRAYLIST vs ARRAY:
 * 
 * Array:
 * - Fixed size
 * - Primitive types ok
 * - Faster access
 * - Simpler syntax
 * 
 * ArrayList:
 * - Dynamic size
 * - Reference types only
 * - More flexible
 * - Built-in methods
 * 
 * IMPORTANT FOR APCS:
 * - Dynamic sizing
 * - Accessing elements with get()
 * - Adding elements with add()
 * - Iterating efficiently
 */

/**
 * LESSON 1: Hello World - Your First Java Program
 * 
 * Every Java program needs:
 * 1. A class (must match filename)
 * 2. A main method (entry point)
 * 3. Code to execute
 */

public class HelloWorld {
    
    // The main method - where your program starts
    public static void main(String[] args) {
        System.out.println("Hello, World!"); // Print to console
    }
}

/*
 * BREAKDOWN:
 * 
 * public - Anyone can access it
 * static - Belongs to the class, not instances
 * void - Returns nothing
 * main - Special method name (program starts here)
 * String[] args - Command line arguments
 * System.out.println() - Print line of text
 * 
 * COMPILATION & EXECUTION:
 * javac HelloWorld.java     // Compile to bytecode
 * java HelloWorld            // Run the program
 */

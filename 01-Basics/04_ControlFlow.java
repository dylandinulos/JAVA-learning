/**
 * LESSON 4: Control Flow
 * 
 * Control how your program executes:
 * - if/else statements
 * - switch statements
 * - loops (for, while, do-while)
 */

public class ControlFlow {
    
    public static void main(String[] args) {
        
        // IF-ELSE STATEMENTS
        System.out.println("=== IF-ELSE STATEMENTS ===");
        int score = 85;
        
        if (score >= 90) {
            System.out.println("Grade: A");
        } else if (score >= 80) {
            System.out.println("Grade: B");
        } else if (score >= 70) {
            System.out.println("Grade: C");
        } else {
            System.out.println("Grade: F");
        }
        
        
        // SWITCH STATEMENT
        System.out.println("\n=== SWITCH STATEMENT ===");
        int day = 3;
        String dayName;
        
        switch (day) {
            case 1:
                dayName = "Monday";
                break;  // Important! Exit the switch
            case 2:
                dayName = "Tuesday";
                break;
            case 3:
                dayName = "Wednesday";
                break;
            case 4:
                dayName = "Thursday";
                break;
            case 5:
                dayName = "Friday";
                break;
            case 6:
                dayName = "Saturday";
                break;
            case 7:
                dayName = "Sunday";
                break;
            default:
                dayName = "Invalid day";
        }
        System.out.println("Day: " + dayName);
        
        
        // FOR LOOP
        System.out.println("\n=== FOR LOOP ===");
        // for (initialization; condition; increment)
        for (int i = 0; i < 5; i++) {
            System.out.println("Count: " + (i + 1));
        }
        
        // FOR-EACH LOOP (enhanced for)
        System.out.println("\nFor-each loop:");
        int[] numbers = {10, 20, 30, 40, 50};
        for (int num : numbers) { // num takes each value in array
            System.out.println("Number: " + num);
        }
        
        
        // WHILE LOOP
        System.out.println("\n=== WHILE LOOP ===");
        int i = 0;
        while (i < 5) {
            System.out.println("While iteration: " + i);
            i++;
        }
        
        
        // DO-WHILE LOOP (runs at least once)
        System.out.println("\n=== DO-WHILE LOOP ===");
        int j = 0;
        do {
            System.out.println("Do-while iteration: " + j);
            j++;
        } while (j < 3);
        
        
        // BREAK AND CONTINUE
        System.out.println("\n=== BREAK AND CONTINUE ===");
        
        // BREAK - exits loop
        System.out.println("Break example:");
        for (int k = 0; k < 10; k++) {
            if (k == 5) {
                break; // Exit loop when k = 5
            }
            System.out.println(k);
        }
        
        // CONTINUE - skip to next iteration
        System.out.println("Continue example:");
        for (int k = 0; k < 5; k++) {
            if (k == 2) {
                continue; // Skip when k = 2
            }
            System.out.println(k);
        }
        
        
        // NESTED LOOPS
        System.out.println("\n=== NESTED LOOPS (MULTIPLICATION TABLE) ===");
        for (int row = 1; row <= 3; row++) {
            for (int col = 1; col <= 3; col++) {
                System.out.print((row * col) + " ");
            }
            System.out.println();
        }
        
        
        // PRACTICE: Sum numbers 1-10
        System.out.println("\n=== PRACTICE PROBLEM ===");
        int sum = 0;
        for (int num = 1; num <= 10; num++) {
            sum += num;
        }
        System.out.println("Sum of 1-10: " + sum); // 55
    }
}

/*
 * CONTROL FLOW SUMMARY:
 * 
 * IF-ELSE:
 * if (condition) { ... }
 * else if (condition) { ... }
 * else { ... }
 * 
 * SWITCH:
 * switch (variable) {
 *     case value1: ... break;
 *     case value2: ... break;
 *     default: ...
 * }
 * 
 * FOR LOOP:
 * for (init; condition; increment) { ... }
 * 
 * FOR-EACH:
 * for (type var : array/collection) { ... }
 * 
 * WHILE:
 * while (condition) { ... }
 * 
 * DO-WHILE:
 * do { ... } while (condition);
 * 
 * KEYWORDS:
 * - break: exit loop/switch
 * - continue: skip to next iteration
 * 
 * KEY POINTS:
 * - Use if/else for multiple conditions
 * - Use switch for single variable with many values
 * - Use for when you know loop count
 * - Use while when count is unknown
 * - Do-while always runs at least once
 */

/**
 * LESSON 1: Classes and Objects
 * 
 * Classes define templates for objects
 * Objects are instances of classes
 */

public class ClassesAndObjects {
    
    public static void main(String[] args) {
        
        // CREATE OBJECTS (instances of a class)
        System.out.println("=== CREATING OBJECTS ===");
        
        // Create a Car object
        Car car1 = new Car("Toyota", "Red", 2020);
        Car car2 = new Car("Honda", "Blue", 2022);
        
        // Access and display properties
        System.out.println("Car 1: " + car1.brand + " " + car1.color + " (" + car1.year + ")");
        System.out.println("Car 2: " + car2.brand + " " + car2.color + " (" + car2.year + ")");
        
        
        // CALL METHODS ON OBJECTS
        System.out.println("\n=== CALLING METHODS ===");
        car1.startEngine();
        car1.drive();
        car1.stopEngine();
        
        car2.drive();
        
        
        // STUDENT OBJECT EXAMPLE
        System.out.println("\n=== STUDENT EXAMPLE ===");
        Student student1 = new Student("Alice", 90, 85, 92);
        Student student2 = new Student("Bob", 75, 80, 78);
        
        System.out.println(student1.getName() + " average: " + student1.getAverage());
        System.out.println(student2.getName() + " average: " + student2.getAverage());
    }
}

/**
 * Simple Car class
 */
class Car {
    // ATTRIBUTES (instance variables)
    public String brand;
    public String color;
    public int year;
    
    // CONSTRUCTOR - initializes object
    public Car(String brand, String color, int year) {
        this.brand = brand;
        this.color = color;
        this.year = year;
    }
    
    // METHODS
    public void startEngine() {
        System.out.println(brand + " engine started!");
    }
    
    public void drive() {
        System.out.println(brand + " is driving...");
    }
    
    public void stopEngine() {
        System.out.println(brand + " engine stopped!");
    }
}

/**
 * Student class demonstrating getters
 */
class Student {
    private String name;
    private int score1;
    private int score2;
    private int score3;
    
    // Constructor
    public Student(String name, int score1, int score2, int score3) {
        this.name = name;
        this.score1 = score1;
        this.score2 = score2;
        this.score3 = score3;
    }
    
    // GETTER methods
    public String getName() {
        return name;
    }
    
    public double getAverage() {
        return (score1 + score2 + score3) / 3.0;
    }
    
    public int getScore1() {
        return score1;
    }
    
    // SETTER methods (modify data)
    public void setName(String name) {
        this.name = name;
    }
    
    public void setScore1(int score) {
        if (score >= 0 && score <= 100) {
            this.score1 = score;
        }
    }
}

/*
 * CLASS COMPONENTS:
 * 
 * 1. ATTRIBUTES (Instance Variables)
 *    - Store data about object
 *    - Can be public or private
 * 
 * 2. CONSTRUCTOR
 *    - Initializes object
 *    - Same name as class
 *    - Runs when object is created (new)
 *    - Can have parameters
 * 
 * 3. METHODS
 *    - Define behaviors
 *    - Public or private
 *    - Can access attributes
 * 
 * 4. GETTERS AND SETTERS
 *    - Getter: retrieve private variable
 *    - Setter: modify private variable
 *    - Provides control over data
 * 
 * OBJECT CREATION:
 * ClassName objectName = new ClassName(parameters);
 * Car car1 = new Car("Toyota", "Red", 2020);
 * 
 * ACCESSING MEMBERS:
 * objectName.attribute;
 * objectName.method();
 * 
 * KEY POINTS:
 * - this keyword refers to current object
 * - Constructors have no return type
 * - Objects are reference types (point to data, not copy)
 * - Use private for data, public for interface
 */

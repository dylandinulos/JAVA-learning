/**
 * LESSON 4: Polymorphism and Interfaces (Key AP CS A Topic)
 * 
 * Polymorphism = \"many forms\"
 * - Same method name, different behavior for different types
 * 
 * Interfaces = contracts that classes must follow
 */

public class PolymorphismExample {
    
    public static void main(String[] args) {
        
        System.out.println(\"=== POLYMORPHISM EXAMPLE ===\\n\");
        
        // Create different shapes
        Shape circle = new Circle(5);
        Shape rectangle = new Rectangle(4, 6);
        Shape triangle = new Triangle(3, 4);
        
        // POLYMORPHISM IN ACTION
        // Same method, different behavior
        System.out.println(\"Circle area: \" + circle.getArea());
        System.out.println(\"Rectangle area: \" + rectangle.getArea());
        System.out.println(\"Triangle area: \" + triangle.getArea());
        
        // Store different types in same array
        Shape[] shapes = {circle, rectangle, triangle};
        
        System.out.println(\"\\nCalculating total area:\");
        double totalArea = 0;
        for (Shape shape : shapes) {
            totalArea += shape.getArea();
            shape.display();
        }
        System.out.println(\"Total area: \" + totalArea);
        
        
        // INTERFACE EXAMPLE
        System.out.println(\"\\n=== INTERFACE EXAMPLE ===\\n\");
        
        Vehicle car = new Car(\"Honda\");
        Vehicle bike = new Motorcycle(\"Harley\");
        
        // Both implement Vehicle interface
        car.start();
        car.stop();
        
        bike.start();
        bike.stop();
    }
}

/**
 * ABSTRACT CLASS - Parent class with abstract methods
 * Cannot be instantiated directly
 */
abstract class Shape {
    // Abstract method - must be implemented by subclasses
    abstract double getArea();
    
    // Concrete method - same for all shapes
    void display() {
        System.out.println(\"Area: \" + getArea());
    }
}

/**
 * Circle extends Shape
 */
class Circle extends Shape {
    private double radius;
    
    public Circle(double radius) {
        this.radius = radius;
    }
    
    @Override
    double getArea() {
        return Math.PI * radius * radius;
    }
}

/**
 * Rectangle extends Shape
 */
class Rectangle extends Shape {
    private double width;
    private double height;
    
    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }
    
    @Override
    double getArea() {
        return width * height;
    }
}

/**
 * Triangle extends Shape
 */
class Triangle extends Shape {
    private double base;
    private double height;
    
    public Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }
    
    @Override
    double getArea() {
        return (base * height) / 2;
    }
}


// ===== INTERFACE EXAMPLE =====

/**
 * INTERFACE - defines contract/rules
 * Classes that implement interface MUST have these methods
 */
interface Vehicle {
    void start();
    void stop();
}

/**
 * Car implements Vehicle interface
 */
class Car implements Vehicle {
    private String brand;
    
    public Car(String brand) {
        this.brand = brand;
    }
    
    @Override
    public void start() {
        System.out.println(brand + \" car engine started\");
    }
    
    @Override
    public void stop() {
        System.out.println(brand + \" car engine stopped\");
    }
}

/**
 * Motorcycle implements Vehicle interface
 */
class Motorcycle implements Vehicle {
    private String brand;
    
    public Motorcycle(String brand) {
        this.brand = brand;
    }
    
    @Override
    public void start() {
        System.out.println(brand + \" motorcycle engine revved\");
    }
    
    @Override
    public void stop() {
        System.out.println(brand + \" motorcycle engine cut\");
    }
}

/*
 * TWO TYPES OF POLYMORPHISM:
 * 
 * 1. COMPILE-TIME (Method Overloading)
 *    - Same method name, different parameters
 *    - Determined at compile time
 *    - Example: add(int, int) vs add(double, double)
 * 
 * 2. RUNTIME (Method Overriding)
 *    - Subclass provides implementation of parent method
 *    - Determined at runtime
 *    - Example: Shape.getArea() implementation varies
 * 
 * ABSTRACT CLASSES:
 * - Cannot be instantiated (new Shape())
 * - Can have abstract methods (no body)
 * - Can have concrete methods
 * - Subclasses must implement abstract methods
 * - Use when classes share code
 * 
 * INTERFACES:
 * - Pure contract (all methods are abstract)
 * - Cannot be instantiated
 * - Can be implemented by multiple classes
 * - Use for unrelated classes that share behavior
 * 
 * ABSTRACT CLASS vs INTERFACE:
 * 
 * Abstract Class:
 * - IS-A relationship (Shape IS-A geometric figure)
 * - Can have state (variables)
 * - Can have constructors
 * - Members can be private, protected, public
 * - Single inheritance (extends one class)
 * 
 * Interface:
 * - CAN-DO relationship (Vehicle CAN-DO start/stop)
 * - No state (only constants)
 * - No constructors
 * - All members are public
 * - Multiple implementation (implements multiple interfaces)
 * 
 * WHEN TO USE:
 * - Abstract class: when classes are closely related
 * - Interface: when unrelated classes need same behavior
 */

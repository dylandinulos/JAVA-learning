/**
 * LESSON 2: Inheritance
 * 
 * Inheritance allows a class to inherit properties and methods from another class
 * Creates a parent-child relationship
 */

public class InheritanceExample {
    
    public static void main(String[] args) {
        
        System.out.println("=== INHERITANCE EXAMPLE ===\n");
        
        // PARENT CLASS OBJECT
        Animal animal = new Animal("Generic Animal");
        animal.eat();
        animal.sleep();
        
        
        // CHILD CLASS OBJECTS (inherited from Animal)
        System.out.println();
        Dog dog = new Dog("Buddy");
        dog.eat();      // Inherited method
        dog.sleep();    // Inherited method
        dog.bark();     // Own method
        
        System.out.println();
        Cat cat = new Cat("Whiskers");
        cat.eat();      // Inherited method
        cat.sleep();    // Inherited method
        cat.meow();     // Own method
        
        
        // POLYMORPHISM - same method, different behavior
        System.out.println("\n=== POLYMORPHISM ===");
        Animal[] animals = {dog, cat};
        for (Animal a : animals) {
            a.makeSound(); // Different behavior for each
        }
    }
}

/**
 * PARENT CLASS (Superclass)
 * Base/parent class that provides common functionality
 */
class Animal {
    protected String name; // protected = accessible in subclasses
    
    public Animal(String name) {
        this.name = name;
    }
    
    public void eat() {
        System.out.println(name + " is eating...");
    }
    
    public void sleep() {
        System.out.println(name + " is sleeping...");
    }
    
    // Method to be overridden in subclasses
    public void makeSound() {
        System.out.println(name + " is making a sound...");
    }
}

/**
 * CHILD CLASS (Subclass)
 * Inherits from Animal
 */
class Dog extends Animal {
    
    // Constructor calls parent constructor
    public Dog(String name) {
        super(name); // Call parent constructor
    }
    
    public void bark() {
        System.out.println(name + " is barking: Woof! Woof!");
    }
    
    // OVERRIDE - provide new implementation
    @Override
    public void makeSound() {
        System.out.println(name + " makes barking sound");
    }
}

/**
 * Another child class
 */
class Cat extends Animal {
    
    public Cat(String name) {
        super(name);
    }
    
    public void meow() {
        System.out.println(name + " is meowing: Meow!");
    }
    
    @Override
    public void makeSound() {
        System.out.println(name + " makes meowing sound");
    }
}

/*
 * INHERITANCE SYNTAX:
 * class Child extends Parent {
 *     // Child inherits all methods and variables from Parent
 * }
 * 
 * KEYWORDS:
 * 
 * extends - Indicates inheritance
 *     class Dog extends Animal { }
 * 
 * super - Refers to parent class
 *     super(name) - calls parent constructor
 *     super.method() - calls parent method
 * 
 * @Override - Annotation indicating method override
 *     Tells compiler you're intentionally overriding parent method
 *     Helps catch errors if method signature doesn't match
 * 
 * BENEFITS OF INHERITANCE:
 * 1. Code reuse - don't repeat common code
 * 2. Logical hierarchy - reflects real-world relationships
 * 3. Extensibility - easy to add new subclasses
 * 4. Polymorphism - same method, different behavior
 * 
 * TYPES OF MEMBERS:
 * 
 * public - Accessible from anywhere
 * private - Only accessible within class
 * protected - Accessible in same package and subclasses
 * (no modifier) - package-private (default)
 * 
 * OVERRIDING VS OVERLOADING:
 * 
 * Overriding (Polymorphism):
 * - Child provides new implementation of parent method
 * - Same method name and signature
 * - Different behavior
 * 
 * Overloading:
 * - Same method name, different parameters
 * - Not inheritance-related
 * - Compile-time polymorphism
 */

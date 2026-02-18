## JAVA & APCS QUICK REFERENCE CARD

---

### PRIMITIVE DATA TYPES
```
byte    -128 to 127
short   -32,768 to 32,767
int     -2.1 billion to 2.1 billion (USE THIS)
long    -9.2 quintillion to 9.2 quintillion
float   Single precision decimal (4 bytes)
double  Double precision decimal (USE THIS)
boolean true or false
char    Single character ('A')
```

---

### OPERATORS

**Arithmetic:** `+` `-` `*` `/` `%`
**Assignment:** `=` `+=` `-=` `*=` `/=` `%=`
**Comparison:** `==` `!=` `<` `>` `<=` `>=`
**Logical:** `&&` (AND) `||` (OR) `!` (NOT)
**Increment:** `++` `--`
**Ternary:** `condition ? valueIfTrue : valueIfFalse`

---

### CONTROL FLOW

```java
// IF-ELSE
if (condition) { }
else if (condition) { }
else { }

// SWITCH
switch (variable) {
    case value: break;
    default: break;
}

// FOR LOOP
for (int i = 0; i < 10; i++) { }
for (type var : collection) { }

// WHILE
while (condition) { }

// DO-WHILE
do { } while (condition);

// BREAK & CONTINUE
break;      // Exit loop
continue;   // Skip to next iteration
```

---

### ARRAYS

```java
// Declare
int[] arr = new int[5];
int[] arr = {1, 2, 3, 4, 5};

// Access
arr[0]              // First element
arr[arr.length - 1] // Last element
arr.length          // Size

// Iterate
for (int i = 0; i < arr.length; i++) { arr[i] }
for (int num : arr) { num }

// Common operations
Arrays.sort(arr);   // Sort
arr.clone();        // Copy
```

---

### 2D ARRAYS

```java
// Declare
int[][] grid = new int[3][4];
int[][] grid = {{1,2,3}, {4,5,6}, {7,8,9}};

// Access
grid[0][0]              // Element at row 0, col 0
grid.length             // Number of rows
grid[0].length          // Number of columns

// Iterate
for (int row = 0; row < grid.length; row++) {
    for (int col = 0; col < grid[row].length; col++) {
        grid[row][col];
    }
}

for (int[] row : grid) {
    for (int val : row) { val; }
}
```

---

### ARRAYLIST

```java
import java.util.ArrayList;

ArrayList<Integer> list = new ArrayList<>();
ArrayList<String> names = new ArrayList<>();

// Methods
list.add(5);            // Add
list.add(2, 10);        // Add at index
list.get(0);            // Get
list.set(0, 15);        // Change
list.remove(0);         // Remove by index
list.remove(Integer.valueOf(5)); // Remove by value
list.size();            // Get size
list.contains(5);       // Check if exists
list.indexOf(5);        // Find index (-1 if not found)
list.clear();           // Remove all

// Iterate
for (Integer num : list) { num; }
for (int i = 0; i < list.size(); i++) { list.get(i); }
```

---

### STRINGS

```java
String s = "Hello";
String s2 = new String("World");

// Methods
s.length()              // Get length
s.charAt(0)             // Get char at index
s.substring(0, 3)       // Get substring [0, 3)
s.indexOf("l")          // Find index of substring
s.contains("ell")       // Check if contains
s.startsWith("He")      // Check if starts with
s.endsWith("lo")        // Check if ends with
s.split(" ")            // Split into array
s.replace("e", "a")     // Replace all
s.toUpperCase()         // Convert to uppercase
s.toLowerCase()         // Convert to lowercase
s.trim()                // Remove leading/trailing spaces
s.equals("Hello")       // Compare (case-sensitive)
s.equalsIgnoreCase("hello") // Compare (case-insensitive)
s + " " + s2            // Concatenate
```

---

### METHODS

```java
// Declaration
public static int add(int a, int b) {
    return a + b;
}

// Types of methods
void methodName()           // No return
int methodName()            // Returns int
String methodName()         // Returns String
void methodName(int x, String name) // Parameters

// Overloading (same name, different parameters)
public static int add(int a, int b) { return a + b; }
public static double add(double a, double b) { return a + b; }
```

---

### CLASSES & OBJECTS

```java
public class MyClass {
    // ATTRIBUTES
    private int x;
    private String name;
    
    // CONSTRUCTOR
    public MyClass(int x, String name) {
        this.x = x;
        this.name = name;
    }
    
    // GETTERS
    public int getX() {
        return x;
    }
    
    public String getName() {
        return name;
    }
    
    // SETTERS
    public void setX(int x) {
        this.x = x;
    }
    
    // METHODS
    public void doSomething() {
        // Method body
    }
    
    // toString
    @Override
    public String toString() {
        return "MyClass: x=" + x + ", name=" + name;
    }
}

// Usage
MyClass obj = new MyClass(5, "Test");
obj.getX();
obj.setX(10);
```

---

### INHERITANCE

```java
// Parent class
public class Animal {
    protected String name;
    
    public Animal(String name) {
        this.name = name;
    }
    
    public void makeSound() {
        System.out.println("Some sound");
    }
}

// Child class
public class Dog extends Animal {
    public Dog(String name) {
        super(name);  // Call parent constructor
    }
    
    @Override
    public void makeSound() {
        System.out.println("Woof!");
    }
}

// Usage
Animal dog = new Dog("Buddy");
dog.makeSound();  // Prints "Woof!"
```

---

### ABSTRACT CLASS & INTERFACE

```java
// Abstract class
public abstract class Shape {
    abstract double getArea();  // Must be implemented
    
    void display() {            // Can have concrete methods
        System.out.println("Shape");
    }
}

// Interface
public interface Vehicle {
    void start();
    void stop();
}

// Implementation
class Car implements Vehicle {
    @Override
    public void start() { }
    
    @Override
    public void stop() { }
}
```

---

### RECURSION

```java
// Factorial: 5! = 5 * 4 * 3 * 2 * 1 = 120
public static int factorial(int n) {
    if (n == 0 || n == 1) {  // BASE CASE
        return 1;
    }
    return n * factorial(n - 1);  // RECURSIVE CASE
}

// Fibonacci: 0, 1, 1, 2, 3, 5, 8, 13...
public static int fibonacci(int n) {
    if (n <= 1) {           // BASE CASE
        return n;
    }
    return fibonacci(n - 1) + fibonacci(n - 2);  // RECURSIVE CASE
}
```

---

### SEARCHING & SORTING

```java
// LINEAR SEARCH - O(n)
public static int linearSearch(int[] arr, int target) {
    for (int i = 0; i < arr.length; i++) {
        if (arr[i] == target) return i;
    }
    return -1;
}

// BINARY SEARCH - O(log n) - REQUIRES SORTED ARRAY
public static int binarySearch(int[] arr, int target) {
    int left = 0, right = arr.length - 1;
    while (left <= right) {
        int mid = (left + right) / 2;
        if (arr[mid] == target) return mid;
        else if (arr[mid] < target) left = mid + 1;
        else right = mid - 1;
    }
    return -1;
}

// BUBBLE SORT - O(n²)
public static void bubbleSort(int[] arr) {
    for (int i = 0; i < arr.length - 1; i++) {
        for (int j = 0; j < arr.length - i - 1; j++) {
            if (arr[j] > arr[j + 1]) {
                int temp = arr[j];
                arr[j] = arr[j + 1];
                arr[j + 1] = temp;
            }
        }
    }
}

// SELECTION SORT - O(n²)
public static void selectionSort(int[] arr) {
    for (int i = 0; i < arr.length - 1; i++) {
        int minIdx = i;
        for (int j = i + 1; j < arr.length; j++) {
            if (arr[j] < arr[minIdx]) minIdx = j;
        }
        int temp = arr[i];
        arr[i] = arr[minIdx];
        arr[minIdx] = temp;
    }
}
```

---

### COMMON PATTERNS

```java
// Find max
int max = arr[0];
for (int num : arr) {
    if (num > max) max = num;
}

// Find min
int min = arr[0];
for (int num : arr) {
    if (num < min) min = num;
}

// Sum elements
int sum = 0;
for (int num : arr) {
    sum += num;
}

// Count occurrences
int count = 0;
for (int num : arr) {
    if (num == target) count++;
}

// Find index
int index = -1;
for (int i = 0; i < arr.length; i++) {
    if (arr[i] == target) {
        index = i;
        break;
    }
}

// 2D array sum
int sum = 0;
for (int[] row : grid) {
    for (int val : row) {
        sum += val;
    }
}

// 2D array row sum
int rowSum = 0;
for (int val : grid[rowIndex]) {
    rowSum += val;
}

// 2D array column sum
int colSum = 0;
for (int i = 0; i < grid.length; i++) {
    colSum += grid[i][colIndex];
}

// 2D array diagonal sum
int diagSum = 0;
for (int i = 0; i < grid.length; i++) {
    diagSum += grid[i][i];
}
```

---

### TIME COMPLEXITY (Big O)

| Operation | Time | Space |
|-----------|------|-------|
| Array access | O(1) | O(1) |
| Array search (linear) | O(n) | O(1) |
| Array search (binary) | O(log n) | O(1) |
| Array sort (bubble) | O(n²) | O(1) |
| Array sort (merge) | O(n log n) | O(n) |
| Array sort (quick) | O(n log n) avg | O(log n) |
| ArrayList add/remove (at end) | O(1) | - |
| ArrayList add/remove (at index) | O(n) | - |
| String substring | O(n) | O(n) |
| String indexOf | O(n·m) | O(1) |

---

### ESSENTIAL IMPORTS

```java
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
```

---

### COMMON MISTAKES TO AVOID

| ❌ Wrong | ✅ Right |
|---------|----------|
| `for (i = 0; i <= arr.length; i++)` | `for (i = 0; i < arr.length; i++)` |
| `arr.add(5)` on array | Use `ArrayList<Integer>` |
| `if (str1 == str2)` | `if (str1.equals(str2))` |
| Forgetting `break;` in switch | Always add `break;` |
| `lst = null; lst.add(5);` | Initialize: `new ArrayList<>()` |
| Modifying loop var in for-each | Use index loop instead |
| `str.substring(0, 5)` includes index 5 | Remember: end index is exclusive |
| `grid[grid.length]` out of bounds | Use `grid[grid.length - 1]` |

---

### VARIABLE NAMING CONVENTIONS

```
✅ myVariable      (camelCase for variables)
✅ myMethod()      (camelCase for methods)
✅ MyClass         (PascalCase for classes)
✅ MY_CONSTANT     (UPPER_CASE for constants)

❌ my_variable     (avoid underscores)
❌ myVariable2     (avoid numbers unless necessary)
❌ mv              (avoid abbreviations)
```

---

### HOT TIPS FOR APCS EXAM

1. **Array indexing is 0-based:** First element is `arr[0]`, last is `arr[arr.length-1]`
2. **Enhanced for loop vs index loop:** Use enhanced for when you don't need the index
3. **ArrayList is dynamic:** Size can grow unlike fixed-size arrays
4. **String comparison:** ALWAYS use `.equals()` not `==`
5. **2D arrays are common:** Practice row/column/diagonal operations
6. **Inheritance:** Child classes inherit parent's methods and attributes
7. **Polymorphism:** Same method name, different behavior for each class
8. **Recursion:** Must have a base case to stop infinite recursion
9. **Binary search requirement:** Array MUST be sorted first
10. **Null pointer:** Initialize collections before using: `new ArrayList<>()`

---

### EXAM DAY CHECKLIST

- [ ] Get good sleep before exam
- [ ] Eat well and hydrate
- [ ] Bring proper identification
- [ ] Arrive 15 minutes early
- [ ] Read directions carefully
- [ ] Manage time (MC before free response)
- [ ] Show work on free response (partial credit!)
- [ ] Trace through loops step by step
- [ ] Double-check array indices
- [ ] Review before submitting

---

**GOOD LUCK ON THE AP COMPUTER SCIENCE A EXAM! 🎓**

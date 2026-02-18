/**
 * LESSON 1: Arrays
 * 
 * Fixed-size collection of elements of the same type
 * Very important for AP Computer Science A
 */

public class ArraysLesson {
    
    public static void main(String[] args) {
        
        // DECLARING AND CREATING ARRAYS
        System.out.println(\"=== ARRAY BASICS ===\\n\");
        
        // Declare array of integers (size 5)
        int[] numbers = new int[5];
        
        // Initialize with values
        int[] scores = {85, 90, 78, 92, 88};
        
        // Access elements (0-indexed)
        System.out.println(\"First score: \" + scores[0]);
        System.out.println(\"Last score: \" + scores[scores.length - 1]);
        
        
        // ARRAY LENGTH
        System.out.println(\"\\nArray length: \" + scores.length);
        
        
        // ITERATE THROUGH ARRAY
        System.out.println(\"\\nAll scores:\");
        for (int i = 0; i < scores.length; i++) {
            System.out.println(\"scores[\" + i + \"] = \" + scores[i]);
        }
        
        // Enhanced for loop
        System.out.println(\"\\nUsing enhanced for loop:\");
        for (int score : scores) {
            System.out.println(score);
        }
        
        
        // COMMON ARRAY OPERATIONS
        System.out.println(\"\\n=== ARRAY OPERATIONS ===\\n\");
        
        // Find maximum
        System.out.println(\"Maximum: \" + findMax(scores));
        
        // Find minimum
        System.out.println(\"Minimum: \" + findMin(scores));
        
        // Calculate sum
        System.out.println(\"Sum: \" + findSum(scores));
        
        // Calculate average
        System.out.println(\"Average: \" + findAverage(scores));
        
        // Count specific value
        System.out.println(\"Count of 90: \" + countValue(scores, 90));
        
        // Find index of value
        System.out.println(\"Index of 78: \" + findIndex(scores, 78));
        
        
        // SORTING
        System.out.println(\"\\n=== SORTING ===\\n\");
        int[] unsorted = {64, 25, 12, 22, 11};
        System.out.print(\"Original: \");
        printArray(unsorted);
        
        java.util.Arrays.sort(unsorted); // Built-in sort
        System.out.print(\"Sorted: \");
        printArray(unsorted);
        
        
        // COPYING ARRAYS
        System.out.println(\"\\n=== COPYING ARRAYS ===\\n\");
        int[] original = {1, 2, 3, 4, 5};
        int[] copy = new int[original.length];
        
        // Copy using loop
        for (int i = 0; i < original.length; i++) {
            copy[i] = original[i];
        }
        
        // Or use System.arraycopy
        int[] copy2 = new int[original.length];
        System.arraycopy(original, 0, copy2, 0, original.length);
        
        
        // SEARCHING
        System.out.println(\"\\n=== SEARCHING ===\\n\");
        int[] data = {10, 20, 30, 40, 50, 60, 70, 80, 90};
        System.out.println(\"Linear search for 50: \" + linearSearch(data, 50));
        System.out.println(\"Binary search for 50: \" + binarySearch(data, 50));
        System.out.println(\"Search for 25: \" + linearSearch(data, 25)); // -1 if not found
    }
    
    
    // ===== UTILITY METHODS =====
    
    public static int findMax(int[] arr) {
        int max = arr[0];
        for (int num : arr) {
            if (num > max) {
                max = num;
            }
        }
        return max;
    }
    
    public static int findMin(int[] arr) {
        int min = arr[0];
        for (int num : arr) {
            if (num < min) {
                min = num;
            }
        }
        return min;
    }
    
    public static int findSum(int[] arr) {
        int sum = 0;
        for (int num : arr) {
            sum += num;
        }
        return sum;
    }
    
    public static double findAverage(int[] arr) {
        return (double) findSum(arr) / arr.length;
    }
    
    public static int countValue(int[] arr, int value) {
        int count = 0;
        for (int num : arr) {
            if (num == value) {
                count++;
            }
        }
        return count;
    }
    
    public static int findIndex(int[] arr, int value) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == value) {
                return i;
            }
        }
        return -1; // Not found
    }
    
    public static void printArray(int[] arr) {
        for (int num : arr) {
            System.out.print(num + \" \");
        }
        System.out.println();
    }
    
    public static int linearSearch(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                return i;
            }
        }
        return -1;
    }
    
    public static int binarySearch(int[] arr, int target) {
        int left = 0, right = arr.length - 1;
        while (left <= right) {
            int mid = (left + right) / 2;
            if (arr[mid] == target) {
                return mid;
            } else if (arr[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return -1;
    }
}

/*
 * ARRAYS SUMMARY:
 * 
 * DECLARATION:
 * int[] numbers = new int[5];           // Array of size 5, all 0
 * int[] scores = {85, 90, 78, 92, 88}; // Initialize with values
 * 
 * ACCESSING:
 * array[index]  // 0-indexed (0 to length-1)
 * array.length  // Get size
 * 
 * ITERATION:
 * for (int i = 0; i < array.length; i++) { array[i] }
 * for (int value : array) { value }
 * 
 * OPERATIONS:
 * - Find max/min
 * - Sum/average
 * - Count occurrences
 * - Search (linear/binary)
 * - Sort
 * 
 * IMPORTANT FOR APCS:
 * - Array indexing (0-based)
 * - Enhanced for loop
 * - Bounds checking
 * - Array algorithms
 */

/**
 * LESSON 1: Searching Algorithms
 * 
 * Important for AP Computer Science A
 */

public class SearchingAlgorithms {
    
    public static void main(String[] args) {
        
        int[] data = {10, 20, 30, 40, 50, 60, 70, 80, 90, 100};
        
        System.out.println(\"Array: \");
        printArray(data);
        
        
        // LINEAR SEARCH
        System.out.println(\"\\n=== LINEAR SEARCH ===\\n\");
        System.out.println(\"Time Complexity: O(n)\");
        System.out.println(\"Space Complexity: O(1)\");
        System.out.println(\"Best for: Unsorted data, small datasets\");
        
        int target = 50;
        int indexLinear = linearSearch(data, target);
        System.out.println(\"Linear search for \" + target + \": \" + indexLinear);
        
        int notFound = linearSearch(data, 25);
        System.out.println(\"Linear search for 25: \" + notFound); // -1
        
        
        // BINARY SEARCH
        System.out.println(\"\\n=== BINARY SEARCH ===\\n\");
        System.out.println(\"Time Complexity: O(log n)\");
        System.out.println(\"Space Complexity: O(1) iterative, O(log n) recursive\");
        System.out.println(\"Requirements: Array must be SORTED\");
        System.out.println(\"Best for: Sorted data, large datasets\");
        
        int indexBinary = binarySearchIterative(data, target);
        System.out.println(\"Binary search for \" + target + \": \" + indexBinary);
        
        // Recursive binary search
        int indexBinaryRecursive = binarySearchRecursive(data, target, 0, data.length - 1);
        System.out.println(\"Binary search recursive for \" + target + \": \" + indexBinaryRecursive);
        
        
        // COMPARISON
        System.out.println(\"\\n=== ALGORITHM COMPARISON ===\\n\");
        System.out.println(\"Linear Search:\");
        System.out.println(\"  - O(n) time\");
        System.out.println(\"  - Works on unsorted arrays\");
        System.out.println(\"  - Simple implementation\");
        System.out.println(\"  - Slow for large datasets\");
        
        System.out.println(\"\\nBinary Search:\");
        System.out.println(\"  - O(log n) time\");
        System.out.println(\"  - Requires sorted array\");
        System.out.println(\"  - Faster for large datasets\");
        System.out.println(\"  - More complex\");
    }
    
    
    // LINEAR SEARCH - O(n)
    public static int linearSearch(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                return i;
            }
        }
        return -1; // Not found
    }
    
    
    // BINARY SEARCH - Iterative - O(log n)
    public static int binarySearchIterative(int[] arr, int target) {
        int left = 0, right = arr.length - 1;
        
        while (left <= right) {
            int mid = left + (right - left) / 2;
            
            if (arr[mid] == target) {
                return mid; // Found
            } else if (arr[mid] < target) {
                left = mid + 1; // Search right half
            } else {
                right = mid - 1; // Search left half
            }
        }
        return -1; // Not found
    }
    
    
    // BINARY SEARCH - Recursive - O(log n)
    public static int binarySearchRecursive(int[] arr, int target, int left, int right) {
        if (left > right) {
            return -1; // Not found
        }
        
        int mid = left + (right - left) / 2;
        
        if (arr[mid] == target) {
            return mid; // Found
        } else if (arr[mid] < target) {
            return binarySearchRecursive(arr, target, mid + 1, right);
        } else {
            return binarySearchRecursive(arr, target, left, mid - 1);
        }
    }
    
    public static void printArray(int[] arr) {
        for (int num : arr) {
            System.out.print(num + \" \");
        }
        System.out.println();
    }
}

/*
 * SEARCHING ALGORITHMS SUMMARY:
 * 
 * LINEAR SEARCH:
 * - Start from beginning, check each element
 * - Time: O(n)
 * - Space: O(1)
 * - Works on unsorted data
 * - Implementation: Simple loop
 * 
 * BINARY SEARCH:
 * - Divide and conquer approach
 * - Time: O(log n)
 * - Space: O(1) iterative, O(log n) recursive
 * - REQUIRES sorted data
 * - Much faster for large datasets
 * - Implementation: More complex
 * 
 * WHEN TO USE:
 * - For small datasets: Linear search is fine
 * - For large sorted datasets: Binary search is much better
 * - If unsure: Binary search is generally better choice
 * 
 * KEY INSIGHTS FOR APCS:
 * - Understand time complexity
 * - Binary search requires sorted array
 * - Binary search is divide-and-conquer
 * - Know trade-offs between algorithms
 */

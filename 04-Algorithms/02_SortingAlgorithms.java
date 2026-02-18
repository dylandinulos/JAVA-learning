/**
 * LESSON 2: Sorting Algorithms
 * 
 * Critical for AP Computer Science A
 */

public class SortingAlgorithms {
    
    public static void main(String[] args) {
        
        int[] data = {64, 25, 12, 22, 11, 90, 88, 45, 50, 32};
        
        System.out.println(\"Original array:\");
        printArray(data);
        
        
        // BUBBLE SORT
        System.out.println(\"\\n=== BUBBLE SORT ===\\n\");
        int[] arr1 = data.clone();
        System.out.println(\"Time: O(n²) | Space: O(1) | Stable: Yes\");
        bubbleSort(arr1);
        System.out.println(\"Sorted:\");
        printArray(arr1);
        
        
        // SELECTION SORT
        System.out.println(\"\\n=== SELECTION SORT ===\\n\");
        int[] arr2 = data.clone();
        System.out.println(\"Time: O(n²) | Space: O(1) | Stable: No\");
        selectionSort(arr2);
        System.out.println(\"Sorted:\");
        printArray(arr2);
        
        
        // INSERTION SORT
        System.out.println(\"\\n=== INSERTION SORT ===\\n\");
        int[] arr3 = data.clone();
        System.out.println(\"Time: O(n²) average, O(n) best | Space: O(1) | Stable: Yes\");
        insertionSort(arr3);
        System.out.println(\"Sorted:\");
        printArray(arr3);
        
        
        // MERGE SORT
        System.out.println(\"\\n=== MERGE SORT ===\\n\");
        int[] arr4 = data.clone();
        System.out.println(\"Time: O(n log n) | Space: O(n) | Stable: Yes\");
        mergeSort(arr4, 0, arr4.length - 1);
        System.out.println(\"Sorted:\");
        printArray(arr4);
        
        
        // QUICK SORT
        System.out.println(\"\\n=== QUICK SORT ===\\n\");
        int[] arr5 = data.clone();
        System.out.println(\"Time: O(n log n) average, O(n²) worst | Space: O(log n) | Stable: No\");
        quickSort(arr5, 0, arr5.length - 1);
        System.out.println(\"Sorted:\");
        printArray(arr5);
        
        
        // COMPARISON AND ANALYSIS
        System.out.println(\"\\n=== ALGORITHM COMPARISON ===\\n\");
        System.out.println(\"Simple Sorts (O(n²)):\");
        System.out.println(\"  Bubble: For learning, simple arrays\");
        System.out.println(\"  Selection: Minimize memory writes\");
        System.out.println(\"  Insertion: Nearly sorted data, small arrays\");
        System.out.println(\"\\nAdvanced Sorts (O(n log n)):\");
        System.out.println(\"  Merge: Guaranteed O(n log n), stable, needs extra memory\");
        System.out.println(\"  Quick: Fast average case, space-efficient, unstable\");
    }
    
    
    // BUBBLE SORT - O(n²)
    public static void bubbleSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    // Swap
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }
    
    
    // SELECTION SORT - O(n²)
    public static void selectionSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[minIdx]) {
                    minIdx = j;
                }
            }
            // Swap
            int temp = arr[i];
            arr[i] = arr[minIdx];
            arr[minIdx] = temp;
        }
    }
    
    
    // INSERTION SORT - O(n²) average
    public static void insertionSort(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            int key = arr[i];
            int j = i - 1;
            
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }
    
    
    // MERGE SORT - O(n log n)
    public static void mergeSort(int[] arr, int left, int right) {
        if (left < right) {
            int mid = left + (right - left) / 2;
            
            mergeSort(arr, left, mid);
            mergeSort(arr, mid + 1, right);
            merge(arr, left, mid, right);
        }
    }
    
    public static void merge(int[] arr, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;
        
        int[] leftArr = new int[n1];
        int[] rightArr = new int[n2];
        
        for (int i = 0; i < n1; i++) {
            leftArr[i] = arr[left + i];
        }
        for (int j = 0; j < n2; j++) {
            rightArr[j] = arr[mid + 1 + j];
        }
        
        int i = 0, j = 0, k = left;
        while (i < n1 && j < n2) {
            if (leftArr[i] <= rightArr[j]) {
                arr[k++] = leftArr[i++];
            } else {
                arr[k++] = rightArr[j++];
            }
        }
        
        while (i < n1) {
            arr[k++] = leftArr[i++];
        }
        while (j < n2) {
            arr[k++] = rightArr[j++];
        }
    }
    
    
    // QUICK SORT - O(n log n) average
    public static void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);
            
            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }
    
    public static int partition(int[] arr, int low, int high) {
        int pivot = arr[high];
        int i = low - 1;
        
        for (int j = low; j < high; j++) {
            if (arr[j] < pivot) {
                i++;
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        
        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;
        
        return i + 1;
    }
    
    
    public static void printArray(int[] arr) {
        for (int num : arr) {
            System.out.print(num + \" \");
        }
        System.out.println();
    }
}

/*
 * SORTING ALGORITHMS SUMMARY:
 * 
 * SIMPLE SORTS (O(n²)):
 * 
 * Bubble Sort:
 * - Repeatedly swap adjacent elements if in wrong order
 * - Time: O(n²)
 * - Space: O(1)
 * - Stable: Yes
 * - Use: Learning, nearly sorted data
 * 
 * Selection Sort:
 * - Find minimum, swap with current position
 * - Time: O(n²)
 * - Space: O(1)
 * - Stable: No
 * - Use: Minimize memory writes
 * 
 * Insertion Sort:
 * - Build sorted array one element at a time
 * - Time: O(n²) average, O(n) best case
 * - Space: O(1)
 * - Stable: Yes
 * - Use: Small arrays, nearly sorted data
 * 
 * ADVANCED SORTS (O(n log n)):
 * 
 * Merge Sort:
 * - Divide and conquer
 * - Time: O(n log n) guaranteed
 * - Space: O(n)
 * - Stable: Yes
 * - Use: Need guaranteed performance, need stability
 * 
 * Quick Sort:
 * - Partition and sort
 * - Time: O(n log n) average, O(n²) worst
 * - Space: O(log n)
 * - Stable: No
 * - Use: General purpose, fastest average case
 * 
 * KEY FOR APCS:
 * - Know time complexity of each
 * - Understand stable vs unstable
 * - Know when to use which
 * - Be able to trace through algorithms
 */

/**
 * LESSON 2: 2D Arrays
 * 
 * Arrays with two dimensions (rows and columns)
 * Like a table or matrix
 * Important for AP Computer Science A
 */

public class TwoDArraysLesson {
    
    public static void main(String[] args) {
        
        // DECLARING 2D ARRAYS
        System.out.println(\"=== 2D ARRAY BASICS ===\\n\");
        
        // Create 3x4 array (3 rows, 4 columns)
        int[][] matrix = new int[3][4];
        
        // Initialize with values
        int[][] grid = {
            {1, 2, 3, 4},
            {5, 6, 7, 8},
            {9, 10, 11, 12}
        };
        
        // ACCESS ELEMENTS
        System.out.println(\"Element at [0][0]: \" + grid[0][0]); // 1
        System.out.println(\"Element at [2][3]: \" + grid[2][3]); // 12
        System.out.println(\"Rows: \" + grid.length);              // 3
        System.out.println(\"Columns: \" + grid[0].length);        // 4
        
        
        // ITERATE THROUGH 2D ARRAY
        System.out.println(\"\\nAll elements:\");
        for (int row = 0; row < grid.length; row++) {
            for (int col = 0; col < grid[row].length; col++) {
                System.out.print(grid[row][col] + \"\\t\");
            }
            System.out.println();
        }
        
        // Using enhanced for loop
        System.out.println(\"\\nUsing enhanced for:\");
        for (int[] row : grid) {
            for (int value : row) {
                System.out.print(value + \"\\t\");
            }
            System.out.println();
        }
        
        
        // 2D Array OPERATIONS
        System.out.println(\"\\n=== 2D ARRAY OPERATIONS ===\\n\");
        
        int[][] data = {
            {10, 20, 30},
            {40, 50, 60},
            {70, 80, 90}
        };
        
        System.out.println(\"Sum of all elements: \" + sum2D(data));
        System.out.println(\"Maximum element: \" + findMax2D(data));
        System.out.println(\"Row 1 sum: \" + sumRow(data, 1));
        System.out.println(\"Column 0 sum: \" + sumColumn(data, 0));
        System.out.println(\"Main diagonal sum: \" + sumDiagonal(data));
        
        
        // TRANSPOSE (flip rows and columns)
        System.out.println(\"\\n=== TRANSPOSE ===\\n\");
        int[][] original = {
            {1, 2, 3},
            {4, 5, 6}
        };
        
        System.out.println(\"Original 2x3:\");
        print2D(original);
        
        int[][] transposed = transpose(original);
        System.out.println(\"\\nTransposed 3x2:\");
        print2D(transposed);
        
        
        // MATRIX ADDITION
        System.out.println(\"\\n=== MATRIX ADDITION ===\\n\");
        int[][] matrix1 = {
            {1, 2},
            {3, 4}
        };
        
        int[][] matrix2 = {
            {5, 6},
            {7, 8}
        };
        
        int[][] result = addMatrices(matrix1, matrix2);
        System.out.println(\"Matrix 1 + Matrix 2:\");
        print2D(result);
        
        
        // JAGGED ARRAYS (rows with different lengths)
        System.out.println(\"\\n=== JAGGED ARRAYS ===\\n\");
        int[][] jagged = {
            {1, 2},
            {3, 4, 5},
            {6, 7, 8, 9}
        };
        
        System.out.println(\"Jagged array (different row lengths):\");
        for (int i = 0; i < jagged.length; i++) {
            System.out.println(\"Row \" + i + \" length: \" + jagged[i].length);
            for (int j = 0; j < jagged[i].length; j++) {
                System.out.print(jagged[i][j] + \" \");
            }
            System.out.println();
        }
    }
    
    
    // ===== UTILITY METHODS =====
    
    public static int sum2D(int[][] arr) {
        int sum = 0;
        for (int[] row : arr) {
            for (int value : row) {
                sum += value;
            }
        }
        return sum;
    }
    
    public static int findMax2D(int[][] arr) {
        int max = arr[0][0];
        for (int[] row : arr) {
            for (int value : row) {
                if (value > max) {
                    max = value;
                }
            }
        }
        return max;
    }
    
    public static int sumRow(int[][] arr, int rowIndex) {
        int sum = 0;
        for (int value : arr[rowIndex]) {
            sum += value;
        }
        return sum;
    }
    
    public static int sumColumn(int[][] arr, int colIndex) {
        int sum = 0;
        for (int[] row : arr) {
            sum += row[colIndex];
        }
        return sum;
    }
    
    public static int sumDiagonal(int[][] arr) {
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i][i];
        }
        return sum;
    }
    
    public static int[][] transpose(int[][] arr) {
        int rows = arr.length;
        int cols = arr[0].length;
        int[][] result = new int[cols][rows];
        
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                result[j][i] = arr[i][j];
            }
        }
        return result;
    }
    
    public static int[][] addMatrices(int[][] m1, int[][] m2) {
        int rows = m1.length;
        int cols = m1[0].length;
        int[][] result = new int[rows][cols];
        
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                result[i][j] = m1[i][j] + m2[i][j];
            }
        }
        return result;
    }
    
    public static void print2D(int[][] arr) {
        for (int[] row : arr) {
            for (int value : row) {
                System.out.print(value + \"\\t\");
            }
            System.out.println();
        }
    }
}

/*
 * 2D ARRAYS SUMMARY:
 * 
 * DECLARATION:
 * int[][] arr = new int[3][4];                // 3 rows, 4 columns
 * int[][] grid = {{1,2,3}, {4,5,6}, {7,8,9}}; // Initialize
 * 
 * ACCESSING:
 * arr[row][col]        // Access element
 * arr.length           // Number of rows
 * arr[row].length      // Number of columns in that row
 * 
 * ITERATION:
 * for (int i = 0; i < arr.length; i++)
 *     for (int j = 0; j < arr[i].length; j++)
 *         arr[i][j]
 * 
 * Enhanced:
 * for (int[] row : arr)
 *     for (int value : row)
 *         value
 * 
 * COMMON OPERATIONS:
 * - Sum all elements
 * - Find max/min
 * - Sum row/column
 * - Sum diagonal
 * - Transpose
 * - Matrix addition
 * 
 * JAGGED ARRAYS:
 * - Different row lengths allowed
 * - int[][] arr = {{1,2}, {3,4,5}, {6,7,8,9}};
 */

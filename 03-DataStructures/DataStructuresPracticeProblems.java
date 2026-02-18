/**
 * PRACTICE PROBLEMS - Data Structures Level
 * 
 * Solve these to practice working with arrays, ArrayLists, and strings
 */

/*
 * PROBLEM 1: Array Statistics
 * 
 * Given array: {45, 23, 67, 12, 89, 34, 56, 78, 90, 32}
 * 
 * Calculate and print:
 * - Sum of all elements
 * - Average
 * - Maximum value
 * - Minimum value
 * - Number of elements greater than average
 * - Sorted array (ascending and descending)
 */


/*
 * PROBLEM 2: 2D Array Grid
 * 
 * Create 4x4 grid with random numbers (1-100)
 * 
 * Calculate and print:
 * - Sum of each row
 * - Sum of each column
 * - Sum of main diagonal
 * - Sum of anti-diagonal
 * - Total sum
 * - Maximum element and its position
 */


/*
 * PROBLEM 3: ArrayList Grade Management
 * 
 * Create ArrayList to store student grades
 * Implement methods:
 * - addGrade(grade)
 * - removeGrade(grade)
 * - getAverage()
 * - getMaxGrade()
 * - getMinGrade()
 * - getTotalGrades()
 * - displayGrades()
 * 
 * Add at least 5 grades and display stats
 */


/*
 * PROBLEM 4: String Manipulation
 * 
 * Given string: \"The Quick Brown Fox Jumps Over The Lazy Dog\"
 * 
 * a) Count occurrences of each vowel (a, e, i, o, u)
 * b) Find the longest word
 * c) Count total words
 * d) Reverse the string
 * e) Check if it's a palindrome (after removing spaces)
 * f) Replace all vowels with *
 */


/*
 * PROBLEM 5: Duplicate Finder
 * 
 * Given array: {1, 2, 3, 4, 5, 3, 2, 6, 7, 5, 8, 3}
 * 
 * Find and print:
 * - All duplicate values
 * - How many times each duplicate appears
 * - Total number of duplicates
 */


/*
 * PROBLEM 6: ArrayListToArray and Vice Versa
 * 
 * a) Convert array {10, 20, 30, 40, 50} to ArrayList
 * b) Add elements {60, 70} to ArrayList
 * c) Remove element 30 from ArrayList
 * d) Convert ArrayList back to array
 * e) Display both
 */


/*
 * PROBLEM 7: 2D Array - Spiral Pattern
 * 
 * Fill 3x3 matrix in spiral pattern starting from outside:
 * 1 2 3
 * 8 9 4
 * 7 6 5
 * 
 * Display matrix and verify spiral pattern
 */


/*
 * PROBLEM 8: String Frequency
 * 
 * Given ArrayList<String> words = {\"apple\", \"banana\", \"apple\", \"cherry\", \"banana\", \"apple\"}
 * 
 * Count frequency of each word and display:
 * apple: 3
 * banana: 2
 * cherry: 1
 */


/*
 * PROBLEM 9: 2D Array Transpose and Multiply
 * 
 * Matrix A:
 * [[1, 2],
 *  [3, 4],
 *  [5, 6]]
 * 
 * a) Find transpose of A
 * b) Multiply A by 2 (scalar multiplication)
 * c) Display both
 */


/*
 * PROBLEM 10: Anagram Checker
 * 
 * Check if two strings are anagrams (same characters, different order)
 * 
 * Examples:
 * \"listen\" and \"silent\" -> true
 * \"hello\" and \"world\" -> false
 * \"abc\" and \"cba\" -> true
 * 
 * Implement method: isAnagram(String s1, String s2)
 */


/*
 * SOLUTION HINTS:
 * 
 * PROBLEM 1:
 * - Use loop to iterate and calculate
 * - Use Arrays.sort() for sorting
 * - Count elements > average
 * 
 * PROBLEM 2:
 * - Nested loops for rows and columns
 * - Track diagonal indices separately
 * - Keep track of max and its indices
 * 
 * PROBLEM 3:
 * - Create public methods in a class
 * - Test in main method
 * - Use ArrayList methods
 * 
 * PROBLEM 4:
 * - Use charAt() to check characters
 * - Use split(\" \") to get words
 * - Use contains() and reverse logic
 * 
 * PROBLEM 5:
 * - Use HashMap or nested loops
 * - Mark duplicates as found
 * - Count occurrences
 * 
 * PROBLEM 8:
 * - Use HashMap<String, Integer>
 * - Or use separate ArrayLists for words and counts
 * 
 * PROBLEM 10:
 * - Sort characters and compare
 * - Or count character frequency
 */

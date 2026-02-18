/**
 * LESSON 4: Strings and String Manipulation
 * 
 * Important for AP Computer Science A
 */

public class StringsLesson {
    
    public static void main(String[] args) {
        
        // STRING BASICS
        System.out.println(\"=== STRING BASICS ===\\n\");
        
        String name = \"Alice\";
        String message = \"Hello, World!\";
        String empty = \"\";
        
        System.out.println(\"Name: \" + name);
        System.out.println(\"Message: \" + message);
        System.out.println(\"Empty: '\" + empty + \"'\");
        
        
        // STRING LENGTH
        System.out.println(\"\\n=== STRING LENGTH ===\\n\");
        System.out.println(\"Length of '\" + message + \"': \" + message.length());
        System.out.println(\"Is empty: \" + empty.isEmpty());
        
        
        // CHARACTER ACCESS
        System.out.println(\"\\n=== CHARACTER ACCESS ===\\n\");
        String text = \"JAVA\";
        System.out.println(\"String: \" + text);
        System.out.println(\"Char at index 0: \" + text.charAt(0)); // J
        System.out.println(\"Char at index 2: \" + text.charAt(2)); // V
        
        
        // SUBSTRING
        System.out.println(\"\\n=== SUBSTRING ===\\n\");
        String phrase = \"Hello, World!\";
        System.out.println(\"Original: \" + phrase);
        System.out.println(\"substring(0, 5): \" + phrase.substring(0, 5));     // \"Hello\"
        System.out.println(\"substring(7): \" + phrase.substring(7));           // \"World!\"
        
        
        // STRING COMPARISON
        System.out.println(\"\\n=== STRING COMPARISON ===\\n\");
        String str1 = \"Hello\";
        String str2 = \"Hello\";
        String str3 = \"HELLO\";
        
        System.out.println(\"str1.equals(str2): \" + str1.equals(str2));          // true
        System.out.println(\"str1.equals(str3): \" + str1.equals(str3));          // false
        System.out.println(\"str1.equalsIgnoreCase(str3): \" + str1.equalsIgnoreCase(str3)); // true
        System.out.println(\"str1.compareTo(str3): \" + str1.compareTo(str3));    // positive
        
        
        // CASE CONVERSION
        System.out.println(\"\\n=== CASE CONVERSION ===\\n\");
        String mixed = \"Hello, World!\";
        System.out.println(\"Original: \" + mixed);
        System.out.println(\"toUpperCase: \" + mixed.toUpperCase());
        System.out.println(\"toLowerCase: \" + mixed.toLowerCase());
        
        
        // TRIMMING AND REPLACING
        System.out.println(\"\\n=== TRIMMING AND REPLACING ===\\n\");
        String spaces = \"   Hello   \";
        System.out.println(\"Original: '\" + spaces + \"'\");
        System.out.println(\"trim(): '\" + spaces.trim() + \"'\");
        
        String sentence = \"The cat sat on the mat\";
        System.out.println(\"Original: \" + sentence);
        System.out.println(\"replace 'at' with 'og': \" + sentence.replace(\"at\", \"og\"));
        
        
        // CONTAINS, STARTS WITH, ENDS WITH
        System.out.println(\"\\n=== SEARCHING ===\\n\");
        String text2 = \"Programming in Java\";
        System.out.println(\"Text: \" + text2);
        System.out.println(\"contains 'Java': \" + text2.contains(\"Java\"));
        System.out.println(\"startsWith 'Pro': \" + text2.startsWith(\"Pro\"));
        System.out.println(\"endsWith 'Java': \" + text2.endsWith(\"Java\"));
        System.out.println(\"indexOf 'in': \" + text2.indexOf(\"in\"));
        
        
        // SPLITTING STRINGS
        System.out.println(\"\\n=== SPLITTING ===\\n\");
        String csv = \"apple,banana,orange,grape\";
        String[] fruits = csv.split(\",\");
        System.out.println(\"CSV: \" + csv);
        System.out.println(\"Split by comma:\");
        for (String fruit : fruits) {
            System.out.println(\"  \" + fruit);
        }
        
        
        // STRING CONCATENATION
        System.out.println(\"\\n=== CONCATENATION ===\\n\");
        String first = \"Java\";
        String last = \"Programming\";
        
        String concat1 = first + \" \" + last;
        String concat2 = first.concat(\" \").concat(last);
        String concat3 = String.format(\"%s %s\", first, last);
        
        System.out.println(\"Using +: \" + concat1);
        System.out.println(\"Using concat: \" + concat2);
        System.out.println(\"Using format: \" + concat3);
        
        
        // CHECKING IF STRING IS NUMERIC
        System.out.println(\"\\n=== NUMERIC CHECK ===\\n\");
        String num = \"12345\";
        String text3 = \"12abc\";
        
        System.out.println(\"Is '\" + num + \"' numeric: \" + isNumeric(num));
        System.out.println(\"Is '\" + text3 + \"' numeric: \" + isNumeric(text3));
        
        
        // PRACTICAL: COUNT CHARACTER OCCURRENCES
        System.out.println(\"\\n=== PRACTICAL EXAMPLE ===\\n\");
        String word = \"MISSISSIPPI\";
        System.out.println(\"Word: \" + word);
        System.out.println(\"Count of 'S': \" + countChar(word, 'S'));
        System.out.println(\"Count of 'I': \" + countChar(word, 'I'));
    }
    
    
    // ===== UTILITY METHODS =====
    
    public static boolean isNumeric(String s) {
        try {
            Integer.parseInt(s);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
    
    public static int countChar(String s, char c) {
        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == c) {
                count++;
            }
        }
        return count;
    }
}

/*
 * STRINGS SUMMARY:
 * 
 * COMMON METHODS:
 * length()                 // Get length
 * charAt(index)            // Get character at index
 * substring(start, end)    // Get substring
 * substring(start)         // Get from start to end
 * indexOf(str)             // Find first occurrence
 * contains(str)            // Check if contains
 * startsWith(str)          // Check if starts
 * endsWith(str)            // Check if ends
 * toUpperCase()            // Convert to uppercase
 * toLowerCase()            // Convert to lowercase
 * trim()                   // Remove leading/trailing spaces
 * replace(old, new)        // Replace all occurrences
 * split(delimiter)         // Split into array
 * equals(str)              // Compare (case-sensitive)
 * equalsIgnoreCase(str)    // Compare (case-insensitive)
 * compareTo(str)           // Compare lexicographically
 * isEmpty()                // Check if empty
 * concat(str)              // Concatenate
 * 
 * STRING CONCATENATION:
 * \"Hello\" + \"World\"          // Using +
 * \"Hello\".concat(\"World\")   // Using concat
 * String.format(\"%s %s\", a, b) // Using format
 * 
 * IMPORTANT FOR APCS:
 * - charAt() for accessing characters
 * - substring() for extracting parts
 * - indexOf() for searching
 * - split() for parsing
 * - equals() for comparing
 * - length() for validation
 */

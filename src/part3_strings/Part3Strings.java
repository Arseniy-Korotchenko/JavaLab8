package part3_strings;

/**
 * Part 3 (Optional). Strings recursively
 * All methods use str.substring(1) to pass the remaining string.
 * No index parameter.
 */
public class Part3Strings {

    // ================================================
    // Part 3.1 -- Print each character on its own line (forward)
    // Print first char, then recurse
    // ================================================
    public static void printString(String s) {
        if (s.isEmpty()) return;          // base case: nothing left
        System.out.println(s.charAt(0)); // print first character
        printString(s.substring(1));     // recurse on the rest
    }

    // ================================================
    // Part 3.2 -- Print each character backward, one per line
    // Recurse on the rest FIRST, then print the first char on the way back
    // => deepest call prints the last character first
    // ================================================
    public static void printReverseString(String s) {
        if (s.isEmpty()) return;              // base case
        printReverseString(s.substring(1));   // go to end first
        System.out.println(s.charAt(0));      // print on the way back
    }

    // ================================================
    // Part 3.3 -- Return reversed string as a new String
    // Reverse the tail first, then put the first character at the end
    // ================================================
    public static String reverseString(String s) {
        if (s.isEmpty()) return "";                           // base case
        return reverseString(s.substring(1)) + s.charAt(0); // tail reversed + head at end
    }

    public static void main(String[] args) {
        String word = "Hello, world!";

        System.out.println("=== Part 3.1 -- printString(\"" + word + "\") ===");
        printString(word);

        System.out.println("\n=== Part 3.2 -- printReverseString(\"" + word + "\") ===");
        printReverseString(word);

        System.out.println("\n=== Part 3.3 -- reverseString(\"" + word + "\") ===");
        System.out.println("Original: " + word);
        System.out.println("Reversed: " + reverseString(word));
    }
}
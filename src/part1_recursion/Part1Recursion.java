package part1_recursion;

/**
 * Part 1. Recursion Demo
 * Shows: backward count, forward count, and StackOverflowError.
 */
public class Part1Recursion {

    // ================================================
    // Part 1.1 -- Print n down to 1
    // Base case: n < 1 => stop
    // Recursive step: print current n first, then call with n-1
    // => counts downward: 9 8 7 6 ... 1
    // ================================================
    public static void printNumberBackward(int n) {
        if (n < 1) return;              // base case
        System.out.print(n + " ");
        printNumberBackward(n - 1);     // recursive call
    }

    // ================================================
    // Part 1.2 -- Print 1 up to n
    // Base case: n < 1 => stop
    // Recursive step: call with n-1 FIRST, then print n
    // => function goes all the way down to 1 first,
    //    then prints each number on the way back up
    // => output is ascending: 1 2 3 ... 9
    // ================================================
    public static void printNumber(int n) {
        if (n < 1) return;              // base case
        printNumber(n - 1);             // go down first
        System.out.print(n + " ");      // print on the way back up
    }

    // ================================================
    // Part 1.3 -- No base case => StackOverflowError
    // Every call creates a new stack frame.
    // Without a base case the stack grows until it runs out of memory.
    // => StackOverflowError
    // ================================================
    public static void noBaseCase(int n) {
        noBaseCase(n + 1);   // no base case -- infinite recursion!
    }

    public static void main(String[] args) {
        System.out.println("=== Part 1.1 -- printNumberBackward(9) ===");
        printNumberBackward(9);
        System.out.println();

        System.out.println("\n=== Part 1.2 -- printNumber(9) ===");
        printNumber(9);
        System.out.println();

        // Must be last: crashes the program with StackOverflowError
        System.out.println("\n=== Part 1.3 -- No base case (StackOverflowError) ===");
        noBaseCase(1);
    }
}
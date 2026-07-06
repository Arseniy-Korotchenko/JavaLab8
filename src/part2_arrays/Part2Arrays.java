package part2_arrays;

/**
 * Part 2. Recursion and Arrays
 * All methods take index i as starting position.
 * Base case for all: i >= array.length => nothing left to process.
 */
public class Part2Arrays {

    // ================================================
    // Part 2.1 -- Print array elements recursively
    // Prints element at i, then recurses on i+1
    // ================================================
    public static void printArray(int[] array, int i) {
        if (i >= array.length) return;    // base case: past the last element
        System.out.print(array[i] + " ");
        printArray(array, i + 1);         // move to next element
    }

    // ================================================
    // Part 2.2 -- Sum of array elements
    // Returns: current element + sum of everything after it
    // ================================================
    public static int arraySum(int[] array, int i) {
        if (i >= array.length) return 0;              // base case: 0 left to add
        return array[i] + arraySum(array, i + 1);    // current + rest
    }

    // ================================================
    // Part 2.3 -- Count how many elements equal 'targ'
    // Returns: 1 if current element matches, 0 if not, + result of the rest
    // ================================================
    public static int findCountInArray(int[] array, int targ, int i) {
        if (i >= array.length) return 0;                    // base case: nothing left
        int match = (array[i] == targ) ? 1 : 0;            // 1 if matches, 0 otherwise
        return match + findCountInArray(array, targ, i + 1);
    }

    public static void main(String[] args) {
        int[] data = {3, 7, 2, 7, 5, 7, 1, 4};
        System.out.print("Enter your target >");
        int target = 7;

        System.out.println("=== Part 2.1 -- printArray ===");
        System.out.print("Array: ");
        printArray(data, 0);
        System.out.println();

        System.out.println("\n=== Part 2.2 -- arraySum ===");
        System.out.println("Sum: " + arraySum(data, 0));

        System.out.println("\n=== Part 2.3 -- findCountInArray ===");
        System.out.println("Count of " + target + " in array: "
                + findCountInArray(data, target, 0));
    }
}
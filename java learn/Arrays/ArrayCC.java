import java.util.*;

/**
 * Array basics:
 * An array stores elements of the same type in one contiguous block of memory.
 *
 * Arrays use zero-based indexing, so the first element is at index 0.
 * The index is an offset from the start of the array.
 * For example, index 0 is 0 positions from the start and index 3 is
 * 3 positions from the start.
 */
public class ArrayCC {

    public static void main(String[] args) {
        // Two ways to create arrays
        int[] marks = new int[5];
        int[] numbers = { 1, 3, 5, 6 };
        int[] moreNumbers = { 7, 8, 9, 10, 7, 12 };
        String[] fruits = { "Apple", "Mango", "Chikuu", "Orange", "Pineapple", "Litchi" };

        // Assign values to an array created with new
        marks[0] = 85;       
        marks[1] = 90;
        marks[2] = 78;
        marks[3] = 95;
        marks[4] = 88;
        marks[5] = 74;

        // Arrays.toString() prints the values instead of an object address
        System.out.println("Marks: " + Arrays.toString(marks));
        System.out.println("Numbers: " + Arrays.toString(numbers));
        System.out.println("More numbers: " + Arrays.toString(moreNumbers));
        System.out.println("Fruits: " + Arrays.toString(fruits));

        // Access elements by index
        System.out.println("First fruit: " + fruits[0]);
        System.out.println("Last fruit: " + fruits[fruits.length - 1]);

        // Print every element using its index
        System.out.println("\nFruits with indexes:");
        for (int i = 0; i < fruits.length; i++) {
            System.out.println(i + ": " + fruits[i]);
        }

        // Enhanced for loop:; reads each element, but does not provide indexes
        System.out.println("\nNumbers using an enhanced for-loop:");
        for (int number : numbers) {
            System.out.print(number + " ");
        }
        System.out.println();

        // Update an existing element
        fruits[2] = "Cherry";
        System.out.println("\nAfter updating index 2: " + Arrays.toString(fruits));

        // Copy an array
        int[] numbersCopy = Arrays.copyOf(numbers, numbers.length);
        numbersCopy[0] = 100;
        System.out.println("Original numbers: " + Arrays.toString(numbers));
        System.out.println("Copied numbers: " + Arrays.toString(numbersCopy));

        // Arrays can contain arrays too
        int[][] matrix = {
            { 1, 2, 3 },
            { 4, 5, 6 }
        };

        System.out.println("\nTwo-dimensional array:");
        for (int row = 0; row < matrix.length; row++) {
            for (int column = 0; column < matrix[row].length; column++) {
                System.out.print(matrix[row][column] + " ");
            }
            System.out.println();
        }
    }
}

import java.util.Arrays;
import java.util.Scanner;

public class SortTheArray {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int size = scanner.nextInt();

        if (size < 0) {
            System.out.println("Array size cannot be negative.");
            scanner.close();
            return;
        }

        int[] numbers = new int[size];
        System.out.println("Enter " + size + " numbers:");
        for (int i = 0; i < size; i++) {
            numbers[i] = scanner.nextInt();
        }

        System.out.print("Sort ascending or descending (a/d): ");
        char order = scanner.next().toLowerCase().charAt(0);

        Arrays.sort(numbers);   // iski time complexity hogi =  O(n log n)  baki sbka to O(n) me hi reh jayege 
        if (order == 'd') {
            for (int i = 0, j = numbers.length - 1; i < j; i++, j--) {
                int temp = numbers[i];
                numbers[i] = numbers[j];
                numbers[j] = temp;
            }
        } else if (order != 'a') {  // single inverted comma ('') here char type of  adn u know about double inverted comma(" ") is String define and java in String is immutable
            System.out.println("Invalid choice. Sorting ascending by default.");
        }

        System.out.println("Sorted array: " + Arrays.toString(numbers));
        scanner.close();
    }
}


// Add more things to it makes more itractive it works more thins 
// to like first take user input from user size of array than gave arrray element thab u need to 
// sort assending or dessinding than its return the output "

// complexity TC = O(n log n) 
// SC = O(n)

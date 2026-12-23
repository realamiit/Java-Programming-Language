import java.util.Arrays;

public class insertionSort01 {

    public static void insertionSort(int[] numbers) {
        for (int i = 1; i < numbers.length; i++) {
            int currentValue = numbers[i];
            int previousIndex = i - 1;

            while (previousIndex >= 0 && numbers[previousIndex] < currentValue) {
                numbers[previousIndex + 1] = numbers[previousIndex];
                previousIndex--;
            }
            numbers[previousIndex + 1] = currentValue;
            System.out.println("After pass " + i + ": " + Arrays.toString(numbers));
        }
    }

    public static void main(String[] args) {
        int[] arr = {5, 4, 1, 3, 2};
        System.out.println("Starting array: " + Arrays.toString(arr));
        insertionSort(arr);
        System.out.println("Sorted array (descending): " + Arrays.toString(arr));
    }
}
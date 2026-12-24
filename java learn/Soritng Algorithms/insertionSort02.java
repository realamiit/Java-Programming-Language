import java.util.Arrays;

public class insertionSort02 {

    public static void insertionSortWithSteps(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            int current = arr[i];
            int position = i - 1;

            // Shift larger values right to make room for the current value
            while (position >= 0 && arr[position] > current) {
                arr[position + 1] = arr[position];
                position--;
            }
            arr[position + 1] = current;

            System.out.println("Pass " + i + ": " + Arrays.toString(arr));
        }
    }

    public static void main(String[] args) {
        int[] numbers = {8, 4, 1, 5, 9, 2};

        System.out.println("Starting array: " + Arrays.toString(numbers));
        insertionSortWithSteps(numbers);
        System.out.println("Sorted array:   " + Arrays.toString(numbers));
    }
}

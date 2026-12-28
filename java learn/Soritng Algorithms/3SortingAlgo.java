import java.util.Arrays;

class SortingAlgo {
    // Adjacent values ko compare karke galat order mein hon to swap karta hai.
    public static void bubbleSort(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            // Agar is round mein swap na ho, array pehle se sorted hai.
            boolean swapped = false;

            // Har round ke baad sabse bada unsorted number end mein pahunchta hai.
            for (int j = 0; j < arr.length - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;
                }
            }

            if (!swapped) {
                break;
            }
        }
    }

    // Har position ke liye baaki array mein sabse chhota number dhoondhta hai.
    public static void selectionSort(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            int smallestIndex = i;

            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] < arr[smallestIndex]) {
                    smallestIndex = j;
                }
            }

            // Sabse chhote number ko current position par rakhta hai.
            int temp = arr[i];
            arr[i] = arr[smallestIndex];
            arr[smallestIndex] = temp;
        }
    }

    // Har number ko sorted part mein uski sahi jagah par insert karta hai.
    public static void insertionSort(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            int current = arr[i];
            int j = i - 1;

            // Bade numbers ko ek jagah right shift karta hai.
            while (j >= 0 && arr[j] > current) {
                arr[j + 1] = arr[j];
                j--;
            }

            arr[j + 1] = current;
        }
    }

    public static void main(String[] args) {
        int[] numbers = {3, 6, 2, 1, 8, 7, 4, 5, 3};

        // Sorting original array ko change karti hai, isliye har algorithm ko
        // same unsorted input dene ke liye alag copy (clone) banate hain.
        int[] bubbleArray = numbers.clone();
        bubbleSort(bubbleArray);

        // Label aur sorted array ko ek line mein print karne ke liye text (String) hai.
        // Arrays.toString() int[] ko readable text, jaise "[1, 2, 3]", mein badalta hai.
        System.out.println("Bubble sort:    " + Arrays.toString(bubbleArray));

        int[] selectionArray = numbers.clone();
        selectionSort(selectionArray);
        System.out.println("Selection sort: " + Arrays.toString(selectionArray));

        int[] insertionArray = numbers.clone();
        insertionSort(insertionArray);
        System.out.println("Insertion sort: " + Arrays.toString(insertionArray));
    }
}

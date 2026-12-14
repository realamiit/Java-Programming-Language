import java.util.Arrays;

public class sellectionSort{
    public static void sellectionSort(int arr[]) {
        for(int i=0; i<=arr.length-1; i++) {
            int minPos = i;
            for(int j=i+1; j<arr.length; j++) {
                
                if(arr[minPos] > arr[j]) {
                    minPos = j;
                }
            }
            // swapp 
            int temp = arr[minPos];
            arr[minPos] = arr[i];
            arr[i] = temp;
        }
    }

    public static void printArr(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) {
                System.out.print(" ");
            }
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int arr[] = {5, 4, 1, 3, 2};

        // sellectionSort(arr);
        Arrays.sort(arr, 0, 3);
        printArr(arr);
    }
}

// Time complexity is O(n log n)

// Summary: Selection sort repeatedly finds the smallest value in the unsorted
// part of the array and swaps it into the next position. The outer loop picks
// that position, and the inner loop searches for the minimum. The array is
// sorted in place, with O(n^2) time complexity and O(1) extra space.

// Arrays.sort(arr, 0, 3);thrue this we get the output is : 1 4 5 3 2
//  this and the complexity is also reduced from O(n^2) to O(n log n)
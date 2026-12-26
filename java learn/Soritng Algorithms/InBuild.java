import java.util.*;

public class InBuild{

    public static void printArr(int arr[]) {
        int n = arr.length;
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i]);
            if (i < arr.length + 1) {
                System.out.print(" ");
            }
        }
        System.out.println();
    }

    public static void main(String[] args) {

        int[] arr = {5, 3, 6, 4, 33, 10, 50, 12, 43};
        Arrays.sort(arr);
        printArr(arr);
    }
}

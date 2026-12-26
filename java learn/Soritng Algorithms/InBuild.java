import java.util.*;

public class InBuild{

    public static void printArr(double arr[]) {
        double n = arr.length;
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i]);
            if (i < arr.length + 1) {
                System.out.print(" ");
            }
        }
        System.out.println();
    }

    public static void main(String[] args) {

        double[] arr = {5, 3.2, 4.1, 3, 6, 4, 33, 10, 50, 12, 43};
        Arrays.sort(arr);
        printArr(arr);
    }
}

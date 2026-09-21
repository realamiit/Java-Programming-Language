// import java.util.*;

/**
 * Largest in Array
 */
public class LargestArray {

    public static int getLarges(int arr[]) {
        int largererValue = Integer.MIN_VALUE; // For the (- infinity)  here we create variable 
        for (int i = 0; i < arr.length; i++) {
            if (largererValue < arr[i]) {
                largererValue = arr[i];
            }
        }
        return largererValue;
    }

    public static void main(String[] args) {
        int[] arr = { 2, 4, 50, 7, 9, 5, 13 };
    

        System.out.println("Geting Passed Number is : " + getLarges(arr));

    }

}

// For (+infinity) = Integer.MAX_VALUE;

// if we put i = 1 the we get Error Can u gees what is the error behind this 
// the error is ? the error is the type of error Execption handling (ArrayIndexOutOfBoundsException) 

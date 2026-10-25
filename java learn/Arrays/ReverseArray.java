/**
 * Reverse Array
 */
public class ReverseArray {
    public static void reverse(int arr[]) {
        int first = 0;
         int last = arr.length - 1 ; 
        // swap
        while(first < last) {
            int temp = arr[last]; 

            arr[last] = arr[first];

            arr[first] = temp;

            first++;
            last--;
        }
    }

    public static void main (String[] args) {
        int[] arr = {2, 4, 6, 7, 8, 9, 10, 25};
        reverse(arr);

//     Print
        for(int i=0; i<arr.length; i++) {
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }    
}

//  Acending to decending order output is : 25 10 9 8 7 6 4 2 

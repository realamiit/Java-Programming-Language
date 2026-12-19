/**
 * Binarry Search
 */
public class BinarrySearch {

    public static int binary_Search(int arr[], int key) {
        int start = 0, end = arr.length-1;

        while(start <= end) {
            // int mid = (start +(end-start) / 2);   // ye hmne is liye likha hai taki bade numbers me ingiger Overflow na ho that's why we use in the code

            // Comperision
            if(arr[mid] == key) {   // Found
                return mid;
            } else if(arr[mid] < key) {  // Right side me dhudhega 
                start = mid + 1;
            } else {                // Left side me dhudega 
                end = mid - 1;
            }
        }
        return - 1;
    }
    public static void main(String[] args) {

        // Binary Search ke liye Arrya of element ko sorted hona jaruri hai 
        int[] arr = {5, 15, 22, 22, 44, 63, 77, 95 , 22};  //  ((sorted Array is compalasary to perform binary search
        int key = 15;

        System.out.println("Index of the kye Of Value is : "+ binary_Search(arr, key));
    }   
}
// time Complexicity = O(log n)

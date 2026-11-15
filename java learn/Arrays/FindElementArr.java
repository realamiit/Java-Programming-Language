/**
 * Find MaxArr
 */
public class FindElementArr {
    public static int findMax(int arr[], int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                return i;
            }
        }
        return -1;
    }
    
    public static void main(String[] args) {
       int[] arr = { 22, 44, 65, 69,  66, 71, 64, 98 };
       int target = 44;
        int result = findMax(arr, target);
        System.out.println(result);
    }
}

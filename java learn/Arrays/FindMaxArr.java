/**
 * Find MaxArr
 */
public class FindMaxArr {
    public static int findMax(int arr[], int target){
        for(int i=0; i<=arr.length; i++) {
           if(arr[i] == target) {
            return i;
           } else {

            return -1;
        }
    }
    }

    public static void main(String[] args) {
        int[] arr = { 22, 44, 65, 69,  66, 71, 64 };
        int target = 44;
        findMax(arr, target);
        int result =  findMax = target;
        System.out.println(result);
        
    }
}
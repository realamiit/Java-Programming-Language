import java.util.*;
public class Question02 {
    public static int[] SumEqTarget(int arr[], int target) {
        Map<Integer, Integer> map = new HashMap<>();
        
        for (int i = 0; i < arr.length; i++) {
            int complement = target - arr[i];

            if (map.containsKey(complement)) {
                // Return both numbers as an array
                return new int[]{complement, arr[i]};
            }
            
            map.put(arr[i], i);
        }
        return new int[]{}; 
    }

    public static void main(String[] args) {
        int arr[] = {2, 7, 11, 15};
        int target = 9;
        System.out.println(Arrays.toString(SumEqTarget(arr, target)));
    }
}

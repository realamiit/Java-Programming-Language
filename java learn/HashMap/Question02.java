import java.util.*;
public class Question02 {
    public static boolean SumEqTarget(int arr[], int target) {
        Map<Integer, Integer> map = new HashMap<>();
        for(int i=0; i<arr.length; i++) {
            int complement = target - arr[i];

            if(map.containsKey(complement)) {
              return true;
            }
        map.put(arr[i], i);
        }
        return false;
    }
    public static void main(String[] args) {
        int arr[] = {2, 7, 11, 15};
        int target = 9;
        System.out.println(SumEqTarget(arr, target));

    }
}
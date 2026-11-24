import java.util.HashMap;
import java.util.Map;
// Leetcode #217. Contains Duplicate
public class containDublicate {

    public boolean ContainsDuplicate(int[] nums) {
        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            if (map.containsKey(nums[i])) {
                return true;
            }
            map.put(nums[i], 1);
        }

        return false;
    }

    public static void main(String[] args) {
        int[] nums = {1, 3, 5, 2, 1, 3, 1};
        containDublicate checker = new containDublicate();
        System.out.println(checker.ContainsDuplicate(nums));
    }
}

// time complexicty : O(n) 
//  key is Always unique 
// value is some time it can be dublicate also  
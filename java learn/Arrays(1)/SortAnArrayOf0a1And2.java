import java.util.Arrays;

public class SortAnArrayOf0a1And2 {
    // Question: Sort an array of 0's, 1's, and 2's.


    static class Solution {
        public void sortZeroOneTwo(int[] nums) {
            int low = 0;
            int mid = 0;
            int high = nums.length - 1;

            while (mid <= high) {
                if (nums[mid] == 0) {
                    swap(nums, low, mid);
                    low++;
                    mid++;
                } else if (nums[mid] == 1) {
                    mid++;
                } else {
                    swap(nums, mid, high);
                    high--;
                }
            }
        }
        private void swap(int[] nums, int i, int j) {
            int temp = nums[i];
            nums[i] = nums[j];
            nums[j] = temp;
        }
    }

//  time complexicity is O(n)  :  Each element is visited at most once
// space is also O(1) :Sorting is done in-place without extra memory
//  time complexicity is O(n)
// space is also O(1)


    public static void main(String[] args) {
        int[] nums = {2, 0, 2, 1, 1, 0};

        Solution solution = new Solution();
        solution.sortZeroOneTwo(nums);
        System.out.println(Arrays.toString(nums));
    }
}

public class bitMain02 {
    public static void main(String[] args) {
        int[] nums = {5, 7, 5, 9, 7};
       int result = 0;

       for (int num : nums) {
         result ^= num;
         
        }
        System.out.println(result);
    }
}
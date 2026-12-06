public class BItMain02 {
    public static void main(String[] args) {
        int[] nums = {5, 7, 5, 9, 9, 4, 7};
       int result = 0;

       for (int num : nums) {
         result ^= num;

        }
        System.out.println(result);

    }
}   

    //   int result = 0;
    //     result ^= 4;
    //     result ^= 6;
    //     result ^= 4;

    //   System.out.println(result);

    // this is anothe way to write it  same things without output  the output is : 6
// the output is output is 4 

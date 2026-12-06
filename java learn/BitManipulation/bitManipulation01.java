public class bitManipulation01 {
    public static void main(String[] args) {

      int[] nums = {2, 3, 2};
       int result = 0;
      for (int num : nums) {
       result ^= num;
        }

     System.out.println(result);

    }
}

// The output is : 3 because there is 
// in array in 2, 2   have there pair butt 3 is that single element that u have to suprate 
// because no have the element to pair of 3  thats 
//  why the result or output is: 3   
/**
 * Subarray Of Sum
 */
public class maxSubarrayOfSum {

    public static void maxSubarraysum(int Number[]) {
        int currValue = 0;
        int maxSum = Integer.MAX_VALUE;

        
        for (int i = 0; i < Number.length; i++) {
            int Start = i;
            for (int j = i; j < Number.length; j++) {
                int End = j;
                currValue = 0;
                for (int k = Start; k <= End; k++) {
                    // subarray sum 
                   currValue += Number[k];
                }
                System.out.println("Totam SubArraySum is "+currValue);
                if(maxSum < currValue) {
                    maxSum = currValue;
                }

    
            }
        }
        System.out.println("Max Sum is : "+ maxSum);
    }

    public static void main(String[] args) {
        int[] Number = { 2, -1, 6, -1, 7};

        maxSubarraysum(Number);
}
    
}

/*
lets discous the time complexicity 
  sabse pehele hmne aouter loop lgaya for Start and inner loop lagaya end ke liye 
  aur eek aur loopchlaya which is subArray ke sum ko jodne ke liye to the thing is 
  jb bhi kahi bhi 3 nested loop lagte hai to uski time complexicity O(n)3  == bigOh of nto the power qube 
  this is brute force Algo actualy  aage hm log isko optmise kregee 
*/
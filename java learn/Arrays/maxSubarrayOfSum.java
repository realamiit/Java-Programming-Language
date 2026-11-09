/**
 * Subarray Of Sum
 */
public class maxSubarrayOfSum {

    public static void maxSubarraysum(int[] numbers) {
        if (numbers == null || numbers.length == 0) {
            System.out.println("No elements in the array");
            return;
        }

        int currValue = 0;
        int maxSum = Integer.MIN_VALUE;
        int[] prefix = new int[numbers.length + 1];

        // Calculate prefix sums
        prefix[0] = 0;
        for (int i = 0; i < numbers.length; i++) {
            prefix[i + 1] = prefix[i] + numbers[i];
        }

        for (int start = 0; start < numbers.length; start++) {
            for (int end = start; end < numbers.length; end++) {
                currValue = prefix[end + 1] - prefix[start];

                if (currValue > maxSum) {
                    maxSum = currValue;
                }
            }
        }

        System.out.println("Max Sum is : " + maxSum);
    }
    
    public static void KadanesAlgo(int number[]){
        int maxSum = Integer.MIN_VALUE;
        int currSum = 0; 

        for(int i=0; i<number.length; i++) {
            currSum = currSum + number[i];

            if(currSum < 0) {
                currSum = 0;
            }
            maxSum = Math.max(currSum, maxSum);
        }
        System.out.println("Our max Sum is (Maximum Value) : "+maxSum);
    }

    public static void main(String[] args) {
        int[] number = { -2, -3, 4, -1, -2, 1, 5, -3, 7 };
        KadanesAlgo(number);
    }
}

//  Kadane's Algo is said two negative (-ve) numbers of sum is 0 not -ve or +ve thats it
// Because (-ve) negrative se acha (0) hai
// (+ve) +   (+ve) => (+ve)
// (big+ve) + (small-ve) => (+ve)
// ** (small+ve) + (big-ve) = (-ve) == (0)  
// Time complexicity is = O(n)

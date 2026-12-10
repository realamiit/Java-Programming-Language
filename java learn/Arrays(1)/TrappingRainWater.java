/**
 * Trapping Raim water
 */
public class TrappingRainWater {
    public static int TrappedRainWater(int hieght[]) {

        int n = hieght.length;
        if(n<=2) return 0;
        // Calculate Left Max boundary-- array
        int leftMax[] = new int[n];
        leftMax[0] = hieght[0];

        for(int i=1; i<n; i++) {
            leftMax[i] = Math.max(hieght[i], leftMax[i - 1]);
        }

        // calculate Right Max boundary - array
        int rightMax[] = new int [n];
        rightMax[n - 1] = hieght[n - 1];

        for(int i=n - 2; i>=0; i--) {
            rightMax[i] = Math.max(hieght[i], rightMax[i + 1]);
        }

        int trappedRainWater = 0;
        // Loop 
        for(int i = 0; i<n; i++) {
            // WaterLevel = min (Left Max Boundary, Right Max Boundary); 
          int waterLevel = Math.min(leftMax[i], rightMax[i]);

        //   TrappedRain water = waterLevel - height[i];
          trappedRainWater += waterLevel - hieght[i];
        }
        return trappedRainWater;

    }

    public static void main(String[] args) {

       int[] hieght = {4, 2, 0, 6, 3, 2, 7, 4, 9};  // it would be change the Size of container
       System.out.println(TrappedRainWater(hieght));
       System.out.println();
    }
}

// Time complexity is = O(n)  and this is the mptimum sollution 

// Output is : 13

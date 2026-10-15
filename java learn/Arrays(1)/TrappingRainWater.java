/**
 * Trapping Raim water
 */
public class TrappingRainWater {
    public static void TrappedRainWater(int hieght[]) {
        // Calculate Left Max boundary-- array
        int leftMax[] = new int[hieght.length];
        leftMax[0] = hieght[0];

        for(int i=1; i<hieght.length; i++) {
            leftMax[i] = Math.max(hieght[i], leftMax[i-1]);
        }

        // calculate Right Max boundary - array

        int rightMax[] = new int [hieght.length];
        rightMax[hieght.length - 1] = hieght[hieght.length - 1];

        for(int j=hieght.length - 2; j>=0; j--) {
            rightMax[i] = Math.max(hieght[j], rightMax[j - 1]);
        }

        int TrappedRainWater = 0;
        // Loop 
        for(int i = 0; i<hieght.length; i++) {
            waterLevel = Math.min(leftMax[i], rightMax[j]);
        }

    }

    public static void main(String[] args) {

       int[] hieght[] = {4, 2, 0, 6, 3, 2, 5};
    }

}
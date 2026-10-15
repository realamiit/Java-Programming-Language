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
        rightMax[0] = hieght[0];

        for(int j=1; j<hieght.length; j++) {
            rightMax[i] = Math.max(hieght[j], rightMax[j]);
        }

    }

    public static void main(String[] args) {

       int[] hieght[] = {4, 2, 0, 6, 3, 2, 5};
    }

}
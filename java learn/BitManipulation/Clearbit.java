/**
 * Clear Bit
 */
public class Clearbit {

    public static int clearBit(int number, int position) {
        // A Java int has 32 bit positions, numbered from 0 (the least significant bit).
        if (position < 0 || position >= Integer.SIZE) {
            throw new IllegalArgumentException(
                "Bit position must be between 0 and " + (Integer.SIZE - 1)
            );
        }

        
        return number & (1 << position);
    }

    public static void main(String[] args) {
        int n = 70;
        int position = 2;
        int result = clearBit(n, position);

        System.out.println("Before : " + n + " (" + Integer.toBinaryString(n) + ")");
        System.out.println("After  : " + result + " (" + Integer.toBinaryString(result) + ")");
        System.out.println("Time complexity: O(1)");
    }
}

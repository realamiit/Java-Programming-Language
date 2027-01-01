public class maximumProductSubarrayInArray {

    public static int maximumProductSubarray(int[] numbers) {
        if (numbers == null || numbers.length == 0) {
            throw new IllegalArgumentException("The array must contain at least one element");
        }

        int maxEndingHere = numbers[0];
        int minEndingHere = numbers[0];
        int maxProduct = numbers[0];

        for (int i = 1; i < numbers.length; i++) {
            int value = numbers[i];
            if (value < 0) {
                int temp = maxEndingHere;
                maxEndingHere = minEndingHere;
                minEndingHere = temp;
            }

            maxEndingHere = Math.max(value, maxEndingHere * value);
            minEndingHere = Math.min(value, minEndingHere * value);
            maxProduct = Math.max(maxProduct, maxEndingHere);
        }

        return maxProduct;
    }

    public static void main(String[] args) {
        int[] numbers = { 2, 3, -2, 4 };
        System.out.println("Maximum product of a subarray: " + maximumProductSubarray(numbers));
    }
}
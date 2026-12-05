/**
 * And Operator (&)
 */
public class andOperator {
    public static void evenOrOdd(int n) {
        if ((n & 1) == 0) {
            System.out.println("Number is Even");
        } else {
            System.out.println("Number is Odd");
        }
    }

    public static void EavenOrOdd(int n) {
        evenOrOdd(n);
    }

    public static long greatestCommonDivisor(int a, int b) {
        long x = a;
        long y = b;

        x = x < 0 ? -x : x;
        y = y < 0 ? -y : y;

        while (y != 0) {
            long remainder = x % y;
            x = y;
            y = remainder;
        }
        return x;
    }

    public static void perform(int n, int m) {
        System.out.println(greatestCommonDivisor(n, m));
    }

    public static void main(String[] args) {
        evenOrOdd(8);
        perform(12, 18);
    }
}
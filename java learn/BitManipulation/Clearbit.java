/**
 * Clear Bit
 * 
 * {(n = n & ~(1<<i))}
 */
public class Clearbit {

    public static void main(String[] args) {
        int n = 14;
        int i = 2;
        int bitmask = ~(1<<i);
        int clear = (n & bitmask);
        System.out.println(clear);

    }
}
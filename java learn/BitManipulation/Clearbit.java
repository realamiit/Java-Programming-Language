/**
 * Clear Bit
 * 
 * {(n = n & ~(1<<j))}
 */
public class Clearbit {

    public static void main(String[] args) {
        int n = 20;
        int j = 2;
        int bitmask = ~(1<<j);
        int clear = (n & bitmask);
        System.out.println(clear);

    }
}


// complexicty is O(1)

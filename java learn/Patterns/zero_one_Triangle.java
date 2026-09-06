/**
 * zero_one_Triangle : (Binary number Triangle)
 * i = outer loop (Row)
 * j = inner loop (Col)
 * logic (i+j) = even = print "1";
 * logic (i+j) = odd = print "0";
 */
public class zero_one_Triangle {

    public static void pattern(int n) {
        // outer loop
        for (int i=1; i<=n; i++) {
            for(int j=1; j<=i; j++) {
                if((i+j) % 2 == 0) {   // Eaven
                    System.out.print("1 ");
                } else {
                    System.out.print("0 ");
                }
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        pattern(6);
    }
    
}
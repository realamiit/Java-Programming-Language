/**
 * Largest in Array
 */
public class LargestArray {

    public static void pattern(int n) {
        // First half
        for(int i=1; i<=n; i++) {
            // printing Stars
            for(int j=1; j<=i; j++) {
                System.out.print("*");
            }
            // Printing Spaces
            for(int j=1; j<=2*(n-i); j++) {
                System.out.print(" ");
            }
            // printing Stars
            for(int j=1; j<=i; j++){
                System.out.print("*");
            }
            System.out.println();
        }
        // Second Half
        for(int i=n; i>=1; i--) {
            // Printing Stars
            for(int j=1; j<=i; j++) {
                System.out.print("*");
            }
            // Printing Spaces
            for(int j=1; j<=2*(n-i); j++){
                System.out.print(" ");
            }
            // printing Stars
            for(int j=1; j<=i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
       pattern(8);
    }
    
}
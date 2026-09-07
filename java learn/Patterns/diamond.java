/**
 * diamond
 */
public class diamond {

    public static void diamond_pattern(int n) {
        // First half
        // Outer Loop
        for(int i=1; i<=n; i++) {
            // Spaces Printing
            for(int j=1; j <= (n-i);j++) {
                System.out.print(" ");
            }
            // Stars Printing
            for(int j=1; j<=i; j++) {
                System.out.print(" *");
            }
            System.out.println();
        }
        // Second Half
        for(int i=n; i>=1; i--) {
            // Spaces Print
            for(int j=1; j <= (n-i); j++) {
                System.out.print(" ");
            }
            // Stars Printt
            for(int j=1; j<=i; j++) {
                System.out.print(" *");
            }
            System.out.println();
        }
    }

    // Number of stares Odd same Dimand pattern 
    public static void Odd_Diamand_Pattern(int n) {
        // Outer Loop
        for(int i=1; i<=n; i++) {
            // Spaces Printing
            for(int j=1; j <= (n-i);j++) {
                System.out.print(" ");
            }
            // Stars Printing
            for(int j=1; j<=2*(i-1)+1; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        // Second Half
        for(int i=n; i>=1; i--) {
            // Spaces Print
            for(int j=1; j <= (n-i); j++) {
                System.out.print(" ");
            }
            // Stars Printt
            for(int j=1; j<=2*(i-1)+1; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        // diamond_pattern(4);
        Odd_Diamand_Pattern(4);
    }

}
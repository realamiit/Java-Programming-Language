/**
 * Diamond Pattern: 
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

    /*
    Output is :

    *
   * *
  * * *
 * * * *
 * * * *
  * * *
   * *
    */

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

    /*
    Is pattern ka logics to same hi thha but hme odd number
     of Stars print krwana tha thats why
    the starline in we use odd number of method that was
     {(2*(i-1) / 2*(i+1))} bothe are same but as
    are need that's why we use 2*(i-1)+1
    and the same logics according to class diamond_pattern(); 

    the Output is :

      *
     ***
    *****
   *******
   *******
    *****
     ***
      *
       */

    public static void main(String[] args) {
        diamond_pattern(4);
        Odd_Diamand_Pattern(4);
    }

}
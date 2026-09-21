/**
 * Pattern 
 */
public class pattern {
    public static void pattern1(int n) {

        for(int i=0;i<=n; i++) {
            for(int j=1; j<=i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
    public static void pattern2(int n) {
        for(int i=0 ; i<=n; i++) {
            for(int j=1; j<=i; j++) {
                System.out.println("*");
            }
            System.out.print(" ");
        }
        System.out.println();
    }


    public static void main(String[] args) {
        System.out.println(pattern1(5));
        System.out.println(pattern2(7));
           
    }
}
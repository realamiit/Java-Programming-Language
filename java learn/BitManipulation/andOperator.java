import java.util.Scanner;

/**
 * And Operator (&)
 */
public class andOperator {
    public static void EavenOrOdd(int n) {
        // Scanner sc = new Scanner(System.in);

        // System.out.println("Enter your number ");
        // int n = sc.nextInt();
        if((n & 1) == 0) {
            System.out.println("Number is Eaven ");
        } else {
            System.out.println("The number is Odd");
        }
        
    }

    public static void perform(int n, int m) {
        
        while( n != m){
            if(n > m){
                // System.out.println(n);
                n = n - m;
            } else {
                m = m - n;
                // System.out.println(m);
            }
           
        }
         System.out.println(n);
    }

    public static void main(String[] args) {
    //    EavenOrOdd(8);
       perform(12 , 18);
    }
}
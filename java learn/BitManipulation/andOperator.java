import java.util.Scanner;

/**
 * And Operator (&)
 */
public class andOperator {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your number ");
        int n = sc.nextInt();
        if((n & 1) == 0) {
            System.out.println("Number is Eaven ");
        } else {
            System.out.println("The number is Odd");
        }
        sc.close();
    }
}
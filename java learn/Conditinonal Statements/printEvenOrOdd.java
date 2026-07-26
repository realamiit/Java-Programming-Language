import java.util.Scanner;

public class printEvenOrOdd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your Number");
        int num = sc.nextInt();
        if (num % 2 == 0)
            System.out.println("Your given Number is Even");
         else
            System.out.println("Your'e Enterd a Odd number Which is "+ num );
   
        sc.close();
    }
}

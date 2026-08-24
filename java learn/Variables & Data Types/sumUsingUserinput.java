import java.util.Scanner;

public class sumUsingUserinput {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your first value");
        int a = sc.nextInt();
        System.out.println("Enter your Second value");
        int b = sc.nextInt();
        int c = a+b;
        int product = a * b; // product of a&b
        int e = a - b;
        int f = a / b;

        System.out.println("The Sum of first and second value = " + c);
        System.out.println("The Multiply of first and second value = " + product);
        System.out.println("The Substitution of first and second value = " + e);
        System.out.println("The Division of first and second value = " + f);

        sc.close();
    }
}

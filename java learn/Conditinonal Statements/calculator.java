import java.util.Scanner;

public class calculator {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Your First Number");
        int number1 = sc.nextInt();
        System.out.println("Enter your Second Number");
        int number2 = sc.nextInt();
        System.out.println("kya krwana hai aapko (+, -, *, /, %)");
        char operator = sc.next().charAt(0);
        int a = number1; 
        int b = number2;

        switch(operator){
            case '+': System.out.println(a+b);
            break;
            case '-': System.out.println(a-b);
            break;
            case '*': System.out.println(a*b);
            break;
            case '/': System.out.println(a/b);
            break;
            case '%': System.out.println(a%b);
            break;
            default:  System.out.println("Wrong Operator");
        }
        sc.close();

    }
}

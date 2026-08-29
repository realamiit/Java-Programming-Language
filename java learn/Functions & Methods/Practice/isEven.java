package Practice;

import java.util.Scanner;

/**
 * isEven : 
 * if (isEven) {
 *    true
 * } else {
 *   false
 * }
 * 
 */
public class isEven {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num;
        System.out.println("Enter an Integer");

        num = sc.nextInt();
        if(isEven (num)) {
            System.out.println("Number is Even");
        } else {
            System.out.println("Number is Odd");
        }
        sc.close();
    }

    public static boolean isEven(int number) {    // function 
        if (number % 2 == 0) {
            return true;
        } else {
            return false;
        }
        
    }

    
}
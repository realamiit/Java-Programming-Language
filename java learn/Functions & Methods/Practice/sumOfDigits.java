package Practice;

import java.util.Scanner;

/**
 * sumOfDigits
 */
public class sumOfDigits {
    

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter an Intiger");
        int digits = sc.nextInt();
        System.out.println("The sum is " + sumDigits(digits));

        sc.close();
    }

    public static int sumDigits(int n) {
        int sumofDigits = 0; 
        while (n > 0) {
            int lastDigit = n % 10;
            sumofDigits += lastDigit;
            n /= 10;
        }
        return sumofDigits;
    }
}
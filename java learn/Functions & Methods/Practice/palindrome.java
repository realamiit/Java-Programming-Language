package Practice;

import java.util.Scanner;

public class palindrome {
    public static boolean isPalindrome(int number) {
        int palindrome = number; // Name into variable
        int reverse = 0;
        while (palindrome != 0) {
            int reminder = palindrome % 10;
            reverse = reverse * 10+reminder;
            palindrome = palindrome/10;
        }
        // if Original and the reverse of number is equal meanse
        // number is palindrome in java 
        if(number == reverse ){
            return true;
        }
        return false;


    }
    public static void main(String[] args) {
        System.out.println("Enter a number");
        Scanner sc = new Scanner(System.in);
        int palindrome = sc.nextInt();

        if (isPalindrome(palindrome)) {
            System.out.println("Number : "+palindrome+" is a Palindrome");
        } else {
            System.out.println("Number : "+palindrome+" is not a Palindrome");
        }
    }
}

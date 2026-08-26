package Practice;

import java.util.Scanner;

/**
 * averageOfThreeNum
 */
public class average {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       System.out.println("Enter First number");
       double x = sc.nextDouble();
       System.out.println("Enter Second number");
       double y =sc.nextDouble();
       System.out.println("Enter Third number");
       double z = sc.nextDouble();
       System.out.println("The Average Value is "+ averageOfThreeNum(x, y, z)+"\n");   
       sc.close();
    }

    public static double averageOfThreeNum(double x, double y, double z ) {
            return (x + y + z)/3;
        }
}
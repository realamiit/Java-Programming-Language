import java.util.Scanner;

public class incomeTexCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Your income to know your tex how much tex on your income: ");
        int income = sc.nextInt();
        int tex;
        // if (income <= 5L){
        //     System.out.println("0% tex on your income!");
        // } else if (income >= 5L && income <= 10L){
        //     System.out.println("20% tex on your income!");
        // } else if (income >= 10L){
        //     System.out.println("30% tex on your income!");
        // }
        if (income <= 500000){
            tex = 0;
        } else if (income <= 500000 && income < 1000000){
            tex = (int)(income * 0.2) ;
        }  else  
            tex = (int) (income * 0.3);
        
         System.out.println("Your tex is : "+tex);
        
        sc.close();
    }
}

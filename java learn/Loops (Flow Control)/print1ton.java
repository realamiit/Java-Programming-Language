import java.util.Scanner;

public class print1ton {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        int range = sc.nextInt();
        int counter = 1;
         
        while(counter <= range) {
            System.out.print(counter+" ");
            counter++;
        }
        System.out.println();
        sc.close();
    }
}

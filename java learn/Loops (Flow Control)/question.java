import java.util.Scanner;

public class question {
    public static void main(String[] args) {
        Scanner sx = new Scanner(System.in);
        
        do{
            System.out.println("Enter your nubmer : ");
            int i = sx.nextInt();

            if(i % 10 == 0){
                continue;
            }
            
            System.out.println("Number was : "+i);

        }while (true);
        
    }
}

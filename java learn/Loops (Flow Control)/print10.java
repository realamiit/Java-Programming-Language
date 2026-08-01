import java.util.Scanner;

public class print10 {
    /*
    Solve this Qustion using do while loop and break Statement also the question
    is when user gave input any number it print and
    if the user put 10 than the loop is going to break right now!!
    */
    public static void main(String[] args) {
        Scanner sx = new Scanner (System.in);
        System.out.println("Enter your number");

        do{
            int i = sx.nextInt();

            if (i % 10 == 0){
                break;
            }
            System.out.println(i);
        } while (true);

        System.out.println("Sorry U can't do it more! Enough For Today");
        sx.close();
    }
}

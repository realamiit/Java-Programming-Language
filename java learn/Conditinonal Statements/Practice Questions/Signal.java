import java.util.*;
public class Signal {
    public static void main (String[] args){
        
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Red = 2, Green = 4, Yellow = Any Number ");
        int X = sc.nextInt();
        switch (X) {
            case 2: System.out.println("Signal is Red Stop!");
                break;
            case 4: System.out.println("Signal is Yellow Ready to go!");    
                 break;
            default : System.out.println("Signal is Green Jateee rhooo!");
                break;
        }
        sc.close();
    }
}

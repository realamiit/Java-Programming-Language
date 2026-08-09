import java.util.*;

public class functionsWithParameaters {
    public static void printPattern(){
        for(int i = 0; i<=5; i++){
            for(int j=0; j<i; j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    public static void calculateSum(int a, int b){

        int sum = a+b;
        System.out.println("The Sum is: "+sum);
    }

    public static void calculateMul(int a, int b){
        
        int sum = a*b;
        System.out.println("The Sum is: "+sum);
    }

    public static void calculateDiv(int a, int b){
       
        int sum = a/b;
        System.out.println("The Sum is: "+sum);
    }

    public static void calculateSub(int a,int b){
       
        int sum = a-b;
        System.out.println("The Sum is: "+sum);
    }

    public static void calculateMod(int a, int b){
        
        int sum = a%b;
        System.out.println("The Sum is: "+sum);
    }
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Your First Number");
        int a = sc.nextInt();
        System.out.println("Enter Your Second Number");
        int b = sc.nextInt();
        calculateMod(a, b);

        sc.close();
    }
}
  
/*
  Syntax with functionsWithParameaters  (aparameater === input)

  returnType name (type param1, type param2) {
  ----body--

  return Statement;
  }
*/

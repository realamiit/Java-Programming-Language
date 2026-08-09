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

    public static void calculateSum(){

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Your First Number");
        int a = sc.nextInt();
        System.out.println("Enter Your Second Number");
        int b = sc.nextInt();
        int sum = a+b;
        System.out.println("The Sum is: "+sum);

        sc.close();
    }

    public static void calculateMul(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Your First Number");
        int a = sc.nextInt();
        System.out.println("Enter Your Second Number");
        int b = sc.nextInt();
        int sum = a*b;
        System.out.println("The Sum is: "+sum);

        sc.close();
    }

    public static void calculateDiv(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Your First Number");
        int a = sc.nextInt();
        System.out.println("Enter Your Second Number");
        int b = sc.nextInt();
        int sum = a/b;
        System.out.println("The Sum is: "+sum);

        sc.close();
    }

    public static void calculateSub(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Your First Number");
        int a = sc.nextInt();
        System.out.println("Enter Your Second Number");
        int b = sc.nextInt();
        int sum = a-b;
        System.out.println("The Sum is: "+sum);

        sc.close();
    }

    public static void calculateMod(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Your First Number");
        int a = sc.nextInt();
        System.out.println("Enter Your Second Number");
        int b = sc.nextInt();
        int sum = a%b;
        System.out.println("The Sum is: "+sum);

        sc.close();
    }
    public static void main (String[] args){
        calculateMod();
    }
}
  
/*
  Syntax with functionsWithParameaters  (aparameater === input)

  returnType name (type param1, type param2) {
  ----body--

  return Statement;
  }
*/
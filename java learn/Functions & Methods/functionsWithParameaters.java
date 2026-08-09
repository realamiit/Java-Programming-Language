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

    public static void calculatemul(int a, int b){
        
        int mul = a*b;
        System.out.println("The mul is: "+mul);
    }

    public static void calculatediv(int a, int b){
       
        int div = a/b;
        System.out.println("The div is: "+div);
    }

    public static void calculatesub(int a,int b){
       
        int sub = a-b;
        System.out.println("The sub is: "+sub);
    }

    public static int calculatemod(int a, int b){    // parameaters or formal parameaters
        
        int mod = a%b;
        return mod;
       
    }
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Your First Number");
        int a = sc.nextInt();
        System.out.println("Enter Your Second Number");
        int b = sc.nextInt();
        int mod = calculatemod(a, b);         // Arguments or actual parameaters
        System.out.println("The mod is: "+mod);

        sc.close();
    }
}
  
/*
  Syntax with functionsWithParameaters  (aparameater === input)

  returnType name (type param1, type param2) {
  ----body--

  return Statement;
  }


  Summerization: 
  There are 2 types of parameaters :
  1. Parameaters this is also knone or called normal parameaters (parameaters), also write on function defination .
  2. Actual parameaters is also knowne as arguments parameaters, it comes at when we calling function than it will comes.
*/

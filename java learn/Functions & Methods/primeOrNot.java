public class primeOrNot {

    //  this is optmiize Sollution to finde prime or not
    public static int primeornot(int n) {
        if (n <= 1) {
            return 0;
        }

        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {  // compleately divide 
                return 0;
            }
        }

        return 1;
    }

    public static boolean prime(int n) {
        // this is corner cases 
        if(n == 2) {
            return true;
        }

        for(int i = 2 ;i<= n-1; i++){
            if(n % 2 == 0) {  //  compleatley divide
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println(prime(2));
    }
}

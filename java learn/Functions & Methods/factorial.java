public class factorial {
    public static int fact(int n) {
        int  f = 1;
        for(int i=1; i<=n; i++) {
             f = f*i;
        }
        return f;   // factorial of loop
    }

    public static void main(String[] args) {
        int findFactorial = fact(5);
        System.out.println(findFactorial);
    }
}

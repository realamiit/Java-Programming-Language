public class AssignmentOperators {
    public static void main(String[] args) {
        int A = 10;
        // A = A + 10;
        A += 10;  // it is little bit faster than 
        System.out.println(A);
        
        int B = 5;
        // B = B - 5;
        B -= 5; // it is little bit faster than
        System.out.println(B);

        int C = 4;
        // C = C *= 4;
        C *= 4; // it is little bit faster than
        System.out.println(C);

        int D = 9;
        // D = D / 9;
        D /= 9; // it is little bit faster than
        System.out.println(D);

        int M = 9;
        // M = M % 9;
        M %= 3;  // it is little bit faster than
        System.out.println(M);
    }
}

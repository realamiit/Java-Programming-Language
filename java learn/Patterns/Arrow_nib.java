public class Arrow_Nib {
    public static void butter(int n) {
        // First half
        for (int i = 1; i <= n; i++) {
            // star
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }

            // spaces
            for (int j = 1; j <=  (n - i); j++) {
                System.out.print(" ");
            }

            // stars
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }

            System.out.println();

        }
        // Second half
        for (int i = n; i >= 1; i--) {
            // Stars
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            // Spaces
            for (int j = 1; j <= 2*hashCo(n - i); j++) {
                System.out.print(" ");
            }
            // STars
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

       
    }

    public static void main(String[] args) {
        butter(6);
    }
}

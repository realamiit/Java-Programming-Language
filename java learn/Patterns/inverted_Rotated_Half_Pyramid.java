/**
 * inverted_Rotated_Half_Pyramid
 */
public class inverted_Rotated_Half_Pyramid {

    public static void inverted_Rotated(int n) {
        for (int i = 1; i <= n; i++) {

            // Spaces
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }

            // Stars
            for (int j = 1; j <= i; j++) {
                System.out.print("*");

            }
            System.out.println();
        }
    }

    public static void Half_Pyramid(int n) {
        for (int i = 1; i <= n; i++) {

            // Spaces
            for (int j = 1; j <= n - 1; j++) {
                System.out.print(" ");
            }

            // Stars
            for (int j = 1; j <= i; j++) {
                System.out.print("*");

            }
            System.out.println();
        }
    }

    public static void Pyramid(int n) {
        for (int i = 1; i <= n; i++) {

            // Spaces
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }

            // Stars
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");

            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        inverted_Rotated(10);
        Half_Pyramid(6);
        Pyramid(13);
    }
}
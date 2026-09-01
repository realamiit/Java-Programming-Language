/**
 * inverted_Rotated_Half_Pyramid_With_number
 */
public class inverted_Rotated_Half_Pyramid_With_number {

    public static void invert_Rotate_Half_Pyramid_With_num(int n) {
        for(int i=1; i<=n; i++) {
            for(int j=1; j<=n+1; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j<=i; j++) {
                System.out.print(i++);
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        invert_Rotate_Half_Pyramid_With_num(6);
    }
    
}
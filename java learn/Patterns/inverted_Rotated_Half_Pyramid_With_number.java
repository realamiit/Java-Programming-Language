/**
 * inverted_Rotated_Half_Pyramid_With_number
 */
public class inverted_Rotated_Half_Pyramid_With_number {

    public static void invert_Rotate_Half_Pyramid_With_num(int n) {
        // Outerr Loop
        for(int i=1; i<=n; i++) {
            // Innner Loop
            for(int j=1; j<=n-i+1; j++) {
                System.out.print(j+" ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        invert_Rotate_Half_Pyramid_With_num(6);
    }
    
}
public class floydsTriangle {

    public static void floyds_triangle(int n) {
        int counter = 1;
        // Outer Loop
        for (int i = 1; i<=n; i++) {
            // Inner Loop : How many times will counter print
            for (int j=1; j<=i; j++) {
                System.out.print(counter+" ");
                counter++;
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        floyds_triangle(5);
    }
};

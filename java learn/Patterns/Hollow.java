public class Hollow {
    // By creating Method
    public static void hollow_rectangle(int totRow, int totCols) {
        // Outer Loop
        for(int i = 1; i <= totRow; i++) {
           // inner Loop
            for(int j = 1; j <= totCols; j++) {
                // cell (i,j)
                if(i == 1 || i == totRow || j == 1 || j == totCols) {
                    // Boundary cell
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        // call Method
        hollow_rectangle(4,5);
    }
}

/**
 * Hollow Rectangle
 */
// public class Hollow {

//     public static void main(String[] args) {
//         int R = 6;
//         int C = 5;
//         // outer loop
//         for(int i = 1; i <= R; i++) {
//             // inner loop
//             for(int j = 1; j <= C; j++) {
//                 // cell in ve can access (i, j)
//                 if(i == 1 || i == R || j == 1 || j == C) {
//                     // here we can access the Boundary of the hollow_Rectangle
//                     System.out.print("*");
//                 } else {
//                     System.out.print(" ");
//                 }
//             }
//             System.out.println();
//         }
//     }
// }

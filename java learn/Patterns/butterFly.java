/**
 * ButterFly
 */
public class butterFly {
    public static void ButterFly(int n) {
        // first half
        for (int i = 1; i <= n; i++) {
            // Stars = i
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }

            // Spaces 2*(n-i)
            for (int j = 1; j <= 2 * (n - i); j++) {
                System.out.print(" ");
            }
            // Stars - i
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();

        }

        // Second Half

        for (int i = n; i >= 1; i--) {
            // Stars - i
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }

            // Spaces 2*(n-i)
            for (int j = 1; j <= 2 * (n - i); j++) {
                System.out.print(" ");
            }

            // Stars - i
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

    }

    public static void main(String[] args) {
        ButterFly(4);
    }

}

/*
First - half
 in this pattern of Behind the logics is First we had to print Stat  thant Spaces than Star 
 For printing Star is too much easy according to are previous patterns and the behind the logics of Spaces is 2*(n-i)
 than agraon print stars.

 This ia the Second half:
 we have to change are first outer loop and tis is most important (For the mirror) we have to change are entire code the outer loop (n into 1)
 amd also the itration is (i--) than innter codes are same to same 
 for the example is :
 for(int i=n; i>=1; i--)

*/
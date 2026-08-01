/**
 * reverseOfNumber
 */
public class reverseOfNumber {

    public static void main(String[] args) {
        int num = 235778;

        while (num > 0) {
            int rev = num % 10;
            System.out.print(rev + " ");
            num = num / 10;
            // num/=10
        }
        System.out.println(num);
    }
}
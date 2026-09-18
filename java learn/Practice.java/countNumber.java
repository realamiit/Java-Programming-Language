/**
 * countNumber
 */
public class countNumber {

    public static void main(String[] args) {
        int n = 456778;
        int count = 0;
        while(n>0) {
            count++;

            n = n /10;
        }
        System.out.println(count);
    }
}
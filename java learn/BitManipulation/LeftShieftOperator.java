/**
 * Left Shieft Operator  (<<)
 */
public class LeftShieftOperator {

    public static void main(String[] args) {
        int a = 11;
        int i = 2;
        int mask = a<<i;
        if((a & mask) == 0) {
            System.out.println("Non Set");
        } else {
            System.out.println("Set");
        }

    }
}
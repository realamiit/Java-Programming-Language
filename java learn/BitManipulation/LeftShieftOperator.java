/**
 * Left Shieft Operator  (<<)
 */
public class LeftShieftOperator {
    public static void SetOrNonSet(int a) {
        
        int i = 2;
        int mask = a<<i;
        if((a & mask) == 0) {
            System.out.println("Non Set");
        } else {
            System.out.println("Set");
        }
    }

    public static void NewBit(int a) {
        int i = 2;
        int mask = 1<<i;
        if( a != mask) {  // here the operator checks whether two values are different or not

            System.out.println("new bit is : ");
        }
    } 
/*  */
    public static void main(String[] args) {
        SetOrNonSet(18);

        NewBit(13);
    }
}

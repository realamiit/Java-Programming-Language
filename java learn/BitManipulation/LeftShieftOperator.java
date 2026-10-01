/**
 * Left Shieft Operator  (<<)
 */
public class LeftShieftOperator {
    public static void Set_or_Non_Set(int a) {
        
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
        if( a != mask) {

            System.out.println("new bit is : ");
        }
    } 
/*  */
    public static void main(String[] args) {
        Set_or_Non_Set(18);

        NewBit(13);
    }
}

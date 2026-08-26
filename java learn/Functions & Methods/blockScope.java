/**
 * blockScope => in block scope we can't  do/access upr ya niche ise hi block scope bolte hain
 */
public class blockScope {

    public static void main(String[] args) {
        int p =46;
        {
            int s = 44;        // this is the block scope 
            System.out.println(p);  // we can access in any blocks
        }

        System.out.println(p);
    }
}
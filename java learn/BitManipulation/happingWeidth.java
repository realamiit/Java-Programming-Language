/**
 * happingWeidth
 */
public class happingWeidth {
    public static void happingWiedth(int n) {

    int count = 0;
        while(n>0){
            if((n&1) == 0) {
                count++;
            }
            n = n>>1;   // bitwise left shift(<<)
        }
        System.out.println(count);
    }
    public static void main(String[] args) {
        happingWiedth(9);
    }
}
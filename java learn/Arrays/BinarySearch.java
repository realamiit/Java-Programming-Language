/**
 * BinarySearch
 */
public class BinarySearch {

    public static int Binary_Search(int number[], int target) {
        for(int i=0; i<number.length; i++) {
            if(number[i] == target) {
                return i;
            }

        }
        return -1;
    }

    public static void main(String[] args) {
        int[] number = { 2, 4, 5, 6, 9, 4, 3, 1, 44, 12, 11 };
        int target = 9;

        int index = Binary_Search(number, target);
        if(index == -1) {
            System.out.println("Not Avilable");
        } else {
            System.out.println("Your targeted number is:"+index);
        }
        System.out.println("the Target element is "+ target);
    }
}

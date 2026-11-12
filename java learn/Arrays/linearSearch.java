/**
 * Linear Search
 */
public class linearSearch {

    public static int Linear_Search(int numbers[] , int target) {     
    //     for(int i=0; i < numbers.length; i++){
    //         if(numbers[i] == target) {
    //           return i;
    //         }   
    //     }
    //      return -1;
    // }

    // public static void main(String[] args) {
    //     int[] numbers = { 22, 44, 23, 55, 33, 77,25, 87, 67, 55, 54 };
    //     int target = 33;

    //     int index = Linear_Search(numbers, target);
    //     if(index == -1) {
    //         System.out.println("Not found");
    //     } else {
    //         System.out.println("Targeted is at index : " + index);
    //     }

    for(int i =0; i<=n ; i++) {
        if(number[i] == target ) {
            return i;
        }
    }
    return -1;
    }


    public static void main(String[] args) {
        int[] numbers = { 22, 44, 23, 55, 33, 77,25, 87, 67, 55, 54 };
        int target = 44;
        int index = Leanear_Search(numbers, target );

        System.out.println(index);


    }

    }


// Time Complexicity is : O(n) becaue our for loop go with n times that's why O(n)
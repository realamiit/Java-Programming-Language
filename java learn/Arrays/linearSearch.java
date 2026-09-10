/**
 * linearSearch
 */
public class linearSearch {

    public static int Linear_Search(int numbers[] , int target) {
        
        
        for(int i=0; i < numbers.length; i++){

            if(numbers[i] == target) {
              return i;
            } 
            
        }
         return -1;
    }

    public static void main(String[] args) {
        int[] numbers = { 22, 44, 23, 55, 33, 77,25, 87, 67, 55, 54 };

        int index = Linear_Search(numbers, 25);
        if(index == -1) {
            System.out.println("not found");
        } else {
            System.out.println("Targeted is at index : " + index);
        }

        
    }
}
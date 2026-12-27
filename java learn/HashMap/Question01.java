// Given an array, find the first number that appears only once.
// output is: 2
import java.util.*;

public class Question01 {
    public static void main(String[] args) {

        Map<Integer, Integer> map = new HashMap<>();
        int[] arr = {4, 5, 1, 2, 1, 4, 5};
        for (int num : arr) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        
        if(map.get(num) == 1 ) {
            System.out.println(num);
            break,
        }
    }
}
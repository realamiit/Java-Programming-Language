import java.util.*;
// Question: Array mein har number kitni baar aaya hai?

public class Hashmap02{
    public static void main(String[] args) {
        HashMap<String, Integer> map = new HashMap<>();

        map.put(1, "Amit");
        map.put(1, "Rohit");
        map.put(2, "Rahul");
        map.put(10, "Aman");

        System.out.println(map);

  
        
    }
}
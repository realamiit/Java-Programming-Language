import java.util.*;

public class Hashmap01{
    public static void main(String[] args) {
        HashMap<Integer, String> map = new HashMap<>();

        map.put(1, "Amit");
        map.put(2, "Akash");
        map.put(3,"Siddarth");

        System.out.println(map.get(1));

        System.out.println(map.containsKey(3));

        map.remove(1);
        System.out.println(map.get(1));
    }
}


// put(key,value) => Insert/update

// get(key) => Value nikaalna  tc is: O(1) 

// remove(key) => Delete karna

// containsKey(key) => Key check karna

// containsValue(value) => Value check karna

// size() => Total entries

// isEmpty() => Map empty hai ya nahi
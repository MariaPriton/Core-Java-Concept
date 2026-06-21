package JavaCollections;


import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class MapExample {
    public static void main(String[] args) {
        HashMap<String, Integer> scores = new HashMap<>();
        scores.put("Alice", 90);
        scores.put("Bob", 85);
        System.out.println(scores);

        System.out.println("Alice's score: " + scores.get("Alice"));
//👉 Advantage: Fast lookups, ideal for general key-value storage.

        LinkedHashMap<String, String> order = new LinkedHashMap<>();
        order.put("1", "Laptop");
        order.put("2", "Phone");
        order.put("3", "Tablet");

        System.out.println(order); // Maintains insertion order
//👉 Advantage: Predictable iteration order, useful for APIs returning ordered JSON.


//        For Desc order Key
//        TreeMap<String, Integer> ranking = new TreeMap<>(Collections.reverseOrder());
        TreeMap<String, Integer> ranking = new TreeMap<>();
        ranking.put("Charlie", 3);
        ranking.put("Alice", 1);
        ranking.put("Bob", 2);

        System.out.println(ranking); // Sorted by key always by key in ascending order by default
//        👉 Advantage: Keys always sorted, great for leaderboards or dictionaries.


        Hashtable<String, String> table = new Hashtable<>();
        table.put("Key1", "Value1");
        table.put("Key2", "Value2");

        System.out.println(table);
//        👉 Advantage: Thread-safe, but considered legacy (use ConcurrentHashMap instead).



        ConcurrentHashMap<String, String> cache = new ConcurrentHashMap<>();
        cache.put("token123", "UserA");
        cache.put("token456", "UserB");

        System.out.println(cache);
//        👉 Advantage: High-performance thread-safe map, widely used in Spring Boot for caching and shared state.




    }
}






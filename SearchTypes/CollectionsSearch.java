package SearchTypes;

import java.util.*;

public class CollectionsSearch {
    /*🔎 6. Search in Collections (Java API)
Java provides built‑in search methods:

Collections.binarySearch(list, key)

Arrays.binarySearch(array, key)*/
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1, 3, 5, 7, 9);
        int index = Collections.binarySearch(list, 7);
        System.out.println(index); // Output: 3
    }
}

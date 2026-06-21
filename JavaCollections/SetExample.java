package JavaCollections;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.TreeSet;

public class SetExample {
    public static void main(String[] args) {
//        Order may be changed
        HashSet<String> tags = new HashSet<>();
        tags.add("Spring");
        tags.add("Boot");
        tags.add("Java");
        tags.add("Spring"); // Duplicate ignored
        tags.add("Priton");

        // Iteration order is NOT guaranteed
        System.out.println("HashSet tags: " + tags);

        for (String tag : tags) {
            System.out.println("Tag: " + tag);
        }

//Maintain Order As per insertion
        LinkedHashSet<String> tags1 = new LinkedHashSet<>();
        tags1.add("Spring");
        tags1.add("Boot");
        tags1.add("Java");
        tags1.add("Spring"); // Duplicate ignored
        tags1.add("Priton");

        // Iteration order is preserved
        System.out.println("LinkedHashSet tags: " + tags1);

        for (String tag : tags1) {
            System.out.println("Tag: " + tag);
        }


        // TreeSet stores elements in sorted order and ensures uniqueness
        TreeSet<Integer> scores = new TreeSet<>();

        // Adding scores (duplicates will be ignored)
        scores.add(85);
        scores.add(92);
        scores.add(75);
        scores.add(85); // Duplicate ignored

        // Printing sorted scores
        System.out.println("Sorted scores: " + scores);
        // Output: [75, 85, 92]

        // Getting highest and lowest scores
        System.out.println("Top score: " + scores.last());   // Highest score
        System.out.println("Lowest score: " + scores.first()); // Lowest score

        // Iterating through scores in ascending order
        for (Integer score : scores) {
            System.out.println("Score: " + score);
        }

        // Example: finding scores greater than a threshold
        System.out.println("Scores above 80: " + scores.tailSet(80));

    }



}





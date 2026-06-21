package Stream;

import java.util.*;
import java.util.stream.*;
import java.time.Duration;
import java.time.Instant;

public class StreamBenchmark {
    public static void main(String[] args) {
        // Large dataset
        List<Integer> numbers = new ArrayList<>();
        for (int i = 1; i <= 10_000_000; i++) {
            numbers.add(i);
        }

        // Sequential Stream Timing
        Instant startSeq = Instant.now();
        long seqCount = numbers.stream()
                               .map(n -> n * n)
                               .filter(n -> n % 2 == 0)
                               .count();
        Instant endSeq = Instant.now();
        System.out.println("Sequential Stream Count: " + seqCount);
        System.out.println("Sequential Time: " + Duration.between(startSeq, endSeq).toMillis() + " ms");

        // Parallel Stream Timing
        Instant startPar = Instant.now();
        long parCount = numbers.parallelStream()
                               .map(n -> n * n)
                               .filter(n -> n % 2 == 0)
                               .count();
        Instant endPar = Instant.now();
        System.out.println("Parallel Stream Count: " + parCount);
        System.out.println("Parallel Time: " + Duration.between(startPar, endPar).toMillis() + " ms");
    }
}

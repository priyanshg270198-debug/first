

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class SlicingStrings {

    public static void main(String[] args) {
        String st = "example"; // Input string

        // Generate substrings and sort by length using Streams
        List<String> sortedSubstrings = IntStream.range(1, st.length())
                .mapToObj(i -> st.substring(1, i) + st.substring(i + 1)) // Remove character at index i
                .sorted((s1, s2) -> Integer.compare(s1.length(), s2.length())) // Sort by length
                .collect(Collectors.toList()); // Collect into a List

        // Print the sorted substrings
        System.out.println("Sorted substrings by length:");
        sortedSubstrings.forEach(System.out::println);

    }
}
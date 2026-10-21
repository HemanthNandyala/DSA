package StreamsProblems;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class FindLongestString9 {
     static void main(String[] args) {
         List<String> strings = Arrays.asList("apple", "banana", "orange","grape", "kiwi");
         Optional<String> longestString = strings.stream().max(Comparator.comparing(String::length));
         System.out.println(longestString);














         Optional<String> output = strings.stream().max(Comparator.comparing(String::length).thenComparing(Comparator.naturalOrder()));
         //System.out.println("LongestString " + output);
         output.ifPresent(System.out::println);

         //Using reduce
         Optional<String> maxString = strings.stream().reduce((s1,s2) ->s1.length() > s2.length() ? s1:s2);
         maxString.ifPresent(System.out::println);

    }
}

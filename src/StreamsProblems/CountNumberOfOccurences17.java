package StreamsProblems;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class CountNumberOfOccurences17 {
    static void main() {
        List<String> strings = Arrays.asList("java scala ruby", "java react spring java");
        String targetWord = "java";
        long countOfOcc = strings.stream().flatMap(str -> Arrays.stream(str.split(" "))).filter(word -> word.equals(targetWord)).count();
        System.out.println(countOfOcc);
        Map<String, Long> map = strings.stream().flatMap(str -> Arrays.stream(str.split(" "))).collect((Collectors.groupingBy(s ->s ,  Collectors.counting())));
        long specificStringCount = strings.stream().flatMap(str -> Arrays.stream(str.split(" "))).filter(w -> w.equals(targetWord)).count();
        System.out.println(specificStringCount);

        System.out.println(map);
    }
}

package StreamsProblems;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class FlatMapSentences {
    static void main() {
        List<String> sentences = Arrays.asList(
                "Java is great for backend development",
                "Every backend developer loves writing Java",
                "A good developer loves backend development"
        );

        Map<String, Integer> mappp = sentences.stream().flatMap(word -> Arrays.stream(word.split(" "))).collect(Collectors.groupingBy(word->word,
                Collectors.summingInt(ele -> 1)));
      List<String> list =   mappp.entrySet().stream().filter(map -> map.getValue()>1).map(ele -> ele.getKey()).collect(Collectors.toList());
    }
}

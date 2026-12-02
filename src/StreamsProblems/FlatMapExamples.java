package StreamsProblems;
import java.util.*;
import java.util.stream.*;
public class FlatMapExamples {
    static void main() {

                List<String> sentences = Arrays.asList(
                        "Java is great for backend development",
                        "Every backend developer loves writing Java",
                        "A good developer loves backend development"
                );
               // List<String> dup = findDuplicates(sentences);
        Map<String,Integer> sup = findDuplicates(sentences);
        System.out.println(sup);
    }

  //  public static List<String> findDuplicates(List<String> sentences)
    public static Map<String,Integer> findDuplicates(List<String> sentences)
    {
       Map<String, Integer>  mapp = sentences.stream().flatMap(sentence -> Arrays.stream(sentence.split(" ")))
                .collect(Collectors.groupingBy(word -> word, Collectors.summingInt(ele -> 1)));

       List<String> result = mapp.entrySet().stream().
               filter(ele -> ele.getValue() > 1)
               .map(ele -> ele.getKey()).collect(Collectors.toList());

        Map<String,Integer> t = mapp.entrySet().stream().
                filter(ele -> ele.getValue() > 1).collect(Collectors.toMap(Map.Entry::getKey,Map.Entry::getValue));
        return t;

    }
}

package StreamsProblems;

import java.util.Arrays;
import java.util.List;

public class FilterIntegers {
    static void main() {
        List<String> list = Arrays.asList("10", "apple", "20", "orange", "-5", "test");
         list.stream().filter(s->s.matches("-?\\d+")).map(Integer::parseInt).toList().forEach(System.out::println);
      //  System.out.println(listt);
    }
}

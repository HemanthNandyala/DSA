package StreamsProblems;

import java.util.Arrays;
import java.util.List;

public class BoxedUsage {
    static void main() {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        List<Integer> list =  numbers.stream().filter(i-> i%2 ==0).mapToInt(i-> i*i).boxed().toList();
        System.out.println(list);

    }
}

package StreamsProblems;

import java.util.Arrays;
import java.util.List;

public class ReduceProblems21 {
    static void main() {
        List<Integer> numbers = Arrays.asList(5, 100, 15, 20);
      //  int sum = numbers.stream().reduce(0,(a,b) ->(a+b));
        int max = numbers.stream().reduce(Integer.MIN_VALUE, (a,b)-> a>b ? a:b);
        //System.out.println(sum);
        System.out.println(max);

    }
}

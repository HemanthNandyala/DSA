package StreamsProblems;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class FindMaxNumber {
    static void main() {
        List<Integer> numbers = Arrays.asList();
        Optional<Integer> maxNumber = numbers.stream().max(Comparator.naturalOrder());
        int maxIntNumber = numbers.stream().max(Comparator.naturalOrder()).orElse(0);
        System.out.println("maxNumber " + maxNumber);
        System.out.println("maxIntNumber " + maxIntNumber);

    }
}

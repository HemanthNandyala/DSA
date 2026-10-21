package StreamsProblems;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class SortedElements {
    static void main() {
        List<Integer> input = Arrays.asList(11, 11, 1, 3, 5, 6, 5);
        List<Integer> desc = input.stream().sorted(Comparator.reverseOrder()).toList();
        System.out.println(desc);

        List<Integer> sortedElementListdesc = input.stream().distinct().sorted(Comparator.reverseOrder()).toList();
        List<Integer> sortedElementListascen = input.stream().distinct().sorted(Comparator.naturalOrder()).toList();
        System.out.println(sortedElementListdesc);
        System.out.println(sortedElementListascen);

        List<Double> decimalList = Arrays.asList(12.45, 23.58, 17.13, 42.89, 33.78, 71.85, 56.98, 21.12);
        List<Double> sorteddecimalList = decimalList.stream().sorted(Comparator.reverseOrder()).toList();
        System.out.println(sorteddecimalList);

    }
}

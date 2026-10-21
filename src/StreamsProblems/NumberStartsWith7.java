package StreamsProblems;

import java.util.Arrays;
import java.util.List;

public class NumberStartsWith7 {
    static void main() {
        List<Integer> numbers = Arrays.asList(10, 12, 20, null, 19, 30);
        List<Integer> numbersListStartsWithOne =  numbers.stream().filter(element -> String.valueOf(element).startsWith("1")).toList();
        System.out.println("Count size: " + numbersListStartsWithOne.size());
        System.out.println("Count : " + numbersListStartsWithOne.stream().count());
        System.out.println(numbersListStartsWithOne);

        List<Integer> two =  numbers.stream().filter(x-> String.valueOf(x).startsWith("2")).toList();
        System.out.println(two);
    }
}

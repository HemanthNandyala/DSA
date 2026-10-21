package StreamsProblems;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class TopThree11And12 {
    static void main() {

        List<Integer> listOfIntegers = Arrays.asList(71, 18, 42, 21, 67, 32, 95, 14, 56, 87);
        List<Integer> topThreeInt = listOfIntegers.stream().sorted(Comparator.reverseOrder()).limit(3).toList();
        //Get third element from list
        Optional<Integer> thirdTopElement = listOfIntegers.stream().sorted(Comparator.reverseOrder()).limit(3).skip(2).findFirst();
        System.out.println(topThreeInt);
        System.out.println("thirdTopElement : " + thirdTopElement);

    }
}

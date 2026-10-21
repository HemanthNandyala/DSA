package StreamsProblems;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class CheckAllEven6 {
    static void main() {
        List<Integer> numbers = Arrays.asList(2, 41, 6, 8, 10);
        boolean status = numbers.stream().allMatch(i->i%2 == 0);
        List<Integer> evenNumbers = numbers.stream().filter(i->i%2 ==0).limit(2).toList();
        Optional<Integer> firstEvenNumber = numbers.stream().filter(i->i%2 ==0).findFirst();
        System.out.println(status);
        System.out.println(evenNumbers);
        System.out.println(firstEvenNumber);

        //Use any string
        List<String> nameList = Arrays.asList("Banana", "Apple", "Cat", "Andrew");
        boolean checkAnyStringStartsWithA = nameList.stream().anyMatch(element ->element.startsWith("A"));
        System.out.println(checkAnyStringStartsWithA);


    }
}

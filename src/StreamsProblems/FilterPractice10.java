package StreamsProblems;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class FilterPractice10 {
    static void main() {
        List<Integer> list = Arrays.asList(1,15,0,2,3,98,32);
        List<Integer> filteredList = list.stream().map(i-> i*i*i).filter(ele-> ele>50).toList();
        System.out.println(filteredList);
//List of list to List conversion
        List<List<Integer>> nums = List.of(List.of(1, 2), List.of(3, 4));
        List<Integer>  output= nums.stream().flatMap(sub -> sub.stream()).toList();
        System.out.println(output);
        //Distinct characters from list of words

        List<String> inputList = Arrays.asList("java", "scala");
        List<String> distinctChar = inputList.stream().flatMap(word -> Arrays.stream(word.split(""))).distinct().toList();
        System.out.println("distinctChar : " + distinctChar);
//Longest word
        List<String> words = Arrays.asList("apple", "banana", "orange", "pineapple", "blueberry");
        int maxLength = words.stream().max((a1,a2) -> (a1.length() -a2.length())).get().length();
        List<String> longestWords = words.stream().filter(word -> word.length() == maxLength).toList();
        System.out.println("Longest words list : " + longestWords);

        words.stream().max((a1,a2)->(a1.length()-a2.length())).get().length();




    }

}

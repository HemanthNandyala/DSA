package StreamsProblems;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class RemoveDuplicates1 {
    static void main() {
        List<Integer> input = Arrays.asList(1, 2, 3, 2, 4, 3, 5, 1);
 input.stream().distinct().forEach(System.out::println);
        HashSet<Integer> set = new HashSet<>();
        List<Integer> out = input.stream().filter(set::add).toList();
        System.out.println(out);
       // List.of()

      //  List<Integer> arra = Arrays.asList(1,2,3,4,5,3,1);
      // List<Integer> out =  arra.stream().distinct().toList();

     /*With Hashset
        HashSet<Integer> output = new HashSet<>();
        for(Integer i: input)
        {
            output.add(i);
        }

        System.out.println(output); */

       /* HashSet<Integer> set = new HashSet<>();
        List<Integer> output = input.stream().filter(set::add).collect(Collectors.toList());
        System.out.println(output); */

//        List<Integer> output= input.stream().distinct().toList();
//        System.out.println(output);
    }
}

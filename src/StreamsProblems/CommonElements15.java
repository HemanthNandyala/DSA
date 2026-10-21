package StreamsProblems;

import java.util.Arrays;
import java.util.List;

public class CommonElements15 {
    static void main() {
        List<Integer> list1 = Arrays.asList(71, 21, 34, 89, 56, 28);
        List<Integer> list2 = Arrays.asList(12, 56, 17, 21, 94, 34);
        list1.stream().filter(list2::contains).forEach(System.out::println);
        //Approach2
       /* Set<Integer> set2 = Arrays.stream(arr2)
                .boxed()
                .collect(Collectors.toSet());

        // 2. Filter using Set::contains
        int[] commonElements = Arrays.stream(arr1)
                .filter(set2::contains)
                .distinct() // duplicate common elements raakunda
                .toArray(); */
    }
}

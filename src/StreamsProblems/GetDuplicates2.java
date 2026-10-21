package StreamsProblems;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;

class GetDuplicates2 {
    static void main() {
        List<Integer> input = Arrays.asList(1, 2, 3, 2, 4, 3, 5, 1);
        HashSet<Integer>  seeni = new HashSet<>();
        List<Integer> dup = new ArrayList<>();
        for(Integer i:input)
        {
            if(!seeni.add(i))
            {
                dup.add(i);
            }
            seeni.add(i);
        }
        System.out.println(dup);













    /*  HashSet<Integer> seen = new HashSet<>();
        List<Integer> dupEle= new ArrayList<>();
        for(Integer i: input)
        {
            if(!seen.add(i))
            {
                dupEle.add(i);
            }
        }
       // List<Integer> duplicatedElements= input.stream().filter(element -> !seen.add(element)).collect(Collectors.toList());
        System.out.println(dupEle);*/
    }




}

package StreamsProblems;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class NonRepeatedCharacter {
    static void main() {
        String s = "Hemanth";
        Optional<Character> output =  s.toLowerCase().chars().mapToObj(c -> (char)c).collect(Collectors.groupingBy(c ->c, LinkedHashMap::new,Collectors.counting())).
                entrySet().stream().filter(entry ->entry.getValue()==1L).map(Map.Entry::getKey).findFirst();
        System.out.println(output);


    }
}

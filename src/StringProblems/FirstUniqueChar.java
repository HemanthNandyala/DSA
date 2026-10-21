package StringProblems;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class FirstUniqueChar {
    static void main() {
        String ss = "Hemanth is ae good boy";
        char firstUnique = findFirstUnique(ss);
        System.out.println(firstUnique);
        Optional<Character> ccc= ss.toLowerCase().chars().mapToObj(c -> (char)c).collect(Collectors.groupingBy(c-> c,LinkedHashMap::new, Collectors.counting()))
                .entrySet().stream().filter(entry -> entry.getValue()==1).map(Map.Entry::getKey).findFirst();
        System.out.println("CCC " + ccc);
    }
    public static char findFirstUnique(String s)
    {
        HashMap<Character, Integer> mapp = new LinkedHashMap<>();
        String str = s.toLowerCase();
        for (int i = 0; i < str.length(); i++) {
            mapp.put(str.charAt(i), mapp.getOrDefault(str.charAt(i), 0) + 1);
        }

     /*   for (Map.Entry<Character, Integer> entry : mapp.entrySet())
        {
            if (entry.getValue() == 1) {
               return entry.getKey();
            }
        } */
        //First Repeating character
        for (Map.Entry<Character, Integer> entry : mapp.entrySet())
        {
            if (entry.getValue() > 1) {
                return entry.getKey();
            }
        }
        return 0;


    }





}

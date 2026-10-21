package StreamsProblems;

import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Anagrams13 {
    static void main() {
        String s1 = "RaceCar";
        String s2 = "CarRace";
        //Approach1
    /*    s1 = s1.toLowerCase();
        s2 = s2.toLowerCase();
        char[] c1 = s1.toCharArray();
        char[] c2 = s2.toCharArray();
        Arrays.sort(c1);
        Arrays.sort(c2);
        if(Arrays.equals(c1,c2)){
            System.out.println("Anagrams");
        }
        else {
            System.out.println("Not anagram");
        } */

        //Approach 2
    /*    s1 = s1.toUpperCase();
        s2 = s2.toUpperCase();
        int[] count = new int[26];
        for(int i=0;i<s1.length();i++)
        {
            count[s1.charAt(i) - 'A']++;
            count[s2.charAt(i) - 'A']--;
        }

        for (int i1 : count)
        {
            if(i1 != 0)
            {
                System.out.println("Not an anagram");
                return;
            }
        }
        System.out.println("Anagram"); */
        //Approach 3 with streams
      /*   s1 = Stream.of(s1.split("")).map(i->i.toUpperCase()).sorted().collect(Collectors.joining());
         s2 = Stream.of(s2.split("")).map(i->i.toUpperCase()).sorted().collect(Collectors.joining());
         if(s1.equals(s2) == true)
         {
             System.out.println("Anagram");
         }else{
             System.out.println("Not anagram");
         } */
         //Approach 4 with streams using frequency map
        Map<Character, Long> map1 = s1.chars().mapToObj(c->(char) c).collect(Collectors.groupingBy(c -> c , Collectors.counting()));
        Map<Character, Long> map2 = s2.chars().mapToObj(c->(char) c).collect(Collectors.groupingBy(c -> c , Collectors.counting()));

        boolean check = map1.equals(map2);
        System.out.println(check);
    }
}

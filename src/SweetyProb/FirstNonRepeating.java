package SweetyProb;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class FirstNonRepeating {
    static void main() {
        String s = "Swiss";
        String s1 = s.toLowerCase();
        HashMap<Character,Integer> map = new LinkedHashMap<>();
        char[] ch = s1.toCharArray();
        for(char c:ch)
        {
            map.put(c,map.getOrDefault(c,0)+1);
        }
        System.out.println(map);

        for(Map.Entry<Character,Integer> entrySetIterator:map.entrySet())
        {
            if(entrySetIterator.getValue()==1)
            {
                System.out.println(entrySetIterator.getKey());
                break;
            }
        }
    }
}

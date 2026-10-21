package StringProblems;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class GroupAnagrams {
    static void main() {
        String[] strs = {"eat", "tea", "tan", "ate", "nat", "bat"};

        List<List<String>> result = groupAnag(strs);
        System.out.println(result);
    }
    public static  List<List<String>> groupAnag(String[] strs)
    {
        HashMap<String, List<String>> map = new HashMap<>();
        //Key and Value
        for(String str:strs)
        {
            char[] c = str.toCharArray();
            Arrays.sort(c);
            String key = new String(c);
            if(map.containsKey(key)==false)
            {
               map.put(key, new ArrayList<>());
            }
            map.get(key).add(str);

        }
        return new ArrayList<>(map.values());
    }
}




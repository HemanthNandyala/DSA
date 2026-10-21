package StreamsProblems;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class GroupAnagrams {
    static void main() {
        String[] strs = {"eat", "tea", "tan", "ate", "nat", "bat"};
        List<List<String>> result =  group(strs);
        System.out.println(result);
    }
    public static List<List<String>> group(String[] strs)
    {
       return new ArrayList<>(Arrays.stream(strs).collect(Collectors.groupingBy(str ->
        {
           char[] ch = str.toCharArray();
           Arrays.sort(ch);
           return new String(ch);
        })).values());
    }
}

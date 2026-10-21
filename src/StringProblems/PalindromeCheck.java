package StringProblems;

import java.util.Arrays;
import java.util.List;

public class PalindromeCheck {
    public static void main(String[] args)
    {
        List<String> inputList = Arrays.asList("Telugu", "Tamil", "Malayalam");
        List<String> result = new java.util.ArrayList<>(List.of());
        for(String string : inputList)
        {
            int left = 0; int right = string.length()-1;
            boolean palCheck = true;
            String s = string.toLowerCase();
            while(left<=right)
            {
                if(s.charAt(left) != s.charAt(right))
                {
                    palCheck=false;
                    break;
                }
                left++; right--;
            }
            if(palCheck)
            {
                result.add(string);
            }
        }

        System.out.println(result);
    }
}

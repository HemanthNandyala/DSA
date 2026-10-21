package StreamsProblems;

import java.util.Arrays;
import java.util.List;

public class PalindromeCheck8 {
    static void main(String[] args) {
        List<String> inputList = Arrays.asList("Telugu", "Tamil", "Malayalam");

    /*    inputList.stream().
                filter(element ->
                {
                   String ele = element.toLowerCase();
                    int left = 0;
                    int right = ele.length()-1;
                //    boolean palCheck = true;
                    while(left<right)
                    {
                        if(ele.charAt(left++) != ele.charAt(right--))
                        {
                           return false;
                        }
                    }
                    return true;
                }

        ).forEach(System.out::println); */

       List<String> output = inputList.stream().filter( element ->
        {
            return element.toLowerCase().contentEquals(new StringBuilder(element.toLowerCase()).reverse());
        }).toList();
        System.out.println(output);

    }
}

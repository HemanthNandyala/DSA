package StringProblems;

import java.util.Arrays;

public class Anagrams {
    static void main(String[] args)
    {
        String s1 = "RaceCar";
        String s2 = "Carrace";
        String ss1 = s1.toLowerCase();
        String ss2 = s2.toLowerCase();
        if(ss1.length() == ss2.length()) {
            char[] ch = ss1.toCharArray();
            char[] ch2 = ss2.toCharArray();
            Arrays.sort(ch);
            Arrays.sort(ch2);
            if (Arrays.equals(ch, ch2)) {
                System.out.println("Anagrams");
            } else {
                System.out.println("Not Anagrams");
            }
        }
        else {
            System.out.println("Not Anagrams");

        }

    }
}
